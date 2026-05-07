import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;

public class ReversiveRecursive {
	
	public static String reverse(String s) {
		if (s.length() == 1) return s;
		return reverse(s.substring(1)) + s.charAt(0); // tack on first char
	}
	
	public static void wordCount(RandomAccessFile reader, ArrayList<Word> words) throws IOException {
		String w;
		try {w = reader.readUTF();}
		catch(EOFException e) {return;}

		Word newWord = new Word(w);
		int idx = words.indexOf(newWord);
		if (idx >= 0) words.get(idx).count();
		else words.add(newWord);
		wordCount(reader, words);
	}
	
	
}
