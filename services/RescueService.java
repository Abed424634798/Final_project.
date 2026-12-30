package services;

import structures.*;
import model.*;

public class RescueService {

    private BinarySearchTree<Beneficiary> beneficiaries;
    private SingleLinkedList<AidRequest> archive;
    private SimpleQueue<AidRequest> normalRequests;
    private PriorityQueue<AidRequest> urgentRequests;
    private CircularQueue<String> reliefCenters;
    private Stack<String> operationHistory;
    private Bag<String> aidCategories;
    private Array1D totalSupplies;
    private Array2D supplyByCenter;
    private S_C_LinkedList<Volunteer> volunteers;

    public static final String[] SUPPLY_NAMES = {"Water", "Food", "Medicine", "Shelter", "Clothing"};
    public static final String[] CENTER_NAMES = {"North", "South", "Central"};
    public static final int PRIORITY_CRITICAL = 1;
    public static final int PRIORITY_HIGH = 2;
    public static final int PRIORITY_MEDIUM = 3;
    public static final int PRIORITY_LOW = 4;

    public RescueService() {
        beneficiaries = new BinarySearchTree<>();
        archive = new SingleLinkedList<>();
        normalRequests = new SimpleQueue<>();
        urgentRequests = new PriorityQueue<>();
        reliefCenters = new CircularQueue<>(3);
        operationHistory = new Stack<>();
        aidCategories = new Bag<>(10);
        totalSupplies = new Array1D(5);
        supplyByCenter = new Array2D(3, 5);
        volunteers = new S_C_LinkedList<>();
        loadSampleData();
    }

    private void loadSampleData() {
        for (String cat : SUPPLY_NAMES) aidCategories.add(cat);
        int[][] sample = {
            {100, 80, 30, 20, 40},
            {70, 60, 20, 15, 30},
            {120, 90, 50, 25, 50}
        };
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 5; c++)
                supplyByCenter.setQuantity(r, c, sample[r][c]);
        for (int c = 0; c < 5; c++)
            totalSupplies.setQuantity(c, supplyByCenter.getSupplyTotal(c));
        for (String c : CENTER_NAMES) reliefCenters.enqueue(c);
    }

    public boolean registerBeneficiary(Beneficiary b) {
        boolean ok = beneficiaries.insert(b);
        if (ok) recordOperation("Register Beneficiary " + b.getId());
        return ok;
    }

    public Beneficiary searchBeneficiary(int id) {
        return beneficiaries.search(new Beneficiary(id, "", "", "", 0));
    }

    public String displayAllBeneficiaries() {
        return beneficiaries.inorder();
    }

    public boolean createRequest(AidRequest r) {
        if (r.getPriority() <= PRIORITY_HIGH) {
            urgentRequests.enqueue(r, r.getPriority());
            recordOperation("Create URGENT Request " + r.getRequestId());
        } else {
            normalRequests.enqueue(r);
            recordOperation("Create Normal Request " + r.getRequestId());
        }
        return true;
    }

    public AidRequest processNextRequest() {
        AidRequest next;
        if (!urgentRequests.isEmpty()) {
            next = urgentRequests.dequeue();
        } else if (!normalRequests.isEmpty()) {
            next = normalRequests.dequeue();
        } else {
            return null;
        }
        next.setStatus("Processed");
        archive.addLast(next);
        recordOperation("Process Request " + next.getRequestId());
        return next;
    }

    public String displayPendingRequests() {
        return "Urgent: " + urgentRequests.size() + "\nNormal: " + normalRequests.size();
    }

    public String displayArchive() {
        return archive.display();
    }

    public void addSupply(int supplyIndex, int delta) {
        totalSupplies.addQuantity(supplyIndex, delta);
        recordOperation("Update Supply " + SUPPLY_NAMES[supplyIndex] + " (" + delta + ")");
    }

    public String displayInventory() {
        return totalSupplies.display(SUPPLY_NAMES);
    }

    public String nextReliefCenter() {
        String center = reliefCenters.dequeue();
        if (center != null) reliefCenters.enqueue(center);
        return center;
    }

    public Volunteer rotateVolunteer() {
        return volunteers.next();
    }

    public boolean registerVolunteer(Volunteer v) {
        volunteers.add(v);
        recordOperation("Register Volunteer " + v.getVolunteerId());
        return true;
    }

    private void recordOperation(String op) {
        operationHistory.push(op);
    }

    public String displayRecentOperations() {
        return operationHistory.display();
    }

    public String generateInventoryReport() {
        return "=== Total Inventory ===\n" + displayInventory()
            + "\n\n=== Inventory by Center ===\n"
            + supplyByCenter.display(CENTER_NAMES, SUPPLY_NAMES);
    }

    public String generatePendingReport() {
        return "=== Pending Requests ===\n" + displayPendingRequests();
    }

    public String generateProcessedReport() {
        return "=== Processed Archive ===\n" + displayArchive();
    }
}
