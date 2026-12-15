public class Arena {
    private Personagem[] lugares;
    private int totalDano;
    private int derrotadosGuerreiro;
    private int derrotadosMago;
    private int derrotadosArqueiro;
    private int derrotadosBarbaro;

    public Arena(int capacidade) {
        this.lugares = new Personagem[capacidade];
        this.totalDano = 0;
        this.derrotadosGuerreiro = 0;
        this.derrotadosMago = 0;
        this.derrotadosArqueiro = 0;
        this.derrotadosBarbaro = 0;
    }

    public int getCapacidade() {
        return lugares.length;
    }

    public int getTotalDano() {
        return totalDano;
    }

    public int getDerrotadosGuerreiro() {
        return derrotadosGuerreiro;
    }

    public int getDerrotadosMago() {
        return derrotadosMago;
    }

    public int getDerrotadosArqueiro() {
        return derrotadosArqueiro;
    }

    public int getDerrotadosBarbaro() {
        return derrotadosBarbaro;
    }

    public int contarLugaresOcupados() {
        int ocupados = 0;
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null) {
                ocupados++;
            }
        }
        return ocupados;
    }

    public int buscarPrimeiroLugarLivre() {
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] == null) {
                return i;
            }
        }
        return -1;
    }

    public int buscarIndicePorNome(String nome) {
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null && lugares[i].getNome().equalsIgnoreCase(nome)) {
                return i;
            }
        }
        return -1;
    }

    public boolean cadastrarPersonagem(Personagem personagem) {
        int indiceLivre = buscarPrimeiroLugarLivre();
        if (indiceLivre == -1) {
            return false;
        }
        if (buscarIndicePorNome(personagem.getNome()) != -1) {
            return false;
        }
        lugares[indiceLivre] = personagem;
        return true;
    }

    public void listarPersonagens() {
        System.out.println("\n--- Personagens na Arena ---");
        int ocupados = 0;
        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null) {
                ocupados++;
                System.out.println("Lugar " + (i + 1) + ": " + lugares[i].toString());
            }
        }
        if (ocupados == 0) {
            System.out.println("Nenhum personagem na arena no momento.");
        }
    }

    public void registrarAtaque(String nomeAtacante, String nomeAlvo) {
        int indiceAtacante = buscarIndicePorNome(nomeAtacante);
        int indiceAlvo = buscarIndicePorNome(nomeAlvo);

        if (indiceAtacante == -1) {
            System.out.println("Atacante nao encontrado na arena.");
            return;
        }
        if (indiceAlvo == -1) {
            System.out.println("Alvo nao encontrado na arena.");
            return;
        }
        if (indiceAtacante == indiceAlvo) {
            System.out.println("Um personagem nao pode atacar a si mesmo.");
            return;
        }

        Personagem atacante = lugares[indiceAtacante];
        Personagem alvo = lugares[indiceAlvo];

        int danoBruto = atacante.calcularDano();

        int danoFinal = danoBruto - alvo.getDefesa();
        if (danoFinal < 1) {
            danoFinal = 1;
        }

        int danoEfetivo = alvo.receberDano(danoFinal);
        totalDano += danoEfetivo;

        System.out.println("\n--- Resultado do Ataque ---");
        System.out.println(atacante.getNome() + " atacou " + alvo.getNome()
                + " (dano base: " + danoBruto + ", defesa do alvo: " + alvo.getDefesa()
                + ", dano final: " + danoFinal + ").");
        System.out.println("Vida perdida por " + alvo.getNome() + ": " + danoEfetivo
                + " | Vida restante: " + alvo.getVida() + "/" + alvo.getVidaInicial());

        if (alvo.getVida() == 0) {
            System.out.println(alvo.getNome() + " foi derrotado e saiu do lugar " + (indiceAlvo + 1) + "!");
            if (alvo instanceof Guerreiro) {
                derrotadosGuerreiro++;
            } else if (alvo instanceof Mago) {
                derrotadosMago++;
            } else if (alvo instanceof Arqueiro) {
                derrotadosArqueiro++;
            } else if (alvo instanceof Barbaro) {
                derrotadosBarbaro++;
            }
            lugares[indiceAlvo] = null;
        }
    }

    public void exibirRelatorioFinal() {
        System.out.println("\n=== RELATORIO FINAL DA BATALHA ===");
        System.out.println("Dano total causado na batalha: " + totalDano);
        System.out.println("Derrotados - Guerreiro: " + derrotadosGuerreiro);
        System.out.println("Derrotados - Mago: " + derrotadosMago);
        System.out.println("Derrotados - Arqueiro: " + derrotadosArqueiro);
        System.out.println("Derrotados - Barbaro: " + derrotadosBarbaro);
        System.out.println("Personagens ainda na arena: " + contarLugaresOcupados());
    }
}