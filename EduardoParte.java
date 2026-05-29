
import java.util.Scanner;

public class Eduardo {
/* 1 codigo esta funcionando, classes só estao no projeto de outros membros, será juntado quando o main do projeto for organizado;
   2 o uso de muitos new Scanner tava dando problema no codigo, então uma solução foi colocar como parametro nas classes.*/


    public static String[][] menuContatos(String[][] mClientes, String[][] mContatos, Scanner scanner) {
        String opcao = "-1";
        while (!opcao.equals("0")) {
            System.out.println("\n--- GERENCIAR CONTATOS ---");
            System.out.println("1 - Incluir contato");
            System.out.println("2 - Listar contatos");
            System.out.println("3 - Listar contatos de um cliente");
            System.out.println("4 - Alterar contato");
            System.out.println("5 - Apagar contato");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");
            
            opcao = scanner.nextLine();
            
            if (opcao.equals("1")) {
                mContatos = incluirContato(mClientes, mContatos, scanner);
            } else if (opcao.equals("2")) {
                listarContatosTabela(mClientes, mContatos);
            } else if (opcao.equals("3")) {
                listarContatosDeUmCliente(mClientes, mContatos, scanner);
            } else if (opcao.equals("4")) {
                mContatos = alterarContato(mClientes, mContatos, scanner);
            } else if (opcao.equals("5")) {
                mContatos = apagarContato(mClientes, mContatos, scanner);
            } else if (!opcao.equals("0")) {
                System.out.println("Opção inválida!");
            }
        }
        return mContatos;
    }

    public static String[][] incluirContato(String[][] mClientes, String[][] mContatos, Scanner scanner) {
        System.out.print("Digite o código do cliente: ");
        String codCli = scanner.nextLine();
        int idxCli = buscarClientePorCodigo(mClientes, codCli);
        
        if (idxCli != -1) {
            System.out.println("Cliente encontrado: " + mClientes[idxCli][1]);
            
            mContatos = aumentarMatrizContatos(mContatos);
            int novoIdx = mContatos.length - 1;
            
            int maiorIdCont = 0;
            for (int i = 0; i < mContatos.length - 1; i++) {
                int idAtual = converterStringParaInt(mContatos[i][0]);
                if (idAtual > maiorIdCont) {
                    maiorIdCont = idAtual;
                }
            }
            mContatos[novoIdx][0] = String.valueOf(maiorIdCont + 1);
            mContatos[novoIdx][1] = codCli;
            
            System.out.println("Tipos sugeridos: Telefone, WhatsApp, Email, Instagram, Site, LinkedIn, Outro");
            System.out.print("Digite o tipo do contato: ");
            mContatos[novoIdx][2] = scanner.nextLine();
            System.out.print("Digite o valor do contato: ");
            mContatos[novoIdx][3] = scanner.nextLine();
            mContatos[novoIdx][4] = "ATIVO";
            
            System.out.println("✓ Contato incluído com sucesso!");
        } else {
            System.out.println("Erro: O contato não pode ser incluído pois o cliente não existe.");
        }
        return mContatos;
    }

    public static void listarContatosTabela(String[][] mClientes, String[][] mContatos) {
        System.out.println("CodCont | CodCli | Nome Cliente   | Tipo      | Valor             | Status");
        System.out.println("----------------------------------------------------------------------------");
        for (int i = 0; i < mContatos.length; i++) {
            String nomeCliente = "Não Localizado";
            int idxCli = buscarClientePorCodigo(mClientes, mContatos[i][1]);
            if (idxCli != -1) {
                nomeCliente = mClientes[idxCli][1];
            }
            System.out.println(String.format("%-7s | %-6s | %-14s | %-9s | %-17s | %s",
                    mContatos[i][0], mContatos[i][1], nomeCliente, mContatos[i][2], mContatos[i][3], mContatos[i][4]));
        }
    }

    public static void listarContatosDeUmCliente(String[][] mClientes, String[][] mContatos, Scanner scanner) {
        listarContatosTabela(mClientes, mContatos);
        System.out.print("Selecione o cliente que quer listar os contatos => ");
        String codCli = scanner.nextLine();
        
        System.out.println("CodCont | CodCli | Nome Cliente   | Tipo      | Valor             | Status");
        System.out.println("----------------------------------------------------------------------------");
        for (int i = 0; i < mContatos.length; i++) {
            if (mContatos[i][1].equals(codCli)) {
                String nomeCliente = "Não Localizado";
                int idxCli = buscarClientePorCodigo(mClientes, mContatos[i][1]);
                if (idxCli != -1) {
                    nomeCliente = mClientes[idxCli][1];
                }
                System.out.println(String.format("%-7s | %-6s | %-14s | %-9s | %-17s | %s",
                        mContatos[i][0], mContatos[i][1], nomeCliente, mContatos[i][2], mContatos[i][3], mContatos[i][4]));
            }
        }
    }

