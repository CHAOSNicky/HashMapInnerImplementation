import java.util.ArrayList;
import java.util.LinkedList;

public class HashMapFinal<K, V> {
    private ArrayList<LinkedList<Entity>> list;
    private int size;
    private static float lf = 0.5f;

    public HashMapFinal() {
        size = 0;
        list = new ArrayList<>();
        for(int i=0; i<10; i++){
            list.add(new LinkedList<>());
        }
    }

    public void put(K key, V value){
        if((float)(size + 1) / list.size() > lf){
            rehash();
        }
        
        int hash = Math.abs(key.hashCode() % list.size());
        LinkedList<Entity> entities = list.get(hash);

        for(Entity entity : entities){
            if(entity != null && entity.key.equals(key)){
                entity.value = value;
                return;
            }
        }

        entities.add(new Entity(key, value));
        size++;
    }

    public void remove(K key){
        int hash = Math.abs(key.hashCode() % list.size());
        LinkedList<Entity> entities = list.get(hash);
        Entity target = null;

        for(Entity entity : entities){
            if(entity.key.equals(key)){
                target = entity;
            }
        }
        entities.remove(target);
        size--;
    }

    public V get(K key){
        int hash = Math.abs(key.hashCode() % list.size());
        LinkedList<Entity> entities = list.get(hash);

        for(Entity entity : entities){
            if(entity.key.equals(key)){
                return entity.value;
            }
        }
        return null;
    }

    public boolean  containsKey(K key){
        return get(key) != null;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for(int i=0; i<list.size(); i++){
            LinkedList<Entity> entities = list.get(i);
            for(Entity entity : entities){
                sb.append(entity.key).append("=").append(entity.value).append(",");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    private void rehash(){
        ArrayList<LinkedList<Entity>> oldList = list;
        list = new ArrayList<>();
        size = 0;
        for(int i=0; i<oldList.size() * 2; i++){
            list.add(new LinkedList<>());
        }

        for(LinkedList<Entity> entries : oldList){
            for(Entity entry : entries){
                put(entry.key, entry.value);
            }
        }
    }

    private class Entity{
        private K key;
        private V value;

        public Entity(K key, V value){
            this.key = key;
            this.value = value;
        }
    }
}
