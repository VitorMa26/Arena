public class Personagem {
    private String nome;
    private int nivel;
    private int vida;
    private int vidaInicial;
    private int defesa;

    public Personagem(String nome, int nivel, int vidaInicial, int defesa) {
        this.nome = nome;
        this.nivel = nivel;
        this.vidaInicial = vidaInicial;
        this.vida = vidaInicial;
        this.defesa = defesa;
    }

    public String getNome() {
        return nome;
    }

    public int getNivel() {
        return nivel;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaInicial() {
        return vidaInicial;
    }

    public int getDefesa() {
        return defesa;
    }

    public int calcularDano() {
        return 1;
    }

    public int receberDano(int dano) {
        int danoReal = dano;
        if (danoReal > vida) {
            danoReal = vida;
        }
        vida = vida - danoReal;
        if (vida < 0) {
            vida = 0;
        }
        return danoReal;
    }

    @Override
    public String toString() {
        return nome + " (Nv." + nivel + ") | Vida: " + vida + "/" + vidaInicial + " | Defesa: " + defesa;
    }
}