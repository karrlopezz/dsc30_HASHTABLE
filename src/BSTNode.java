public class BSTNode<I, T> {

    private I index;
    private T data;
    private BSTNode left;
    private BSTNode right;

    public BSTNode(){
        index = null;
        data = null;
    }
    public BSTNode(I _index, T _data){
        this.index = _index;
        this.data = _data;
    }
    public I getIndex() {
        return index;
    }
    public T getData() {
        return data;
    }
    public void setData(T d) {
        this.data = d;
    }
    public String toString(){
        return "index:/t" + index + ",/tdata:/t" + data + "/n";
    }
}
