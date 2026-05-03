class Pair<K,V>{
    private K key;
    private V value;
    public Pair(K key, V value){
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public void setValue(V value) {
        this.value = value;
    }
    @Override
    public String toString(){
        return key+ " - " + value;
    }
}

public class Main {
    public static void main(String[] args){
        Pair<String, Integer> agePair = new Pair<>("Tuoi", 20);
        System.out.println(agePair.toString());
        Pair<String, String> stuIdPair = new Pair<>("MaSV", "SV001");
        System.out.println(stuIdPair.toString());
        Pair<Integer, Double> coordinatePair = new Pair<>(105, 21.5);
        System.out.println(coordinatePair.toString());
    }
}
//Pair<Integer, String> errorPair = new Pair<>("Chuỗi", "Giá trị");
//"incompatible types: java.lang.String cannot be converted to java.lang.Integer"
