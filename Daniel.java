/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package daniel;

/**
 *
 * @author danie
 */
public class Daniel {

    public static String[][] aumentarMatrizClientes(String[][] matrizClientes) {
        String[][] novaMatriz = new String[matrizClientes.length + 1][8];
        for (int i = 0; i < matrizClientes.length; i++) {
            copiarLinha(matrizClientes[i], novaMatriz[i]);
        }
        return novaMatriz;
    }

    public static String[][] aumentarMatrizContatos(String[][] matrizContatos) {
        String[][] novaMatriz = new String[matrizContatos.length + 1][5];
        for (int i = 0; i < matrizContatos.length; i++) {
            copiarLinha(matrizContatos[i], novaMatriz[i]);
        }
        return novaMatriz;
    }

    public static String[][] removerLinhaClientes(String[][] matriz, int indexParaRemover) {
        String[][] novaMatriz = new String[matriz.length - 1][8];
        int novoIdx = 0;
        for (int i = 0; i < matriz.length; i++) {
            if (i != indexParaRemover) {
                copiarLinha(matriz[i], novaMatriz[novoIdx]);
                novoIdx++;
            }
        }
        return novaMatriz;
    }

    public static String[][] removerLinhaContatos(String[][] matriz, int indexParaRemover) {
        String[][] novaMatriz = new String[matriz.length - 1][5];
        int novoIdx = 0;
        for (int i = 0; i < matriz.length; i++) {
            if (i != indexParaRemover) {
                copiarLinha(matriz[i], novaMatriz[novoIdx]);
                novoIdx++;
            }
        }
        return novaMatriz;
    }

    public static void copiarLinha(String[] origem, String[] destino) {
        for (int i = 0; i < origem.length; i++) {
            destino[i] = origem[i];
        }
    }

    /*  esse temp é uma variavel temporaria*/
    public static void trocarLinhas(String[][] matriz, int linha1, int linha2) {
        String[] temp = matriz[linha1];
        matriz[linha1] = matriz[linha2];
        matriz[linha2] = temp;
    }

    public static int compararNomeCharPorChar(String nome1, String nome2) {
        String n1 = nome1.toUpperCase();
        String n2 = nome2.toUpperCase();

        int tamMinimo;
        if (n1.length() < n2.length()) {
            tamMinimo = n1.length();
        } else {
            tamMinimo = n2.length();
        }

        for (int i = 0; i < tamMinimo; i++) {
            if (n1.charAt(i) < n2.charAt(i)) {
                return -1;
            }
            if (n1.charAt(i) > n2.charAt(i)) {
                return 1;
            }
        }

        if (n1.length() < n2.length()) {
            return -1;
        }
        if (n1.length() > n2.length()) {
            return 1;
        }

        return 0;
    }

    public static int converterStringParaInt(String texto) {
        int resultado = 0;
        for (int i = 0; i < texto.length(); i++) {
            char caractere = texto.charAt(i);
            if (caractere >= '0' && caractere <= '9') {
                resultado = resultado * 10 + (caractere - '0');
            }
        }
        return resultado;
    }
}
