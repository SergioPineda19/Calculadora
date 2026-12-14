
package gui4;

public class calculadora {
    double num1;
    double num2;
    String operador;
    
    public calculadora(){
        num1=0;
        num2=0;
        operador="";
    }
    public double calcular(){
        switch(operador){
            case "+":
                return num1+num2;
            case "-":
                return num1-num2;
            case "*":
                return num1*num2;
            case "÷":
                if (num2==0) {
                    throw new ArithmeticException("No se puede dividir entre cero");
                }
                return num1/num2;
            default:
                return 0;
        }            
    } 
}
