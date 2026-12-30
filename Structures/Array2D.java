public class Array2D {

    private int row;
    private int col;
    private int[][] array2D;

    public Array2D(int r, int c){
        this.row = r;
        this.col = c;
        this.array2D = new int[r][c];
    }

    public int getRow(){
        return row;
    }

    public int getCol(){
        return col;
    }

    public void setQuantity(int r, int c, int v){
        if (r < 0 || r >= array2D.length || c < 0 || c >= array2D[r].length) {
            return;
        }
        this.array2D[r][c] = v;
    }

    public int getQuantity(int r, int c){
        if (r < 0 || r >= array2D.length || c < 0 || c >= array2D[r].length) {
            return -1;
        }
        return array2D[r][c];
    }

    public void addQuantity(int r, int c, int delta){
        if (r < 0 || r >= array2D.length || c < 0 || c >= array2D[r].length) {
            return;
        }
        array2D[r][c] += delta;
    }

    public int getCenterTotal(int r){
        if (r < 0 || r >= array2D.length) return -1;
        int total = 0;
        for (int i = 0; i < array2D[r].length; i++){
            total += array2D[r][i];
        }
        return total;
    }

     public int getSupplyTotal(int c){
        if (c < 0 || c >= array2D[0].length) return -1;
        int total = 0;
        for (int i = 0; i < array2D.length; i++){
            total += array2D[i][c];
        }
        return total;
    }

    public int getTotal(){
        int total = 0;
        for (int i = 0; i < array2D.length; i++){
            for (int j = 0; j < array2D[i].length; j++){
                total += array2D[i][j];
            }
        }
        return total;
    }

     public String display(String[] centers, String[] supplies){
        StringBuilder sb = new StringBuilder();
        
              sb.append("             ");
        for (int j = 0; j < supplies.length; j++){
            sb.append(String.format("%-10s", supplies[j]));
        }
        sb.append("\n");
        for (int i = 0; i < array2D.length; i++){
            sb.append(String.format("%-13s", centers[i]));
            for (int j = 0; j < array2D[i].length; j++){
                sb.append(String.format("%-10d", array2D[i][j]));
            }
            sb.append("\n");
        }

        sb.append("Total: ").append(getTotal());
        return sb.toString();
    }
}
