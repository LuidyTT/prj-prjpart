/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;
import classededados.Aluno;
/**
 *
 * @author ejmcc
 */
public class OrdenadoPorMatricula extends AlunoPersistenciaTemplateMethod{
    public OrdenadoPorMatricula(String nome) {
        super(nome);
    }
    @Override
    public  boolean ePrimeiro(Aluno aluno1, Aluno aluno2){
        if(aluno1.getMatricula().compareToIgnoreCase(aluno2.getMatricula()) <= 0) return true;
        else return false;
    }  
}
