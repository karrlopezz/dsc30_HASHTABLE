public class BST<I extends Comparable<I>, T>{

    class BSTNode {
        private I index;
        private T data;
        private BSTNode left;
        private BSTNode right;

        private BSTNode root;
        private int size;

        /**
         * Default constructor. Sets all instance variables to be null.
         */
        public BSTNode() {
            this.index = null;
            this.data = null;
            this.left = null;
            this.right = null;
        }

        /**
         * Constructor. Sets data and index to be _data and _index respectively.
         */
        public BSTNode(I _index, T _data) {
            this.index =  _index;
            this.data = _data;
        }

        /**
         * Returns the index stored in this node.
         */
        public I getIndex() {
            return this.index;
        }

        /**
         * Returns the data stored in this node.
         */
        public T getData() {
            return this.data;
        }

        /**
         * Updates the data in this node to the specified value.
         */
        public void setData(T d) {
            this.data = d;
        }

        /**
         * Returns a string representation of the node, indicating its index and data.
         */
        public String toString() {
            return "index:\t" + this.index + ",\tdata:\t" + this.data + "\n";
        }
    }


    private BSTNode root;
    private int size;

    /**
     * Constructor. Initializes an empty BST with root set to null and size set to 0.
     */
    public BST() {
        this.root = null;
        this.size = 0;
    }


    /**
     * Performs an in-order traversal of the BST and records indices and data values.
     */
    private String inOrderTraversal(BSTNode node) {
        if  (node == null) {
            return "";
        }
        String left = inOrderTraversal(node.left);
        String middle = node.toString();
        String right = inOrderTraversal(node.right);
        return left + middle + right;
    }

    /**
     * Returns a string representation of the entire BST using in-order traversal.
     */
    public String toString() {
        String result = "In-order Traversal of the BST ...\n";
        result += "==================\n";
        result += inOrderTraversal(root);
        return result;
    }

    /**
     * Returns the size of the BST, i.e., the number of valid nodes.
     */
    public int getSize() {
        return this.size;
    }

    /**
     * Adds a new node with the specified index and data to the BST.
     */
    private BSTNode addNodeHelper(BSTNode node, I index, T data) {
        if (node == null) {
            size ++;
            return new BSTNode(index, data);
        }
        int comp = index.compareTo(node.index);
        if (comp < 0) {
            node.left = addNodeHelper(node.left, index, data);
        }
        else if (comp > 0) {
            node.right = addNodeHelper(node.right, index, data);
        }
        else {
            node.data = data;
        }
        return node;
    }
    public void addNode(I _index, T _data) {
        root = addNodeHelper(root, _index, _data);
    }

    /**
     * Searches for a node with the specified index in the BST.
     */
    private BSTNode searchNodeHelper(BSTNode node, I index) {
        if (node == null) {
            return null;
        }
        int comp = index.compareTo(node.index);
        if (comp == 0) {
            return node;
        }
        else if (comp < 0) {
            return searchNodeHelper(node.left, index);
        }
        else {
            return searchNodeHelper(node.right, index);
        }
    }
    public BSTNode searchNode(I _index) {
        return searchNodeHelper(root, _index);
    }

    /**
     * Removes a node with the specified index from the BST.
     */
    private BSTNode removeNodeHelper(BSTNode node, I index) {
        if (node == null) {
            return null;
        }
        int comp = index.compareTo(node.index);
        if (comp < 0) {
            node.left = removeNodeHelper(node.left, index);
        }
        else if (comp > 0) {
            node.right = removeNodeHelper(node.right, index);
        }
        else {
            if (node.left == null && node.right == null) {
                size--;
                return null;
            }
            if (node.left == null) {
                size--;
                return node.right;
            }
            if (node.right == null) {
                size--;
                return node.left;
            }
            BSTNode successor = findMin(node.right);
            node.index = successor.index;
            node.data = successor.data;
            node.right = removeNodeHelper(node.right, successor.index);
        }
        return node;
    }

    private BSTNode findMin(BSTNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    public void removeNode(I _index) throws IllegalArgumentException {
        if (searchNode(_index) == null) {
            throw new IllegalArgumentException(
                    "removeNode(I _index): No node with an index " + _index + " in the BST"
            );
        }
        root = removeNodeHelper(root, _index);
    }

    /**
     * Updates a node's data with a new value, given its index.
     */
    public void updateNode(I _index, T _newData) {
        BSTNode found = searchNode(_index);
        if (found == null) {
            throw new IllegalArgumentException(
                    "updateNode(I _index, T _newData): No node with an index " + _index + " in the BST"
            );
        }
        found.setData(_newData);
    }

    
/************************************ GRADING CODE (DO NOT MODIFY) ************************************ */
    /**
     * Performs a pre-order traversal of the BST.
     */
    private void preOrderTraversal(BSTNode node, int[] idx, String[] arr, boolean dataFlag) {
        // DO NOT CHANGE THIS. THIS FOR TESTING PURPOSES
        if(node == null)
            return;

        if(dataFlag)
            arr[idx[0]] = String.valueOf(node.getData());
        else
            arr[idx[0]] = String.valueOf(node.getIndex());
        idx[0]++;
        
        preOrderTraversal(node.left, idx, arr, dataFlag);
        preOrderTraversal(node.right, idx, arr, dataFlag);
    }

    /**
     * Returns an array of data values in pre-order traversal order.
     * @return A String array containing the data values of all nodes in pre-order order
     */
    public String[] getDataArray() {
        /// DO NOT CHANGE THIS. THIS FOR TESTING PURPOSES
        String[] dataArr = new String[size];
        preOrderTraversal(this.root, new int[1], dataArr, true);
        return dataArr;
    }

    /**
     * Returns an array of index values in pre-order traversal order.
     * @return A String array containing the index values of all nodes in pre-order order
     */
    public String[] getIndexArray() {
        // DO NOT CHANGE THIS. THIS FOR TESTING PURPOSES
        String[] indexArr = new String[size];
        preOrderTraversal(this.root, new int[1], indexArr, false);
        return indexArr;
    }

/****************************************************************************************************** */

}
