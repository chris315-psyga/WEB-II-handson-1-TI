package dengandi.calculator;

public class main {
    public static void main(String[] args){

        //tambah
        Calculator calc1 = new Calculator(new Addition());
        calc1.calculate(5, 3);

        //kali
        Calculator calc2 = new Calculator(new Multiplication());
        calc2.calculate(5, 3);

        //kurang
        Calculator calc3 = new Calculator(new Subtraction());
        calc3.calculate(5, 3);
    }
}
