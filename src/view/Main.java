package view;

import dao.PetDAO;
import dao.TutorDAO;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import model.Pet;
import model.Tutor;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PetDAO petDAO = new PetDAO();
        TutorDAO tutorDAO = new TutorDAO();

        while (true) {
            imprimirMenu();
            Integer opcao = lerInteiro(scanner, "Escolha uma opção: ", 1);

            if (opcao == null) {
                System.out.println("\nEntrada encerrada. Saindo do sistema...");
                break;
            }

            switch (opcao) {
                case 1:
                    cadastrarPet(scanner, petDAO, tutorDAO);
                    break;

                case 2:
                    listarPets(petDAO);
                    break;

                case 3:
                    System.out.println("Saindo do sistema...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Opção inválida! Escolha 1, 2 ou 3.");
            }
        }

        scanner.close();
    }

    private static void imprimirMenu() {
        System.out.println("\n=== SISTEMA DA CLÍNICA VETERINÁRIA ===");
        System.out.println("1 - Cadastrar Novo Pet");
        System.out.println("2 - Listar Pets");
        System.out.println("3 - Sair");
    }

    private static void cadastrarPet(Scanner scanner, PetDAO petDAO, TutorDAO tutorDAO) {
        try {
            List<Tutor> tutores = tutorDAO.listarTodos();

            if (tutores.isEmpty()) {
                System.out.println("Nenhum tutor cadastrado. Execute src/model/scheme.sql antes de cadastrar pets.");
                return;
            }

            System.out.println("\n--- Tutores disponíveis ---");
            for (Tutor tutor : tutores) {
                System.out.println("ID: " + tutor.getId()
                        + " | Nome: " + tutor.getNome()
                        + " | Telefone: " + tutor.getTelefone());
            }

            Pet pet = new Pet();

            String nome = lerTextoObrigatorio(scanner, "Nome do Pet: ");
            if (nome == null) {
                return;
            }
            pet.setNome(nome);

            String especie = lerTextoObrigatorio(scanner, "Espécie: ");
            if (especie == null) {
                return;
            }
            pet.setEspecie(especie);

            System.out.print("Raça (Enter para SRD): ");
            if (!scanner.hasNextLine()) {
                return;
            }
            pet.setRaca(scanner.nextLine().trim());

            Integer idade = lerInteiro(scanner, "Idade: ", 0);
            if (idade == null) {
                return;
            }
            pet.setIdade(idade);

            Integer idTutor = lerInteiro(scanner, "ID do Tutor: ", 1);
            if (idTutor == null) {
                return;
            }
            pet.setIdTutor(idTutor);

            int idGerado = petDAO.salvar(pet);
            System.out.println("Pet cadastrado com sucesso!"
                    + (idGerado > 0 ? " (ID " + idGerado + ")" : ""));
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar pet: " + e.getMessage());
        }
    }

    private static void listarPets(PetDAO petDAO) {
        System.out.println("\n--- Lista de Pets Cadastrados ---");

        try {
            List<Pet> lista = petDAO.listarTodos();

            if (lista.isEmpty()) {
                System.out.println("Nenhum pet cadastrado.");
                return;
            }

            for (Pet pet : lista) {
                System.out.println("ID: " + pet.getId()
                        + " | Nome: " + pet.getNome()
                        + " | Espécie: " + pet.getEspecie()
                        + " | Raça: " + pet.getRaca()
                        + " | Idade: " + pet.getIdade() + " anos"
                        + " | ID Tutor: " + pet.getIdTutor());
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar pets: " + e.getMessage());
        }
    }

    private static String lerTextoObrigatorio(Scanner scanner, String rotulo) {
        while (true) {
            System.out.print(rotulo);
            if (!scanner.hasNextLine()) {
                return null;
            }

            String valor = scanner.nextLine().trim();
            if (!valor.isEmpty()) {
                return valor;
            }

            System.out.println("Este campo não pode ficar vazio.");
        }
    }

    private static Integer lerInteiro(Scanner scanner, String rotulo, int minimo) {
        while (true) {
            System.out.print(rotulo);
            if (!scanner.hasNextLine()) {
                return null;
            }

            String valor = scanner.nextLine().trim();
            try {
                int numero = Integer.parseInt(valor);
                if (numero < minimo) {
                    System.out.println("Digite um número maior ou igual a " + minimo + ".");
                    continue;
                }
                return numero;
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números inteiros!");
            }
        }
    }
}
