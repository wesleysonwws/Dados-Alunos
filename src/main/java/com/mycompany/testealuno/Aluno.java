
package com.mycompany.testealuno;

public class Aluno {
    private String nome;
    private int codmat;
    private char sexo;
    private String cpf;
    private double nota_P1;
    private double nota_P2;
    private double nota_P3;
    
public Aluno(String nome, int codmat, char sexo, String cpf,double nota_P1,double nota_P2,double nota_P3){
    this.nome = nome;
    this.codmat = codmat;
    this.sexo = sexo;
    this.cpf = cpf;
    this.nota_P1 = nota_P1;
    this.nota_P2 = nota_P2;
    this.nota_P3 = nota_P3;
}
public void ImprimeAluno(){
    System.out.println("Nome: "+nome);
    System.out.println("Codigo: "+codmat);
    System.out.println("Sexo: "+sexo);
    System.out.println("CPF: "+cpf);
    System.out.println("Nota_P1: "+nota_P1);
    System.out.println("Nota_P2: "+nota_P2);
    System.out.println("Nota_P3: "+nota_P3);
}
public void ImprimeSexo(){
    System.out.println("Nome: "+nome + "Sexo: ");
    if (sexo == 'M' || sexo == 'm'){
        System.out.println("Masculino");
    }
    else if(sexo == 'F' || sexo == 'f'){
        System.out.println("Feminino");
    }
    else{
     System.out.println("Não identificado");
    }
}
public double MediaAluno(){
    double notas = (nota_P1+nota_P2+nota_P3) /3;
    return notas;
}
public String Resultado(){
   double media = MediaAluno();
   if (media >=6){
       return "Aprovado! ";
   }
   else {
       return"Reprovado! ";
   }
}
public String getNome(){
    return nome;
}
public int getCodmat(){
    return codmat;
}
public char getSexo(){
    return sexo;
}
public String getCpf(){
    return cpf;
}
public double getNota_P1(){
    return nota_P1;
}
public double getNota_P2(){
    return nota_P2;
}
public double getNota_P3(){
    return nota_P3;
}
}