    public static String[][] alterarContato(String[][] mClientes, String[][] mContatos, Scanner scanner) {
        listarContatosTabela(mClientes, mContatos);
        System.out.print("Qual contato deseja alterar => ");
        String codCont = scanner.nextLine();
        int idx = buscarContatoPorCodigo(mContatos, codCont);
        
        if (idx != -1) {
            System.out.println("Contato encontrado:");
            System.out.println("CodCont | CodCli | Tipo      | Valor           | Status");
            System.out.println("--------------------------------------------------------");
            System.out.println(String.format("%-7s | %-6s | %-9s | %-15s | %s",
                    mContatos[idx][0], mContatos[idx][1], mContatos[idx][2], mContatos[idx][3], mContatos[idx][4]));
            
            System.out.print("Deseja alterar este contato? (S/N): ");
            String confirma = scanner.nextLine().toUpperCase();
            
            if (confirma.equals("S")) {
                System.out.println("Digite os novos dados:");
                System.out.print("Tipo: "); mContatos[idx][2] = scanner.nextLine();
                System.out.print("Valor: "); mContatos[idx][3] = scanner.nextLine();
                System.out.println("✓ Contato alterado com sucesso!");
            }
        } else {
            System.out.println("Contato não encontrado.");
        }
        return mContatos;
    }

    public static String[][] apagarContato(String[][] mClientes, String[][] mContatos, Scanner scanner) {
        listarContatosTabela(mClientes, mContatos);
        System.out.print("Qual contato deseja apagar => ");
        String codCont = scanner.nextLine();
        int idx = buscarContatoPorCodigo(mContatos, codCont);
        
        if (idx != -1) {
            System.out.println("Contato encontrado:");
            System.out.println("CodCont | CodCli | Tipo      | Valor           | Status");
            System.out.println("--------------------------------------------------------");
            System.out.println(String.format("%-7s | %-6s | %-9s | %-15s | %s",
                    mContatos[idx][0], mContatos[idx][1], mContatos[idx][2], mContatos[idx][3], mContatos[idx][4]));
            
            System.out.print("Confirma exclusão? (S/N): ");
            String confirma = scanner.nextLine().toUpperCase();
            
            if (confirma.equals("S")) {
                mContatos = removerLinhaContatos(mContatos, idx);
                System.out.println("✓ Contato removido fisicamente da matriz.");
            }
        } else {
            System.out.println("Contato não encontrado.");
        }
        return mContatos;
    }

    public static void exibirRelatorios(String[][] mClientes, String[][] mContatos) {
        System.out.println("\n========== RELATÓRIOS ==========");
        System.out.println("Clientes e total de contatos por cliente:");
        System.out.println("-----------------------------------------");
        
        for (int i = 0; i < mClientes.length; i++) {
            int contatosDoCliente = 0;
            for (int j = 0; j < mContatos.length; j++) {
                if (mContatos[j][1].equals(mClientes[i][0])) {
                    contatosDoCliente++;
                }
            }
            System.out.println("- Cliente: " + mClientes[i][1] + " (ID: " + mClientes[i][0] + ") | Qtd Contatos: " + contatosDoCliente);
        }
        
        int totalClientes = mClientes.length;
        int totalContatos = mContatos.length;
        double media = 0.0;
        if (totalClientes > 0) {
            media = (double) totalContatos / totalClientes;
        }
        
        System.out.println("\n--- Sumarização de dados ---");
        System.out.println("Total de clientes: " + totalClientes);
        System.out.println("Total de contatos: " + totalContatos);
        System.out.format("Contatos por cliente (média): %.2f\n", media);
        
        System.out.println("\nClientes sem contato:");
        boolean possuiSemContato = false;
        for (int i = 0; i < mClientes.length; i++) {
            boolean temContato = false;
            for (int j = 0; j < mContatos.length; j++) {
                if (mContatos[j][1].equals(mClientes[i][0])) {
                    temContato = true;
                    break;
                }
            }
            if (!temContato) {
                System.out.println("- " + mClientes[i][1] + " (ID: " + mClientes[i][0] + ")");
                possuiSemContato = true;
            }
        }
        if (!possuiSemContato) {
            System.out.println("(Nenhum cliente sem contato localizado)");
        }
        System.out.println("=================================");
    }

    public static int buscarContatoPorCodigo(String[][] mContatos, String codigo) {
        for (int i = 0; i < mContatos.length; i++) {
            if (mContatos[i][0].equals(codigo)) {
                return i;
            }
        }
        return -1;
    }

}
