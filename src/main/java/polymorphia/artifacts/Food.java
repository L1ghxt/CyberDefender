package polymorphia.artifacts;

public record Food(String name, double healthValue) {

    @Override
    public String toString() {
        String formattedHealth = String.format("%.2f", healthValue);
        return name + "(" + formattedHealth + ")";
    }

}
