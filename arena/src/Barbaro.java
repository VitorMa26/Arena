public class Barbaro extends Personagem {
    private int furia;

    public Barbaro(String nome, int nivel, int furia) {
        super(nome, nivel, 70 + nivel * 10, 4);
        this.furia = furia;
    }

    public int getFuria() {
        return furia;
    }

    @Override
    public int calcularDano() {
        int danoBase = getNivel() * 2 + furia * 3;
        if (getVida() * 2 < getVidaInicial()) {
            return danoBase * 2;
        }
        return danoBase;
    }

    @Override
    public String toString() {
        return "[Barbaro/Machado] " + super.toString() + " | Furia: " + furia;
    }
}