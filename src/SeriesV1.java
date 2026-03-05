public class SeriesV1<T> implements Series<T> {

    private LL<T> seriesData;
    public SeriesV1(String[] _rowNames, T[] _data) {
        if (_data == null) {
            throw new NullPointerException(
                    "Series(String[] _index, T[] _data): _data can't be null. Terminating the program"
            );
        }
        if (_rowNames != null && _rowNames.length != _data.length) {
            throw new IllegalArgumentException(
                    "Series(String[] _index, T[] _data): the length of _index and _data must be the same"
            );
        }
        seriesData = new LL<>();
        for (int i = 0; i < _data.length; i++) {
            String rn;
            if (_rowNames == null) {
                rn = String.valueOf(i);
            }
            else {
                rn = _rowNames[i] != null ? _rowNames[i] : String.valueOf(i);
                seriesData.appendNode(rn, _data[i]);
            }
        }
    }
    public String toString() {
        return seriesData.toString();
    }
    public int getLength() {
        return seriesData.getLength();
    }
    public String[] getRowNames() {
        return seriesData.getIndexArray();
    }
    public String[] getData() {
        T[] dataArr = seriesData.getDataArray();
        String[] result = new String[dataArr.length];
        for (int i = 0; i < dataArr.length; i++) {
            result[i] = String.valueOf(dataArr[i]);
        }
        return result;
    }
    public void append(String rn, T d) {
        if (rn == null || rn.isEmpty()) {
            rn = String.valueOf(seriesData.getLength());
        }
        seriesData.appendNode(rn, d);
    }
    public T loc(String rn) throws NullPointerException, IllegalArgumentException {
        if (rn == null) throw new NullPointerException("loc(String rn): rn can't be null");
        if (rn.isEmpty()) throw new IllegalArgumentException("loc(String rn): rn can't be an empty string");
        LL<T>.LLNode node = seriesData.searchNode(rn);
        return node != null ? node.getData() : null;
    }
    public T[] loc(String[] rn) throws NullPointerException, IllegalArgumentException {
        if (rn == null) throw new NullPointerException("loc(String[] rn): rn[] can't be null");
        if (rn.length == 0) throw new IllegalArgumentException("loc(String[] rn): rn[] can't be an empty array");
        T[] result = (T[]) new Object[rn.length];
        for (int i = 0; i < rn.length; i++) {
            result[i] = loc(rn[i]);
        }
        return result;
    }
    public T iloc(int ind) {
        try {
            T[] arr = seriesData.getDataArray();
            if (ind < 0 || ind >= arr.length) {
                System.out.println("the index " + ind + " is not valid.. returning null");
                return null;
            }
            return arr[ind];
        } catch (IndexOutOfBoundsException e) {
            System.out.println("the index " + ind + " is not valid.. returning null");
            return null;
        }
    }
    public boolean drop(String rn) throws NullPointerException, IllegalArgumentException {
        if (rn == null) throw new NullPointerException("drop(String rn): rn can't be null");
        if (rn.isEmpty()) throw new IllegalArgumentException("drop(String rn): rn can't be an empty String");
        try {
            seriesData.removeNode(rn);
            return true;
        }
        catch (IllegalArgumentException e) {
            return false;
        }
    }
    public void fillNull(T value) throws NullPointerException {
        if (value == null) throw new NullPointerException("fillNull(T value): value can't be null");
        String[] indexs = seriesData.getIndexArray();
        for (String idx : indexs) {
            LL<T>.LLNode node = seriesData.searchNode(idx);
            if (node.getData() == null) {
                node.setData(value);
            }
        }
    }
}
