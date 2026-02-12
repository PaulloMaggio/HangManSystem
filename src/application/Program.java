package application; 

import java.util.Scanner;
import entities.GameList;
import entities.HangMan;

public class Program { 
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        GameList gameList = new GameList();
        gameList.createList(); 
        
        HangMan hang = new HangMan();
        hang.creatWord(gameList.listWord); 
        hang.createMask();

        System.out.println("=============");
        System.out.println("JOGO DA FORCA");
        System.out.println("=============");

        boolean game = true;
        int erros = 0;
        int limiteErros = 6; 

        while (game) {
            System.out.println("\nPalavra atual: ");
            hang.showAWord();
            
            System.out.print("\nDigite uma Letra: ");
            char letter = scan.next().toUpperCase().charAt(0);

            boolean acertou = hang.checkLetter(letter);

            if (!acertou) {
                erros++;
                System.out.println("Erros: " + erros + "/" + limiteErros);
            }

            if (hang.isWinner()) { 
                System.out.println("\nVOCÊ VENCEU!");
                hang.showAWord();
                game = false;
            } 
            else if (erros >= limiteErros) {
                System.out.println("\nPerdeu...");
                System.out.print("A palavra era: ");
                for(char c : hang.listChar) System.out.print(c);
                System.out.println();
                game = false;
            }
        }
        scan.close();
    }
}