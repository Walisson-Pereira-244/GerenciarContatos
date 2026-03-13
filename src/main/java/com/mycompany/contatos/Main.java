/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.contatos;

/**
 *
 * @author Walis
 */
public class Main {
    
    public static void main(String[]args){
    GerenciarContatos  g = new GerenciarContatos();
    Contato c = new Contato("Walisson Pereira Santos","423545564","89134340");
    Contato z = new Contato("Ricardo Borges","422343545564","8934134340");
    g.adicionarContato(c);
    g.adicionarContato(z);
    g.listarContatos();
    g.buscarPorNome("Ricardo Borges");
    }
}
