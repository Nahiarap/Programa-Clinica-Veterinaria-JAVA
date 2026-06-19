package clinica;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final List<Animal> clinicaAnimais = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = inicializarScanner();
        boolean executando = true;

        System.out.println("=================================================");
        System.out.println("     SISTEMA DE CLÍNICA VETERINÁRIA - VET CARE   ");
        System.out.println("=================================================");

        while (executando) {
            exibirMenuPrincipal();
            int opcao = lerOpcaoMenu(scanner, 1, 4);

            switch (opcao) {
                case 1:
                    cadastrarAnimalMenu(scanner);
                    break;
                case 2:
                    exibirAnimaisCadastrados(scanner);
                    break;
                case 3:
                    buscarAnimalMenu(scanner);
                    break;
                case 4:
                    System.out.println("\nEncerrando o sistema de clínica veterinária. Obrigado!");
                    executando = false;
                    break;
            }
        }
        scanner.close();
    }

    /**
     * Inicializa o Scanner utilizando a codificação padrão do console detectada.
     */
    private static Scanner inicializarScanner() {
        String encoding = System.getProperty("console.encoding");
        if (encoding == null) {
            encoding = System.getProperty("sun.stdout.encoding");
        }
        if (encoding == null) {
            encoding = System.getProperty("file.encoding");
        }
        try {
            return new Scanner(System.in, encoding);
        } catch (Exception e) {
            return new Scanner(System.in);
        }
    }

    /**
     * Lê uma linha da entrada de forma segura para acentuação usando System.console() se disponível,
     * ou caindo de volta para o Scanner inicializado com codificação detectada.
     */
    private static String lerLinha(Scanner scanner) {
        if (System.console() != null) {
            return System.console().readLine();
        }
        return scanner.nextLine();
    }

    /**
     * Exibe o menu principal do sistema.
     */
    private static void exibirMenuPrincipal() {
        System.out.println("\n----------------- MENU PRINCIPAL -----------------");
        System.out.println("1. Cadastrar animal");
        System.out.println("2. Exibir animais cadastrados");
        System.out.println("3. Buscar animal");
        System.out.println("4. Encerrar sistema");
        System.out.println("--------------------------------------------------");
    }

    /**
     * Valida e lê a opção digitada pelo usuário dentro de um intervalo.
     */
    private static int lerOpcaoMenu(Scanner scanner, int min, int max) {
        while (true) {
            System.out.print("Escolha uma opção: ");
            String input = lerLinha(scanner).trim();
            try {
                int opcao = Integer.parseInt(input);
                if (opcao >= min && opcao <= max) {
                    return opcao;
                }
                System.out.println("Erro: Opção inválida. Escolha um número entre " + min + " e " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Erro: Entrada inválida. Por favor, digite um número inteiro.");
            }
        }
    }

    /**
     * Menu para cadastro de animais.
     */
    private static void cadastrarAnimalMenu(Scanner scanner) {
        System.out.println("\n--- CADASTRAR ANIMAL ---");
        System.out.println("1. Cadastrar cachorro");
        System.out.println("2. Cadastrar gato");
        System.out.println("------------------------");

        int tipo = lerOpcaoMenu(scanner, 1, 2);

        try {
            System.out.print("Nome do animal: ");
            String nome = lerLinha(scanner).trim();
            if (nome.isEmpty()) {
                throw new CadastroInvalidoException("O nome do animal não pode ser vazio.");
            }

            System.out.print("Idade do animal (anos): ");
            String idadeStr = lerLinha(scanner).trim();
            int idade;
            try {
                idade = Integer.parseInt(idadeStr);
                if (idade < 0) {
                    throw new CadastroInvalidoException("A idade não pode ser negativa.");
                }
            } catch (NumberFormatException e) {
                throw new CadastroInvalidoException("A idade deve ser um número inteiro válido.");
            }

            System.out.print("Peso do animal (kg): ");
            String pesoStr = lerLinha(scanner).trim();
            double peso;
            try {
                // Substitui vírgula por ponto para evitar problemas de locale regional
                peso = Double.parseDouble(pesoStr.replace(',', '.'));
                if (peso <= 0) {
                    throw new CadastroInvalidoException("O peso deve ser um valor positivo maior que zero.");
                }
            } catch (NumberFormatException e) {
                throw new CadastroInvalidoException("O peso deve ser um valor numérico válido.");
            }

            System.out.print("Nome do tutor: ");
            String nomeTutor = lerLinha(scanner).trim();
            if (nomeTutor.isEmpty()) {
                throw new CadastroInvalidoException("O nome do tutor não pode ser vazio.");
            }

            System.out.print("Raça: ");
            String raca = lerLinha(scanner).trim();
            if (raca.isEmpty()) {
                throw new CadastroInvalidoException("A raça não pode ser vazia.");
            }

            if (tipo == 1) {
                // Cachorro
                System.out.print("Porte do cachorro (pequeno, médio, grande): ");
                String porteInput = lerLinha(scanner).trim();
                String porte;
                if (porteInput.equalsIgnoreCase("pequeno") ||
                    porteInput.equalsIgnoreCase("médio") ||
                    porteInput.equalsIgnoreCase("medio") ||
                    porteInput.equalsIgnoreCase("grande")) {
                    // Padroniza o porte para salvar no formato correto
                    porte = (porteInput.equalsIgnoreCase("medio")) ? "médio" : porteInput.toLowerCase();
                } else {
                    throw new CadastroInvalidoException("Porte inválido. Escolha entre 'pequeno', 'médio' ou 'grande'.");
                }

                System.out.print("Situação da vacina contra raiva (vacinado/não vacinado): ");
                String vacinaInput = lerLinha(scanner).trim();
                boolean vacinado;
                if (vacinaInput.equalsIgnoreCase("vacinado")) {
                    vacinado = true;
                } else if (vacinaInput.equalsIgnoreCase("não vacinado") || 
                           vacinaInput.equalsIgnoreCase("nao vacinado")) {
                    vacinado = false;
                } else {
                    throw new CadastroInvalidoException("Situação da vacina inválida. Escolha 'vacinado' ou 'não vacinado'.");
                }

                System.out.print("Situação de adestramento (adestrado/não adestrado): ");
                String adestramentoInput = lerLinha(scanner).trim();
                boolean adestrado;
                if (adestramentoInput.equalsIgnoreCase("adestrado")) {
                    adestrado = true;
                } else if (adestramentoInput.equalsIgnoreCase("não adestrado") || 
                           adestramentoInput.equalsIgnoreCase("nao adestrado")) {
                    adestrado = false;
                } else {
                    throw new CadastroInvalidoException("Situação de adestramento inválida. Escolha 'adestrado' ou 'não adestrado'.");
                }

                Cachorro cachorro = new Cachorro(nome, idade, peso, nomeTutor, raca, porte, vacinado, adestrado);
                clinicaAnimais.add(cachorro);
                System.out.println("\n[SUCESSO] Cachorro cadastrado com sucesso!");
                System.out.println("Código gerado: " + cachorro.getCodigo());

            } else {
                // Gato
                System.out.print("Tipo de pelagem (curta, média, longa): ");
                String pelagemInput = lerLinha(scanner).trim();
                String pelagem;
                if (pelagemInput.equalsIgnoreCase("curta") ||
                    pelagemInput.equalsIgnoreCase("média") ||
                    pelagemInput.equalsIgnoreCase("media") ||
                    pelagemInput.equalsIgnoreCase("longa")) {
                    // Padroniza a pelagem para salvar no formato correto
                    pelagem = (pelagemInput.equalsIgnoreCase("media")) ? "média" : pelagemInput.toLowerCase();
                } else {
                    throw new CadastroInvalidoException("Tipo de pelagem inválido. Escolha entre 'curta', 'média' ou 'longa'.");
                }

                System.out.print("Situação de castração (castrado/não castrado): ");
                String castracaoInput = lerLinha(scanner).trim();
                boolean castrado;
                if (castracaoInput.equalsIgnoreCase("castrado")) {
                    castrado = true;
                } else if (castracaoInput.equalsIgnoreCase("não castrado") || 
                           castracaoInput.equalsIgnoreCase("nao castrado")) {
                    castrado = false;
                } else {
                    throw new CadastroInvalidoException("Situação de castração inválida. Escolha 'castrado' ou 'não castrado'.");
                }

                System.out.print("Temperamento do gato (calmo/agressivo): ");
                String temperamentoInput = lerLinha(scanner).trim();
                String temperamento;
                if (temperamentoInput.equalsIgnoreCase("calmo") ||
                    temperamentoInput.equalsIgnoreCase("agressivo")) {
                    temperamento = temperamentoInput.toLowerCase();
                } else {
                    throw new CadastroInvalidoException("Temperamento inválido. Escolha entre 'calmo' ou 'agressivo'.");
                }

                Gato gato = new Gato(nome, idade, peso, nomeTutor, raca, pelagem, castrado, temperamento);
                clinicaAnimais.add(gato);
                System.out.println("\n[SUCESSO] Gato cadastrado com sucesso!");
                System.out.println("Código gerado: " + gato.getCodigo());
            }

        } catch (CadastroInvalidoException e) {
            System.out.println("\n[ERRO] Não foi possível realizar o cadastro.");
            System.out.println("Detalhe do erro: " + e.getMessage());
        }
        System.out.println("Retornando ao menu principal...");
    }

    /**
     * Exibe todos os animais cadastrados.
     */
    private static void exibirAnimaisCadastrados(Scanner scanner) {
        System.out.println("\n=== ANIMAIS CADASTRADOS ===");
        if (clinicaAnimais.isEmpty()) {
            System.out.println("Nenhum animal cadastrado no sistema.");
        } else {
            for (Animal animal : clinicaAnimais) {
                System.out.println("--------------------------------------------------");
                System.out.println(animal);
            }
            System.out.println("--------------------------------------------------");
            System.out.println("Total de animais: " + clinicaAnimais.size());
        }
        System.out.print("\nPressione ENTER para retornar ao menu principal...");
        lerLinha(scanner);
    }

    /**
     * Menu para busca de animais.
     */
    private static void buscarAnimalMenu(Scanner scanner) {
        System.out.println("\n--- BUSCAR ANIMAL ---");
        System.out.println("1. Buscar por código");
        System.out.println("2. Buscar por nome");
        System.out.println("---------------------");

        int opcaoBusca = lerOpcaoMenu(scanner, 1, 2);

        if (opcaoBusca == 1) {
            // Busca por código
            System.out.print("Digite o código do animal: ");
            String codigoStr = lerLinha(scanner).trim();
            try {
                int codigo = Integer.parseInt(codigoStr);
                Animal animalEncontrado = null;
                for (Animal animal : clinicaAnimais) {
                    if (animal.getCodigo() == codigo) {
                        animalEncontrado = animal;
                        break;
                    }
                }

                if (animalEncontrado != null) {
                    System.out.println("\nAnimal localizado:");
                    System.out.println("--------------------------------------------------");
                    System.out.println(animalEncontrado);
                    System.out.println("--------------------------------------------------");
                } else {
                    System.out.println("\nNenhum animal encontrado com o código: " + codigo);
                }
            } catch (NumberFormatException e) {
                System.out.println("\nCódigo inválido! O código deve ser um número inteiro.");
            }
            System.out.println("Retornando ao menu principal...");

        } else {
            // Busca por nome (usando contains para busca parcial)
            System.out.print("Digite o termo de busca para o nome: ");
            String termoBusca = lerLinha(scanner).trim();

            if (termoBusca.isEmpty()) {
                System.out.println("\nO termo de busca não pode ser vazio.");
                System.out.println("Retornando ao menu principal...");
                return;
            }

            List<Animal> encontrados = new ArrayList<>();
            for (Animal animal : clinicaAnimais) {
                // Realiza a busca sem diferenciar maiúsculas/minúsculas para maior facilidade de uso, 
                // mas também atende à instrução com o contains.
                if (animal.getNome().toLowerCase().contains(termoBusca.toLowerCase())) {
                    encontrados.add(animal);
                }
            }

            if (!encontrados.isEmpty()) {
                System.out.println("\nResultados encontrados para \"" + termoBusca + "\":");
                for (Animal animal : encontrados) {
                    System.out.println("--------------------------------------------------");
                    System.out.println(animal);
                }
                System.out.println("--------------------------------------------------");
            } else {
                System.out.println("\nNenhum animal encontrado contendo o nome: " + termoBusca);
            }

            System.out.print("\nPressione ENTER para retornar ao menu principal...");
            lerLinha(scanner);
        }
    }
}
