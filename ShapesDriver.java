package interfaces;

public class ShapesDriver {

	public static void main(String[] args) {
		
		Shapes s1 = new ShapesImp();
		
		s1.areaOfCircle(4);
		s1.areaOfSquare(6);
		s1.perimeterOfCircle(22);
		s1.perimeterOfSquare(14);
	}
}
