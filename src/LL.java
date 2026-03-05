public class LL<T> {

    public class LLNode{

        private String index;
        private T data;
        private LLNode next;

        public LLNode(){
            this.index = null;
            this.data = null;
            this.next = null;
        }
        public LLNode(String _index, T _data){
            this.index = _index;
            this.data = _data;
        }
        public String getIndex(){
            return index;
        }
        public T getData(){
            return data;
        }
        public void setData(T d){
            this.data = d;
        }
    }
    private LLNode head;
    private LLNode tail;
    private int length;

    public LL(){
        head = new LLNode();
        tail = new LLNode();
        head.next = tail;
        length = 0;
    }
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("print the series ...\n");
        sb.append("==================\n");
        LLNode currentN = head;
        while (currentN != null){
            sb.append(currentN.getIndex()).append("\t: ").append(currentN.getData()).append("\n");
            currentN = currentN.next;
        }
        return sb.toString();
    }
    public int getLength(){
        return length;
    }
    public T[] getDataArray(){
        T[] arr_result = (T[]) new Object[length];
        LLNode currentN = head.next;
        int i = 0;
        while (currentN != tail){
            arr_result[i++] = currentN.getData();
            currentN = currentN.next;
        }
        return arr_result;
    }
    public String[] getIndexArray(){
        String[] arr_result = new String[length];
        LLNode currentN = head.next;
        int i = 0;
        while (currentN != tail){
            arr_result[i++] = currentN.getIndex();
            currentN = currentN.next;
        }
        return arr_result;
    }
    public void appendNode(String _index, T _data){
        if (_index == null || _index.isEmpty()){
            _index = String.valueOf(length);
        }
        LLNode newNode = new LLNode(_index, _data);
        LLNode currentN = head;
        while (currentN.next != tail){
            currentN = currentN.next;
        }
        newNode.next = tail;
        currentN.next = newNode;
        length++;
    }
    public LLNode searchNode(String _index){
        LLNode currentN = head.next;
        while (currentN != tail){
            if (currentN.getIndex().equals(_index)){
                return currentN;
            }
            currentN = currentN.next;
        }
        return null;
    }
    public void removeNode(String _index) throws IllegalArgumentException{
        LLNode previousN = head;
        LLNode currentN = head.next;
        while (currentN != tail){
            if (currentN.getIndex().equals(_index)){
                previousN.next = currentN.next;
                length--;
                return;
            }
            previousN = currentN;
            currentN = currentN.next;
        }
        throw new IllegalArgumentException(
                "removeNode(String _index): No node with an index " + _index + " in the list"
        );
    }
    public void updateNode(String _index, T value) throws IllegalArgumentException{
        LLNode currentN = head.next;
        while (currentN != tail){
            if (currentN.getIndex().equals(_index)){
                currentN.setData(value);
                return;
            }
            currentN = currentN.next;
        }
        throw new IllegalArgumentException(
                "updateNode(String _index, T value): No node with an index " + _index + " in the list"
        );
    }
}