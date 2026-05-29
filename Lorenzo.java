
package lorenzo;

import java.util.Scanner;

public class Lorenzo {
    
    
    public static String[][] menuClientes(String[][] mClientes, String[][] mContatos, Scanner scanner) {
        String opcao = "-1";
        while (!opcao.equals("0")) {
            System.out.println("\n--- GERENCIAR CLIENTES ---");
            System.out.println("1 - Incluir cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Consultar cliente por código");
            System.out.println("4 - Alterar cliente");
            System.out.println("5 - Apagar cliente");
            System.out.println("6 - Ordenar por nome");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");
            
            opcao = scanner.nextLine();
            
            if (opcao.equals("1")) {
                mClientes = incluirCliente(mClientes, scanner);
            } else if (opcao.equals("2")) {
                listarClientesTabela(mClientes);
            } else if (opcao.equals("3")) {
                consultarClientePorCodigo(mClientes, scanner);
            } else if (opcao.equals("4")) {
                mClientes = alterarCliente(mClientes, scanner);
            } else if (opcao.equals("5")) {
                mClientes = apagarCliente(mClientes, mContatos, scanner);
            } else if (opcao.equals("6")) {
                mClientes = ordenarClientesPorNome(mClientes);
            } else if (!opcao.equals("0")) {
                System.out.println("Opção inválida!");
            }
        }
        return mClientes;
    }

    public static String[][] incluirCliente(String[][] mClientes, Scanner scanner) {
        mClientes = aumentarMatrizClientes(mClientes);
        int novoIndex = mClientes.length - 1;
        
        int maiorId = 0;
        for (int i = 0; i < mClientes.length - 1; i++) {
            int idAtual = converterStringParaInt(mClientes[i][0]);
            if (idAtual > maiorId) {
                maiorId = idAtual;
            }
        }
        mClientes[novoIndex][0] = String.valueOf(maiorId + 1);
        
        System.out.print("Nome: ");
        mClientes[novoIndex][1] = scanner.nextLine();
        System.out.print("CPF ou CNPJ: ");
        mClientes[novoIndex][2] = scanner.nextLine();
        System.out.print("Data de nascimento: ");
        mClientes[novoIndex][3] = scanner.nextLine();
        System.out.print("Sexo: ");
        mClientes[novoIndex][4] = scanner.nextLine();
        System.out.print("Cidade: ");
        mClientes[novoIndex][5] = scanner.nextLine();
        System.out.print("Estado: ");
        mClientes[novoIndex][6] = scanner.nextLine();
        System.out.print("Status: ");
        mClientes[novoIndex][7] = scanner.nextLine().toUpperCase();
        
        System.out.println("✓ Cliente incluído com sucesso! Código gerado: " + mClientes[novoIndex][0]);
        return mClientes;
    }

    public static void listarClientesTabela(String[][] mClientes) {
        System.out.println("Código | Nome           | CPF/CNPJ   | Nascimento  | Sexo | Cidade         | Estado | Status");
        System.out.println("--------------------------------------------------------------------------------------------");
        for (int i = 0; i < mClientes.length; i++) {
            System.out.println(String.format("%-6s | %-14s | %-10s | %-11s | %-4s | %-14s | %-6s | %s",
                    mClientes[i][0], mClientes[i][1], mClientes[i][2], mClientes[i][3], 
                    mClientes[i][4], mClientes[i][5], mClientes[i][6], mClientes[i][7]));
        }
    }

    public static void consultarClientePorCodigo(String[][] mClientes, Scanner scanner) {
        System.out.print("Digite o código do cliente para consulta: ");
        String codigo = scanner.nextLine();
        int idx = buscarClientePorCodigo(mClientes, codigo);
        
        if (idx != -1) {
            System.out.println("\nCliente encontrado:");
            System.out.println("Código | Nome           | CPF/CNPJ   | Nascimento  | Sexo | Cidade         | Estado | Status");
            System.out.println("--------------------------------------------------------------------------------------------");
            System.out.println(String.format("%-6s | %-14s | %-10s | %-11s | %-4s | %-14s | %-6s | %s",
                    mClientes[idx][0], mClientes[idx][1], mClientes[idx][2], mClientes[idx][3], 
                    mClientes[idx][4], mClientes[idx][5], mClientes[idx][6], mClientes[idx][7]));
        } else {
            System.out.println("Cliente não encontrado.");
        }
    }


