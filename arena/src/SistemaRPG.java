import java.util.Scanner;

public class SistemaRPG {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Arena arena = new Arena(10);
        int opcao;

        do {
            System.out.println("\n=== ARENA RPG - PETROPOLIS ===");
            System.out.println("Lugares ocupados: " + arena.contarLugaresOcupados()
                    + "/" + arena.getCapacidade());
            System.out.println("1 - Cadastrar personagem");
            System.out.println("2 - Listar personagens");
            System.out.println("3 - Registrar ataque");
            System.out.println("4 - Encerrar e ver relatorio");
            System.out.print("Escolha uma opcao: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Digite um numero valido.");
                scanner.nextLine();
                opcao = 0;
            }

            switch (opcao) {
                case 1:
                    if (arena.buscarPrimeiroLugarLivre() == -1) {
                        System.out.println("A arena esta cheia (10/10 lugares ocupados).");
                        break;
                    }

                    System.out.print("Nome do personagem: ");
                    String nome = scanner.nextLine().trim();

                    if (nome.isEmpty()) {
                        System.out.println("Nome invalido.");
                        break;
                    }

                    if (arena.buscarIndicePorNome(nome) != -1) {
                        System.out.println("Ja existe um personagem com esse nome na arena.");
                        break;
                    }

                    int classeOpcao = 0;
                    while (classeOpcao < 1 || classeOpcao > 4) {
                        System.out.println("Classe: 1 - Guerreiro | 2 - Mago | 3 - Arqueiro | 4 - Barbaro");
                        System.out.print("Escolha a classe: ");
                        if (scanner.hasNextInt()) {
                            classeOpcao = scanner.nextInt();
                            scanner.nextLine();
                        } else {
                            scanner.nextLine();
                            classeOpcao = 0;
                        }
                        if (classeOpcao < 1 || classeOpcao > 4) {
                            System.out.println("Classe invalida. Escolha de 1 a 4.");
                        }
                    }

                    int nivel = 0;
                    while (nivel < 1) {
                        System.out.print("Nivel (inteiro >= 1): ");
                        if (scanner.hasNextInt()) {
                            nivel = scanner.nextInt();
                            scanner.nextLine();
                        } else {
                            scanner.nextLine();
                            nivel = 0;
                        }
                        if (nivel < 1) {
                            System.out.println("Nivel invalido! Digite um numero inteiro maior ou igual a 1.");
                        }
                    }

                    int atributoProprio = 0;
                    String nomeAtributo = "";
                    if (classeOpcao == 1) {
                        nomeAtributo = "Forca";
                    } else if (classeOpcao == 2) {
                        nomeAtributo = "Poder Magico";
                    } else if (classeOpcao == 3) {
                        nomeAtributo = "Precisao";
                    } else {
                        nomeAtributo = "Furia";
                    }

                    while (atributoProprio < 1 || atributoProprio > 10) {
                        System.out.print(nomeAtributo + " (1 a 10): ");
                        if (scanner.hasNextInt()) {
                            atributoProprio = scanner.nextInt();
                            scanner.nextLine();
                        } else {
                            scanner.nextLine();
                            atributoProprio = 0;
                        }
                        if (atributoProprio < 1 || atributoProprio > 10) {
                            System.out.println("Valor invalido! Digite um numero de 1 a 10.");
                        }
                    }

                    Personagem novoPersonagem;
                    if (classeOpcao == 1) {
                        novoPersonagem = new Guerreiro(nome, nivel, atributoProprio);
                    } else if (classeOpcao == 2) {
                        novoPersonagem = new Mago(nome, nivel, atributoProprio);
                    } else if (classeOpcao == 3) {
                        novoPersonagem = new Arqueiro(nome, nivel, atributoProprio);
                    } else {
                        novoPersonagem = new Barbaro(nome, nivel, atributoProprio);
                    }

                    if (arena.cadastrarPersonagem(novoPersonagem)) {
                        System.out.println("Personagem cadastrado na arena!");
                    } else {
                        System.out.println("Nao foi possivel cadastrar o personagem.");
                    }
                    break;

                case 2:
                    arena.listarPersonagens();
                    break;

                case 3:
                    System.out.print("Nome do atacante: ");
                    String atacante = scanner.nextLine().trim();
                    System.out.print("Nome do alvo: ");
                    String alvo = scanner.nextLine().trim();
                    arena.registrarAtaque(atacante, alvo);
                    break;

                case 4:
                    arena.exibirRelatorioFinal();
                    break;

                default:
                    System.out.println("Opcao invalida. Tente novamente.");
                    break;
            }
        } while (opcao != 4);

        scanner.close();
    }
}