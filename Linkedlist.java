package Project1;
import java.util.*;
public class Linkedlist {
	public static void main(String[] args) {
		LinkedList<String> play=new LinkedList<>();
		play.add("song1");
		play.add("song2");
		play.add("song3");
		play.addFirst("ADD");
		play.addLast("LAST");
		System.out.println(play);
		play.removeFirst();
		play.removeLast();
		System.out.println(play);
	}

}
