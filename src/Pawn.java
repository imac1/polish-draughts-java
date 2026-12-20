

public class Pawn {

    private Coordinates position;
    private Color color;

    public Pawn(Color color, Coordinates position) {
        this.color = color;
        this.position = position;
    }

    public Pawn(Color color) {
        
    }

    public Coordinates getPosition() {
        return position;
    }

    public void setPosition(Coordinates position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return color == Color.BLACK ? "●" : "○";
    }
}
