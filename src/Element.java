public abstract class Element {
    private Section parent;

    public Section getParent() { return parent; }
    public void setParent(Section parent) { this.parent = parent; }

    // operații composite - leaf-urile vor folosi implementarea default (aruncă)
    public void add(Element e) { throw new UnsupportedOperationException("add not supported"); }
    public void remove(Element e) { throw new UnsupportedOperationException("remove not supported"); }
    public Element getChild(int i) { throw new UnsupportedOperationException("getChild not supported"); }

    public abstract void print();
}
