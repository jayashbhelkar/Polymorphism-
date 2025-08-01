package interfaces;

public class InstaImp2 extends InstaImp1{

	public InstaImp2() {
		// TODO Auto-generated constructor stub
	}
	public InstaImp2(String userName , String pass) {
		super(userName, pass);
	}
	
	@Override
	public void story(String msg) {
		System.out.println(msg);
		System.out.println("Story Updated!");
	}
}