    public static String[][] alterarCliente(String[][] mClientes, Scanner scanner) {
        listarClientesTabela(mClientes);
        System.out.print("Qual cliente deseja alterar => ");
        String codigo = scanner.nextLine();
        int idx = buscarClientePorCodigo(mClientes, codigo);
        
        if (idx != -1) {
            System.out.println("Cliente encontrado:");
            System.out.println("Código | Nome           | CPF/CNPJ   | Nascimento  | Sexo | Cidade         | Estado | Status");
            System.out.println("--------------------------------------------------------------------------------------------");
            System.out.println(String.format("%-6s | %-14s | %-10s | %-11s | %-4s | %-14s | %-6s | %s",
                    mClientes[idx][0], mClientes[idx][1], mClientes[idx][2], mClientes[idx][3], 
                    mClientes[idx][4], mClientes[idx][5], mClientes[idx][6], mClientes[idx][7]));
            
            System.out.print("Deseja alterar este cliente? (S/N): ");
            String confirma = scanner.nextLine().toUpperCase();
            
            if (confirma.equals("S")) {
                System.out.println("Digite os novos dados:");
                System.out.print("Nome: "); mClientes[idx][1] = scanner.nextLine();
                System.out.print("CPF: "); mClientes[idx][2] = scanner.nextLine();
                System.out.print("Data de Nascimento: "); mClientes[idx][3] = scanner.nextLine();
                System.out.print("Sexo: "); mClientes[idx][4] = scanner.nextLine();
                System.out.print("Cidade: "); mClientes[idx][5] = scanner.nextLine();
                System.out.print("Estado: "); mClientes[idx][6] = scanner.nextLine();
                System.out.print("Status: "); mClientes[idx][7] = scanner.nextLine().toUpperCase();
                System.out.println("✓ Cliente alterado com sucesso!");
            }
        } else {
            System.out.println("Cliente não encontrado.");
        }
        return mClientes;
    }

    public static String[][] apagarCliente(String[][] mClientes, String[][] mContatos, Scanner scanner) {
        listarClientesTabela(mClientes);
        System.out.print("Qual cliente deseja apagar => ");
        String codigo = scanner.nextLine();
        int idx = buscarClientePorCodigo(mClientes, codigo);
        
        if (idx != -1) {
            System.out.println("Cliente encontrado:");
            System.out.println("Código | Nome           | CPF/CNPJ   | Nascimento  | Sexo | Cidade         | Estado | Status");
            System.out.println("--------------------------------------------------------------------------------------------");
            System.out.println(String.format("%-6s | %-14s | %-10s | %-11s | %-4s | %-14s | %-6s | %s",
                    mClientes[idx][0], mClientes[idx][1], mClientes[idx][2], mClientes[idx][3], 
                    mClientes[idx][4], mClientes[idx][5], mClientes[idx][6], mClientes[idx][7]));
            
            System.out.print("Confirma exclusão? (S/N): ");
            String confirma = scanner.nextLine().toUpperCase();
            
            if (confirma.equals("S")) {
                // Remove todos os contatos associados ao código do cliente de forma física em cascata
                for (int i = 0; i < mContatos.length; i++) {
                    if (mContatos[i][1].equals(codigo)) {
                        mContatos = removerLinhaContatos(mContatos, i);
                        i--; 
                    }
                }
                mClientes = removerLinhaClientes(mClientes, idx);
                System.out.println("✓ Cliente e todos os seus contatos foram apagados com sucesso.");
            }
        } else {
            System.out.println("Cliente não encontrado.");
        }
        return mClientes;
    }

    public static String[][] ordenarClientesPorNome(String[][] matrizClientes) {
        for (int i = 0; i < matrizClientes.length - 1; i++) {
            for (int j = 0; j < matrizClientes.length - 1 - i; j++) {
                if (compararNomeCharPorChar(matrizClientes[j][1], matrizClientes[j + 1][1]) > 0) {
                    trocarLinhas(matrizClientes, j, j + 1);
                }
            }
        }
        System.out.println("✓ Clientes ordenados por nome com sucesso!");
        return matrizClientes;
    }

    public static int buscarClientePorCodigo(String[][] mClientes, String codigo) {
        for (int i = 0; i < mClientes.length; i++) {
            if (mClientes[i][0].equals(codigo)) {
                return i;
            }
        }
        return -1;
    }
    
}
