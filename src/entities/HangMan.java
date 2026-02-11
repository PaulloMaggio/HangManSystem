package entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HangMan {

	public int LetterCount;
	public List<String> listWord = new ArrayList<>();
	public List<Character> listChar = new ArrayList();
	
	public HangMan() {};
	
	public HangMan(int letterCount) {
		super();
		LetterCount = letterCount;
	}

	public int getLetterCount() {
		return LetterCount;
	}

	public void setLetterCount(int letterCount) {
		LetterCount = letterCount;
	}
	
	public List createList() {
		String word = "Banana";
		listWord.add(word);
		return listWord;
	};
	
	public List creatWord() {
		Random random = new Random();
		int indiceSorteado = random.nextInt(listWord.size());
		String palavraSorteada = listWord.get(indiceSorteado);
		
		for (char c : palavraSorteada.toCharArray()) {
			listChar.add(c);
		}
		return listChar;
	}
	
	public List showAWord() {
		String palavraPontilhada = null;
		for (char c : listChar) {
			System.out.println("-");
		}
		return listChar;
			
		
	}
	
	public void checkLetter(String letter) { 
	
}
	
}
