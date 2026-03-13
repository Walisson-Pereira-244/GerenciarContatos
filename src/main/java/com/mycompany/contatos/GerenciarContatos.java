/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.contatos;

import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author Walis
 */
public class GerenciarContatos {
    
    private List<Contato> contatos = new ArrayList<>();
    
    public void adicionarContato(Contato contato){
        contatos.add(contato);
    }
    
    public void listarContatos(){
        for(int i =0; i<contatos.size();i++){
             Contato c = contatos.get(i);
             System.out.println("nome: "+ c.getNome()+ " telefone: "+c.getTelefone()+" Endereço: " + c.getEndereco());
             
        }
    }
    
    public void buscarPorNome(String nome){
        for(int i =0; i<contatos.size(); i++){
            if(nome.equals(contatos.get(i).getNome())){
                System.out.println("nome: "+ contatos.get(i).getNome()+ " telefone: "+contatos.get(i).getTelefone()+" Endereço: " + contatos.get(i).getEndereco());
            }
        }
        
        
    }
    
    public void removerContato(int index){
        if(index>=0 && index<contatos.size()){
            contatos.remove(index);
        }
    }
}
