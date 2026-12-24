class LRUCache {

    class Node{
        int key;
        int val;
        Node prev;
        Node next;

        public Node(int key,int val,Node prev,Node next){
            this.key = key;
            this.val = val;
            this.prev = prev;
            this.next = next;
        }
    }

    Node head;
    Node tail;
    HashMap<Integer,Node> mp;
    int capacity;

    public LRUCache(int capacity) {
        this.head = new Node(-1,-1,null,null);
        this.tail = new Node(-1,-1,null,null);
        this.mp = new HashMap<>();
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(mp.containsKey(key)){
            Node curr = mp.get(key);
            deleteNode(curr);
            addNodeAfterHead(curr);
            return curr.val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(mp.containsKey(key)){
            Node curr = mp.get(key);
            curr.val = value;
            deleteNode(curr);
            addNodeAfterHead(curr);
        }
        else{
            if(mp.size()==capacity){
                Node remove = tail.prev;
                mp.remove(remove.key);
                deleteNode(remove);
                
            }
                 Node temp = new Node(key,value,null,null);
                mp.put(key,temp);
                addNodeAfterHead(temp);
        }
    }

    private void deleteNode(Node node){
        Node after = node.next;
        Node before = node.prev;

        before.next = after;
        after.prev = before;
        node.prev = null;
        node.next = null;
    }

    private void addNodeAfterHead(Node node){
        Node currentAfterHead = head.next;

        head.next = node;
        currentAfterHead.prev = node;
        node.prev = head;
        node.next = currentAfterHead;

    }
}
