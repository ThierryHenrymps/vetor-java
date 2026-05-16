package service;

import javax.swing.JOptionPane;

public class MatrizService{

    public static void matrizService(){
        int matrizA[][] = new int[2][2];
        int matrizB[][] = new int[2][2];
        int resultado[][] = new int[2][2];




        JOptionPane.showMessageDialog(null, "Digite a primeira matriz(A): ");
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 2; j++){
                matrizA[i][j] = Integer.parseInt(
                        JOptionPane.showInputDialog("digite numero da matriz A[" + i + "][" + j + "]: ")
                );
            }

        }

        JOptionPane.showMessageDialog(null, "Digite a segunda matriz(B): ");
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 2; j++){
                matrizB[i][j] = Integer.parseInt(
                        JOptionPane.showInputDialog("digite numero da matriz B[" + i + "][" + j + "]: ")
                );
            }

        }

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                resultado[i][j] = matrizA[i][j] + matrizB[i][j];
            }
        }

        String resultadoFinal = "Resultado da soma:\n";

        for (int i = 0; i < 2; i++) {
            resultadoFinal += "\n";
            for (int j = 0; j < 2; j++) {
                resultadoFinal += resultado[i][j] + " ";
            }
        }

        JOptionPane.showMessageDialog(null, resultadoFinal);
    }
}