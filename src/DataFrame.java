public class DataFrame {
    private HashTable<SeriesV2<Object>> tabularData;
    private int numRows;
    private int numCols;

    public DataFrame() {
        this.tabularData = new HashTable<>();
        this.numRows = 0;
        this.numCols = 0;
    }
    public DataFrame(String _k, SeriesV2<Object> _series) {
        this.tabularData = new HashTable<>();
        this.numRows = _series.getLength();
        this.numCols = 0;
        addColumn(_k, _series);
    }
    public SeriesV2<Object> colLoc(String k){
        if (k == null){
            throw new NullPointerException("colLoc(String k): k is null");
        }
        return this.tabularData.lookup(k);
    }
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("printing the dataframe ...\n");
        sb.append("==================\n");
        String[] keys = tabularData.getValidKeys();
        for (String key : keys){
            if (key == null){
                continue;
            }
            SeriesV2<Object> column = tabularData.lookup(key);
            sb.append("[colName:\t").append(key).append("]\n");
            sb.append(column.toString()).append("\n");
        }
        return sb.toString();
    }
    public int getNumRows(){
        return this.numRows;
    }
    public int getNumCols() {
        return this.numCols;
    }
    public String[] getColNames(){
        String[] keys = this.tabularData.getKeyArray();
        int count = 0;
        for (String key : keys){
            if (key != null && key != HashTable.getBridge()){
                count++;
            }
        }
        String[] result = new String[count];
        int index = 0;
        for (String key : keys){
            if (key != null && key != HashTable.getBridge()){
                result[index++] = key;
            }
        }
        return result;
    }
    public void addColumn(String k, SeriesV2<Object> s) throws IllegalArgumentException {
        if (this.numCols == 0){
            this.numRows = s.getLength();
        }
        else {
            if (s.getLength() != this.numRows){
                throw new IllegalArgumentException("addColumn(String k, SeriesV2<Object> s): the length of s does not match the dataframe's # of rows");
            }
        }
        this.tabularData.insert(k, s);
        this.numCols++;
    }
    public void removeColumn(String k){
        if (k == null){
            return;
        }
        String[] validKeys = this.tabularData.getValidKeys();
        boolean keyFound = false;
        for (String key : validKeys){
            if (k.equals(key)){
                keyFound = true;
                break;
            }
        }
        if (keyFound){
            this.tabularData.delete(k);
            this.numCols--;
        }
    }
}
