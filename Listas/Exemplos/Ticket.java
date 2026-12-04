package Listas.Exemplos;

abstract class Ticket {
    private String title;

    public Ticket(String title) {
        this.title = title;
    }

    public String title() {
        return title;
    }

    public abstract double cost();

    public String summary() {
        return title + " / " + cost();
    }
}
