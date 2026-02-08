 class Calculator {

    public int add(int a, int b){
        return a + b;
    }

    public int multiply(int a, int b){
        return a * b;
    }

    public int square(int a){
        return a * a;
    }
}
public class Question5{

    public static void main(string[] args){

        calculator calc = new Calculator();
		
          int part1 = calc.multiply(a:3,b:4); 
          int part2 = calc.multiply(a:5,b:7); 
          int sum1 = calc.add(part1, part2); 
          int result1 = calc.square(sum1);
		  
          int sum2 = calc.add(a:4,b:7);
          int square1 = calc.square(sum2);
		  
          int sum3 = calc.add(a:8,b:3);
          int square2 = calc.square(sum3);
		  
          int result2 = calc.add(square1, square2);
    System.out.println("Result of (3* 4+5 * 7)^2="+result1);
    System.out.println("Result of (4+ 7)^2 + (8 + 3)^2= " +result2);
	}
	}