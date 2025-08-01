package interfaces;

public abstract class InstaImp1 implements Instagram {

	String userName;
	String pass;
	
	public InstaImp1() {
		// TODO Auto-generated constructor stub
	}

	public InstaImp1(String userName, String pass) {
		super();
		this.userName = userName;
		this.pass = pass;
		
		System.out.println("Account Created!");
	}
	
	@Override
	public void post(String ip) {
		System.out.println(ip);
		System.out.println(userName+" Posted!");
	}
	@Override
	public void like(String name) {
		System.out.println(name+" liked!");
	}
	@Override
	public void comment(String name, String ip) {
		System.out.println(ip);
		System.out.println(name+" Commented!");
	}
	@Override
	public void message(String name, String msg) {
		System.out.println(msg);
		System.out.println("Message Sent to "+name);
	}
	@Override
	public abstract void story(String msg);
	
	
}
