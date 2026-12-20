public class Pawn {

    private Color color;

    public Pawn(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    @Override
    public String toString() {
        return color == Color.BLACK ? "●" : "○";
    }
}
