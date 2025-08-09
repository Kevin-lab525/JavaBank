package gestaobancaria;
import java.util.Calendar;
import java.util.Date;

import contas.Conta;

public class Prazo extends Conta {
	
	 private double taxaJuro;       // Taxa de juro (ex: 5% = 0.05)
	    private Date validade;         // Data de validade da conta (1 ano após a criação)
	    private double jurosAcumulados; // Valor de juros acumulados
	    private String prazo;

	    // Construtor que define a validade da conta (1 ano após a data de criação)
	    public Prazo() {
	        super();
	        this.taxaJuro = taxaJuro;
	        this.jurosAcumulados = 0;

	        // Definir a validade como 1 ano após a data de criação
	        Calendar calendar = Calendar.getInstance();
	        calendar.setTime(datacriacao);
	        calendar.add(Calendar.YEAR, 1);
	        this.validade = calendar.getTime();
	    }
	    
	    // Método para aplicar a taxa de juro sobre o valor movimentado
	    
	    private double calcularJuros(double valor) {
	        // Calcular o tempo decorrido (em fração de ano)
	        Date dataAtual = new Date();
	        long tempoDecorridoMs = dataAtual.getTime() - datacriacao.getTime();
	        long tempoTotalMs = validade.getTime() - datacriacao.getTime();
	        double tempoDecorrido = (double) tempoDecorridoMs / tempoTotalMs;

	        // Calcular os juros acumulados sobre o valor movimentado
	        return valor * taxaJuro * tempoDecorrido;
	    }
	    
	    // Levantamento de dinheiro com cálculo de juros
	    @Override
	    public boolean levantar(double valor) {
	        double juros = calcularJuros(valor);

	        if (saldo >= valor) {
	            saldo -= valor;
	            jurosAcumulados += juros; // Acumular os juros gerados
	            return true;
	        }
	        return false;
	    }
	
	    // Transferência de dinheiro com cálculo de juros
	    @Override
	    public boolean transferir(double valor, Conta contaDestino) {
	        double juros = calcularJuros(valor);

	        if (saldo >= valor) {
	            saldo -= valor;
	            contaDestino.depositar(valor); // Transferir o valor para a conta de destino
	            jurosAcumulados += juros;      // Acumular os juros gerados
	            return true;
	        }
	        return false;
	    }

	    public String mostrar() {
	        return "Conta a Prazo, NIB: " + nib;
	    }

	
	  // Retorna todas as informações detalhadas da conta
    
    public String mostrarInformacoes() {
        return "Conta a Prazo, Saldo: " + saldo + ", NIB: " + nib + ", Taxa de juro: " + (taxaJuro * 100) + "%" +
               ", Data de criação: " + datacriacao + ", Validade: " + validade +
               ", Juros acumulados: " + jurosAcumulados;
    }
    
	public void mostrarSaldo() {
		
		System.out.println("Saldo da conta prazo: " + saldo);
	}
	
	public String obterTipo() {
		
		String pr = prazo;
		return pr;
		
	}
	

}
