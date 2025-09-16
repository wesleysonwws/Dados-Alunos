
package com.mycompany.testealuno;

public class TesteAluno {

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Paulo",55123,'M',"800912345-12",7.0,6.0,8.0);
        
        Aluno aluno2 = new Aluno("Ana",991239,'F',"500876123-15",2.0,6.0,9.0);
               
        aluno1.ImprimeAluno();
        aluno2.ImprimeAluno();
        
        aluno1.ImprimeSexo();
        aluno2.ImprimeSexo();
        
        System.out.println("A media do aluno " + aluno1.getNome()+ ":" +aluno1.MediaAluno());
        System.out.println("O Resultado: "+aluno1.Resultado());
        
        System.out.println("A media do aluno " + aluno2.getNome() + ": "+aluno2.MediaAluno());
        System.out.println("O Resultado: "+aluno2.Resultado());
        
       
      
        
         
}
}