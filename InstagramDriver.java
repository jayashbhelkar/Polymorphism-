package interfaces;

public class InstagramDriver {

	public static void main(String[] args) {
		
		Instagram i1 = new InstaImp2("Jayash","Jayash424");
		
		Instagram.message("Jayash");
		
		i1.post("I Am Happy");
		i1.like("Pachi");
		i1.comment("Pachi","❤️❤️❤️❤️");
		i1.message("Pachi","Hey Pachi!");
		i1.story("I am In love❤️❤️");
	}
}

