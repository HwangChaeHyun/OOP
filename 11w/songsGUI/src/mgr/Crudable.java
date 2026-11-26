package mgr;

interface Crudable<E extends Manageable & UIData> {
    E add(String[] texts, Factory<E> f);
    E get(String kwd);
    void update(E elem, String name);
    boolean remove(String id);
    boolean contains(String kwd);
}