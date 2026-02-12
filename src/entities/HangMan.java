package entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HangMan {
    public List<Character> listChar = new ArrayList<>();
    public List<Character> listMask = new ArrayList<>();

    public HangMan() {}

    public void creatWord(List<String> palavras) {
        listChar.clear(); 
        Random random = new Random();
        String palavraSorteada = palavras.get(random.nextInt(palavras.size()));

        for (char c : palavraSorteada.toCharArray()) {
            listChar.add(c);
        }
    }
    
    public void createMask() {
        listMask.clear(); 
        for (int i = 0; i < listChar.size(); i++) {
            listMask.add('-'); 
        }
    }

    public void showAWord() {
        for (char c : listMask) {
            System.out.print(c + " ");
        }
        System.out.println(); 
    }

    public boolean checkLetter(char letter) {
        boolean encontrou = false;
        for (int i = 0; i < listChar.size(); i++) {
            if (listChar.get(i) == letter) {
                listMask.set(i, letter);
                encontrou = true;
            }
        }
        return encontrou;
    }

    public boolean isWinner() {
        return !listMask.contains('-'); 
    }
}