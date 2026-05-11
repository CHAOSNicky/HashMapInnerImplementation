public class Main {
    public static void main(String[] args) {
        HashMapFinal<String, Integer> map = new HashMapFinal<>();
        map.put("Pooja", 23);
        map.put("Nicky", 24);
        System.out.println(map.get("Pooja"));
//        map.remove("Pooja");
//        System.out.println(map.get("Pooja"));
        System.out.println(map.get("Nickyy"));
        System.out.println(map.toString());
    }
}