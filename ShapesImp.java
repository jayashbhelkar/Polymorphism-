package interfaces;

public class ShapesImp implements Shapes {
	
	public void areaOfSquare(int sides) {
		
		double area = sides*sides;
		
		System.out.println("Area Of Square : "+area);
	}
	
	@Override
	public void perimeterOfSquare(int sides) {
		
		double perimeter = 4*sides;
		
		System.out.println("Perimeter Of Square : "+perimeter);
	}
	
	@Override
	public void areaOfCircle(int radius) {

		double area = pi*(radius*radius);
		
		System.out.println("Area OF Circle : "+area);
	}
	
	@Override
	public void perimeterOfCircle(int radius) {
		
		double perimeter = 2*pi*radius;
		
		System.out.println("Perimeter Of Circle : "+perimeter);
	}
	

}
