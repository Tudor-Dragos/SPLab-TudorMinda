import java.util.ArrayList;
import java.util.List;

public class Section extends Element {
    protected String title;
    private final List<Element> children = new ArrayList<>();

    public Section(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }

    @Override
    public void add(Element e) {
        if (e.getParent() != null) {
            throw new IllegalStateException("Element already has a parent. Sharing elements is disallowed.");
        }
        children.add(e);
        e.setParent(this);
    }

    @Override
    public void remove(Element e) {
        if (children.remove(e)) {
            e.setParent(null);
        }
    }

    @Override
    public Element getChild(int i) {
        return children.get(i);
    }

    @Override
    public void print() {
        System.out.println(title);
        for (Element e : children) {
            e.print();
        }
    }
}
