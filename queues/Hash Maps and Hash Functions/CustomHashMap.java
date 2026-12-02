import java.util.LinkedList;

public class CustomHashMap<K, V> {
    private static class Entry<K, V> {
        final K key; V value;
        Entry(K k, V v) { key = k; value = v; }
    }

    private LinkedList<Entry<K, V>>[] table;
    private int size;
    private static final double LOAD_FACTOR = 0.75;

    @SuppressWarnings("unchecked")
    public CustomHashMap() { table = new LinkedList[16]; }

    private int index(K key, int len) { return (key == null ? 0 : key.hashCode() & 0x7fffffff) % len; }

    public void put(K key, V value) {
        int i = index(key, table.length);
        if (table[i] == null) table[i] = new LinkedList<>();
        for (Entry<K, V> e : table[i])
            if (java.util.Objects.equals(e.key, key)) { e.value = value; return; }
        table[i].add(new Entry<>(key, value));
        if (++size > table.length * LOAD_FACTOR) resize();
    }

    public V get(K key) {
        int i = index(key, table.length);
        if (table[i] != null)
            for (Entry<K, V> e : table[i])
                if (java.util.Objects.equals(e.key, key)) return e.value;
        return null;
    }

    public boolean remove(K key) {
        int i = index(key, table.length);
        if (table[i] != null) {
            var it = table[i].iterator();
            while (it.hasNext())
                if (java.util.Objects.equals(it.next().key, key)) { it.remove(); size--; return true; }
        }
        return false;
    }

    public int size() { return size; }

    @SuppressWarnings("unchecked")
    private void resize() {
        LinkedList<Entry<K, V>>[] old = table;
        table = new LinkedList[old.length * 2];
        for (LinkedList<Entry<K, V>> bucket : old)
            if (bucket != null)
                for (Entry<K, V> e : bucket) {
                    int i = index(e.key, table.length);
                    if (table[i] == null) table[i] = new LinkedList<>();
                    table[i].add(e);
                }
    }

    public static void main(String[] args) {
        CustomHashMap<String, Integer> m = new CustomHashMap<>();
        m.put("one", 1); m.put("two", 2); m.put("three", 3);
        System.out.println(m.get("two"));     // 2
        m.put("two", 22);
        System.out.println(m.get("two"));     // 22
        System.out.println(m.remove("one"));  // true
        System.out.println(m.get("one"));     // null
        System.out.println(m.size());         // 2
    }
}
