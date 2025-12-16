public class Map {
    Node dizi[];
    int size;

    public Map(int size){
        this.size = size;
        dizi = new Node[size];
    }
    int creatIndex(int key){
        return key % size;
    }

    public void add(int key,String name) {
        int index = creatIndex(key);
        Node newNode = new Node(key, name);
        if (dizi[index] == null) {
            dizi[index] = new Node(key, name);
        }
        else {
            Node temp = dizi[index];
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
            System.out.println(newNode.name + " was added.");

    }
    public void remove(int key){
        int index = creatIndex(key);
        Node temp = dizi[index];
        Node prev = null;
        if(temp == null){
            System.out.println(key + " no registration");
            return;
        }
        if(temp.key == key){
            dizi[index] = temp.next;
            System.out.println(temp.name + " removed");
            return;
        }

        while (temp != null){
            if(temp.key == key){
                prev.next = temp.next;
                System.out.println(temp.name + " removed" );
                return;
            }
            prev = temp;
            temp = temp.next;
        }
        System.out.println(key + " no registration");

    }
    public void print(){
        for(int i = 0; i < size; i++){
            Node temp = dizi[i];
            System.out.print(i + ": ");

            if(temp == null){
                System.out.println("-> null");
            }

            else{
                while (temp != null){
                    System.out.print(temp.key + " " + temp.name + " -> ");
                    temp = temp.next;

                }
                System.out.println("null");
            }
        }

    }



}
