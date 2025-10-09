public class Table extends Element {
    private final String info;
    public Table(String info) { this.info = info; }

    @Override
    public void print() {
        System.out.println("Table: " + info);
    }
}
