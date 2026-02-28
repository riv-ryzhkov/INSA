/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
//package tp1;

/**
 *
 * @author asamet01
 */
public class Tp1_3 {

//    /**
//     * @param args the command line arguments
//     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("donner une opérande1");
        float op1=Lire.f();
        System.out.println("donner une opération");
        char op=Lire.c();
        System.out.println("donner une opérande2");
        float op2=Lire.f();  
        switch(op){
            case '+': System.out.println(op1+op2); break;
            case '/': System.out.println(op1/op2); break;
            case '*': System.out.println(op1*op2); break;
            case '-': System.out.println(op1-op2); break;
            default:  System.out.println("opérande inconnue"); break;
            
        }
        
    }
    
}
