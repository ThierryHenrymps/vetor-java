package app;

import javax.swing.JOptionPane;

import service.MatrizService;

public class ProgramaMatriz {

    public static void main(String[] agrs){
        JOptionPane.showMessageDialog(null, "Bem vindo \nPara comerca a soma de metriz clique em ok.");
        MatrizService.matrizService();
    }

}

