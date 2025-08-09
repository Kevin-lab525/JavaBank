import contas.Conta;
import contas.Debito;
import contas.Prazo;
import gestaobancaria.Cliente;
import transaccoes.*;

import java.util.ArrayList;
import java.util.Date;

public class TesteSimples {
    public static void main(String[] args) {
        System.out.println("=== Teste das Classes Implementadas ===");
        
        // Teste Cliente
        System.out.println("\n1. Testando Cliente:");
        Cliente joao = new Cliente("joao", 111, 222);
        joao.obterInformacoes();
        
        // Teste Contas
        System.out.println("\n2. Testando Contas:");
        Conta debito = new Debito(100);
        Conta prazo = new Prazo(200, 0.05);
        
        System.out.println("Saldo inicial débito: " + debito.obterSaldo());
        System.out.println("Saldo inicial prazo: " + prazo.obterSaldo());
        
        // Teste operações
        debito.depositar(50);
        System.out.println("Após depósito de 50: " + debito.obterSaldo());
        
        debito.levantar(30);
        System.out.println("Após levantamento de 30: " + debito.obterSaldo());
        
        // Teste transferência
        debito.transferir(20, prazo);
        System.out.println("Débito após transferir 20: " + debito.obterSaldo());
        System.out.println("Prazo após receber 20: " + prazo.obterSaldo());
        
        // Teste Cliente com Contas
        System.out.println("\n3. Testando Cliente com Contas:");
        joao.adicionarConta(debito);
        joao.adicionarConta(prazo);
        
        ArrayList<Conta> contas = joao.obterContas();
        System.out.println("João tem " + contas.size() + " contas");
        
        // Teste Transações
        System.out.println("\n4. Testando Transações:");
        Transaccao dep = new Deposito(new Date(), debito, 100);
        Transaccao lev = new Levantamento(new Date(), debito, 50);
        
        debito.adicionarTransaccao(dep);
        debito.adicionarTransaccao(lev);
        
        System.out.println("Extrato da conta:");
        debito.mostrarExtracto();
        
        System.out.println("\n=== Teste Concluído com Sucesso! ===");
    }
}

