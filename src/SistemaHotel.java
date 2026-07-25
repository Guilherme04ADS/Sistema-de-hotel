import java.util.ArrayList;
import java.util.Scanner;

public class SistemaHotel {
    private ArrayList<Hospede> hospedes = new ArrayList<>();
    private ArrayList<Quarto> quartos = new ArrayList<>();
    private ArrayList<Reserva> reservas = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private int opcao;
    private double totalArrecadado = 0;

    public void iniciar() {
        do {
            System.out.println("\n========== HOTEL ==========");
            System.out.println("1 - Cadastrar hóspede");
            System.out.println("2 - Cadastrar quarto");
            System.out.println("3 - Listar hóspedes");
            System.out.println("4 - Listar quartos");
            System.out.println("5 - Fazer reserva");
            System.out.println("6 - Finalizar reserva");
            System.out.println("7 - Buscar reserva");
            System.out.println("8 - Listar reservas");
            System.out.println("9 - Relatório");
            System.out.println("0 - Sair");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarHospede();
                    break;
                case 2:
                    cadastrarQuarto();
                    break;
                case 3:
                    listarHospedes();
                    break;
                case 4:
                    listarQuartos();
                    break;
                case 5:
                    fazerReserva();
                    break;
                case 6:
                    finalizarReserva();
                    break;
                case 7:
                    buscarReserva();
                    break;
                case 8:
                    listarReservas();
                    break;
                case 9:
                    mostrarRelatorio();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção não encontrada.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private void cadastrarHospede() {
        System.out.println("Digite o ID do hóspede:");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (buscarHospedePorId(id) != null) {
            System.out.println("Já existe um hóspede com esse ID.");
            return;
        }

        System.out.println("Digite o nome do hóspede:");
        String nome = scanner.nextLine();

        if (nome.trim().isEmpty()) {
            System.out.println("O nome não pode ser vazio!");
            return;
        }

        System.out.println("Digite o CPF do hóspede:");
        String cpf = scanner.nextLine();

        if (cpf.length() != 11) {
            System.out.println("CPF inválido.");
            return;
        }

        for (Hospede h : hospedes) {
            if (h.getCpf().equals(cpf)) {
                System.out.println("Já existe um hóspede com esse CPF.");
                return;
            }
        }

        System.out.println("Digite o telefone do hóspede:");
        String telefone = scanner.nextLine();

        Hospede novoHospede = new Hospede(id, nome, cpf, telefone);
        hospedes.add(novoHospede);
        System.out.println("Hóspede cadastrado com sucesso.");
    }

    private void cadastrarQuarto() {
        System.out.println("Digite o número do quarto:");
        int numero = scanner.nextInt();
        scanner.nextLine();

        if (buscarQuartoPorNumero(numero) != null) {
            System.out.println("Já existe um quarto com esse número.");
            return;
        }

        System.out.println("Digite o tipo do quarto:");
        String tipo = scanner.nextLine();

        System.out.println("Digite o preço da diária:");
        double precoDiaria = scanner.nextDouble();
        scanner.nextLine();

        if (precoDiaria < 0) {
            System.out.println("Preço não pode ser negativo.");
            return;
        }

        Quarto novoQuarto = new Quarto(numero, tipo, precoDiaria);
        quartos.add(novoQuarto);
        System.out.println("Quarto cadastrado com sucesso!");
    }

    private void listarHospedes() {
        if (hospedes.isEmpty()) {
            System.out.println("Lista de hóspedes vazia.");
            return;
        }
        System.out.println("Hóspedes cadastrados:");
        for (Hospede h : hospedes) {
            System.out.println("ID: " + h.getId());
            System.out.println("Nome: " + h.getNome());
            System.out.println("CPF: " + h.getCpf());
            System.out.println("Telefone: " + h.getTelefone());
            System.out.println("-----");
        }
    }

    private void listarQuartos() {
        if (quartos.isEmpty()) {
            System.out.println("Lista de quartos vazia.");
            return;
        }
        System.out.println("Quartos cadastrados:");
        for (Quarto q : quartos) {
            System.out.println(q.getNumero());
            System.out.println("Tipo: " + q.getTipo());
            System.out.printf("Diária: R$%.2f%n", q.getPrecoDiaria());
            System.out.println("Status: " + (q.isOcupado() ? "Ocupado" : "Livre"));
            System.out.println("----");
        }
    }

    private Hospede buscarHospedePorId(int id) {
        for (Hospede h : hospedes) {
            if (h.getId() == id) {
                return h;
            }
        }
        return null;
    }

    private Quarto buscarQuartoPorNumero(int numero) {
        for (Quarto q : quartos) {
            if (q.getNumero() == numero) {
                return q;
            }
        }
        return null;
    }

    private Reserva buscarReservaPorId(int idReserva) {
        for (Reserva r : reservas) {
            if (r.getIdReserva() == idReserva) {
                return r;
            }
        }
        return null;
    }

    private void fazerReserva() {
        System.out.println("Digite o número da reserva:");
        int idReserva = scanner.nextInt();
        scanner.nextLine();

        if (buscarReservaPorId(idReserva) != null) {
            System.out.println("Já existe uma reserva com esse ID.");
            return;
        }

        System.out.println("Digite o ID do hóspede:");
        int idHospede = scanner.nextInt();
        scanner.nextLine();

        Hospede hospede = buscarHospedePorId(idHospede);
        if (hospede == null) {
            System.out.println("Hóspede não existe.");
            return;
        }

        System.out.println("Digite o número do quarto:");
        int numeroQuarto = scanner.nextInt();
        scanner.nextLine();

        Quarto quartoEscolhido = buscarQuartoPorNumero(numeroQuarto);
        if (quartoEscolhido == null) {
            System.out.println("Quarto não existe.");
            return;
        }

        if (quartoEscolhido.isOcupado()) {
            System.out.println("Quarto já está ocupado.");
            return;
        }

        System.out.println("Digite a quantidade de dias:");
        int dias = scanner.nextInt();
        scanner.nextLine();

        if (dias <= 0) {
            System.out.println("Quantidade de dias deve ser maior que zero.");
            return;
        }

        Reserva novaReserva = new Reserva(idReserva, hospede, quartoEscolhido, dias);
        reservas.add(novaReserva);
        quartoEscolhido.ocupar();
        System.out.println("Reserva feita com sucesso.");
    }

    private void finalizarReserva() {
        System.out.println("Digite o número da reserva para finalizar:");
        int idReserva = scanner.nextInt();
        scanner.nextLine();

        Reserva reserva = buscarReservaPorId(idReserva);
        if (reserva == null) {
            System.out.println("Reserva não encontrada.");
            return;
        }

        reserva.getQuarto().liberar();
        totalArrecadado += reserva.getValorTotal();
        reservas.remove(reserva);
        System.out.println("Reserva finalizada com sucesso.");
    }

    private void buscarReserva() {
        System.out.println("Digite o número da reserva que deseja buscar:");
        int idReserva = scanner.nextInt();
        scanner.nextLine();

        Reserva r = buscarReservaPorId(idReserva);
        if (r == null) {
            System.out.println("Reserva não encontrada.");
            return;
        }

        System.out.println("Reserva: " + r.getIdReserva());
        System.out.println("Hóspede: " + r.getHospede().getNome());
        System.out.println("Quarto: " + r.getQuarto().getNumero());
        System.out.println("Dias: " + r.getDias());
        System.out.printf("Total: R$%.2f%n", r.getValorTotal());
    }

    private void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("Lista de reservas vazia.");
            return;
        }
        System.out.println("Lista de reservas:");
        for (Reserva r : reservas) {
            System.out.println("Reserva: " + r.getIdReserva());
            System.out.println("Hóspede: " + r.getHospede().getNome());
            System.out.println("Quarto: " + r.getQuarto().getNumero());
            System.out.println("Dias: " + r.getDias());
            System.out.printf("Total: R$%.2f%n", r.getValorTotal());
            System.out.println("----");
        }
    }

    private void mostrarRelatorio() {
        int livres = 0;
        int ocupados = 0;

        for (Quarto q : quartos) {
            if (q.isOcupado()) {
                ocupados++;
            } else {
                livres++;
            }
        }

        System.out.println("===== RELATÓRIO =====");
        System.out.println("Quartos Livres: " + livres);
        System.out.println("Quartos Ocupados: " + ocupados);
        System.out.printf("Total arrecadado: R$%.2f%n", totalArrecadado);
    }
}