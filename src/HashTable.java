public class HashTable<V> {
    private static final Object BRIDGE = new String ("[BRIDGE]".toCharArray());
    private int size;
    private int capacity;
    private String[] keys;
    private V[] values;

    public HashTable(){
        this.size = 0;
        this.capacity = 4;
        this.keys = new String[this.capacity];
        this.values = (V[]) new Object[this.capacity];
    }
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("printing the hash table ...\n");
        sb.append("==================\n");
        for (int i = 0; i < capacity; i++){
            sb.append("index:\t" + i + ",\tkey:\t" + keys[i] + ",\t" + "data:\t" + values[i] + "\n");
        }
        return sb.toString();
    }
    public int getSize(){
        return this.size;
    }
    public int getCapacity(){
        return this.capacity;
    }
    public String[] getKeyArray(){
        String[] copy = new String[capacity];
        for (int i = 0; i < capacity; i++){
            copy[i] = keys[i];
        }
        return copy;
    }
    public V[] getDataArray(){
        V[] copy = (V[]) new Object[capacity];
        for (int i = 0; i < capacity; i++){
            copy[i] = values[i];
        }
        return copy;
    }
    public String[] getValidKeys(){
        int count = 0;
        for (String k : keys){
            if (k != null && k != BRIDGE){
                count++;
            }
        }
        String[] copy = new String[count];
        int indx = 0;
        for (String k : keys){
            if (k != null && k != BRIDGE){
                copy[indx++] = new String(k);
            }
        }
        return copy;
    }
    public int getHashIndex(String k){
        int hashValue = 0;
        for (int i = 0; i < k.length(); i++){
            int letter = k.charAt(i) - 96;
            hashValue += (hashValue * 27 + letter);
        }
        return Math.floorMod(hashValue, this.capacity);
    }
    public V lookup(String k) throws NullPointerException{
        if (k == null){
            throw new NullPointerException("lookup(String key): key is null");
        }
        int index = getHashIndex(k);
        int start = index;
        while (keys[index] != null || keys[index] == BRIDGE){
            if (keys[index] != null && keys[index].equals(k)){
                return values[index];
            }
            index = (index + 1) % capacity;
            if (index == start){
                return null;
            }
        }
        return null;
    }
    private void resize(){
        int oldCap = capacity;
        String[] oldKeys = keys;
        V[] oldValues = values;
        capacity *= 2;
        keys = new String[capacity];
        values = (V[]) new Object[capacity];
        size = 0;
        for (int i = 0; i < oldCap; i++){
            if (oldKeys[i] != null && oldKeys[i] != BRIDGE){
                insert(oldKeys[i], oldValues[i]);
            }
        }
    }
    public int insert(String k, V v) throws NullPointerException {
        if (k == null){
            throw new NullPointerException("insert(String k, V v): k is null");
        }
        if (v == null){
            throw new NullPointerException("insert(String k, V v): v is null");
        }
        int index = getHashIndex(k);
        int firstBridgeIndex = -1;
        while (true) {
            if (keys[index] == null) {
                break;
            } else if (BRIDGE.equals(keys[index])) {
                if  (firstBridgeIndex == -1){
                    firstBridgeIndex = index;
                }
            } else if (keys[index].equals(k)) {
                values[index] = v;
                return index;
            }
            index = (index + 1) % capacity;
        }
        if ((size + 1) / (double) capacity >= 0.55){
            sizeUp();
            index = getHashIndex(k);
            firstBridgeIndex = -1;
            while (keys[index] != null && !BRIDGE.equals(keys[index])) {
                index = (index + 1) % capacity;
            }
        }
        int insertIndex = (firstBridgeIndex != -1) ? firstBridgeIndex : index;
        keys[insertIndex] = k;
        values[insertIndex] = v;
        size++;
        return insertIndex;
    }
    private void reinsert(String k, V v){
        int index = getHashIndex(k);
        while (true) {
            if  (keys[index] == null) {
                keys[index] = k;
                values[index] = v;
                size++;
                return;
            }
            index = (index + 1) % capacity;
        }
    }
    private void sizeUp(){
        int oldCapacity = capacity;
        String[] oldKeys = keys;
        V[] oldValues = values;
        capacity = oldCapacity * 2;
        keys = new String[capacity];
        values = (V[]) new Object[capacity];
        size = 0;
        for (int i = 0; i < oldCapacity; i++){
            if (oldKeys[i] != null && oldKeys[i] != BRIDGE){
                reinsert(oldKeys[i], oldValues[i]);
            }
        }
    }
    private void sizeDown(){
        int oldCapacity = capacity;
        if (oldCapacity == 4) {
            return;
        }
        String[] oldKeys = keys;
        V[] oldValues = values;
        capacity = Math.max(4, oldCapacity/2);
        keys = new String[capacity];
        values = (V[]) new Object[capacity];
        size = 0;
        for (int i = 0; i < oldCapacity; i++){
            if (oldKeys[i] != null && oldKeys[i] != BRIDGE){
                reinsert(oldKeys[i], oldValues[i]);
            }
        }
    }
    public int delete(String k) {
        if (k == null){
            throw new NullPointerException("delete(String k): k is null");
        }
        int hashIndex = getHashIndex(k);
        int index = hashIndex;
        while (keys[index] != null){
            if (keys[index] != BRIDGE && keys[index].equals(k)){
                keys[index] = (String) BRIDGE;
                values[index] = null;
                size--;
                double load = size / (double) capacity;
                if (load <= 0.3) {
                    sizeDown();
                }
                return index;
            }
            index = (index + 1) % capacity;
            if  (index == hashIndex){
                break;
            }
        }
        return hashIndex;
    }
    public static Object getBridge(){
        return BRIDGE;
    }
}
