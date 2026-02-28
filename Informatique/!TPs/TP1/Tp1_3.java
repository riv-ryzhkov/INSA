
public class Tp1_3 {
    public static void main(String[] args) {
		float op1, op2;
		char op;

        System.out.print("donnez une opérande1 : ");
        op1=Lire.f();
        
        System.out.print("donnez une opération(+-*/) : ");
        op=Lire.c();
        
        System.out.print("donnez une opérande2 : ");
        op2=Lire.f();
        
        System.out.print("Le resultat est ");
        
        switch(op){
            case '+': System.out.println(op1+op2); break;
            case '/': 
				if (op2==0){
					System.out.print("inconnue! C'est une erreur (division par 0)!"); break;
				}else{
					System.out.println(op1/op2); break;
				}
            case '*': System.out.println(op1*op2); break;
            case '-': System.out.println(op1-op2); break;
            default:  System.out.println("inconnue! Opérande inconnue"); break;
        }
    }
}
