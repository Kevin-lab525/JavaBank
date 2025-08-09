package gestaobancaria;

import java.util.ArrayList;
import java.util.Date;
/*
import transaccoes.Deposito;
import transaccoes.CapitalizacaoJuros;
import transaccoes.Levantamento;
import transaccoes.Transaccao;
import transaccoes.Transferencia;
*/
import contas.Prazo;
import contas.Conta;
import contas.Debito;

public class Banco {
	private static ArrayList<Cliente> clientes;
	private static int numerocliente; //utilizado para as numeracoes dos clientes
	private static int numeroconta;	//utilizado para as numeracoes das contas
	
	public static void iniciar(){
		clientes = new ArrayList<Cliente>();
		numeroconta = 2451;
		numerocliente = 1543;
	}

	public static int gerarNumConta() {
		return numeroconta++;
	}
	
	public static int gerarNumCliente() {
		return numerocliente++;
	}
	

	
	
	
	//METODOS CLIENTES
	
	/**
	 * Desactiva o cliente com o id passado como parametro. Para isto deve usar
	 * o metodo procurar cliente do banco para encontrar o cliente com esse id. Caso exista
	 * define o estado como inactivo atrav�s do metodo desactivar do cliente
	 * @param idcliente id do cliente a desactivar
	 * @return booleano a indicar se foi ou nao possivel de desactivar o cliente
	 */
	public static boolean desactivarCliente(int idcliente){
		
		 Cliente cliente = procurarCliente(idcliente);
	        if (cliente != null) {
	            cliente.desativacliente();
	            return true;
	        }
	        return false; // Cliente não encontrado
	    }

	
	
	/**
	 * Lista os clientes do banco que tem o nome igual ao recebido como parametro.
	 * Caso seja passada uma string vazia entao sao listados todos os clientes
	 * @param criterionome nome do cliente a listar
	 */
	public static void listarClientes(String criterionome){
		
		 if (criterionome.isEmpty()) {
	            // Listar todos os clientes
	            for (Cliente cliente : clientes) {
	                System.out.println(cliente.obternome());
	            }
	        } else {
	            // Listar clientes cujo nome coincide com o critério
	            for (Cliente cliente : clientes) {
	                if (cliente.obternome().equalsIgnoreCase(criterionome)) {
	                    System.out.println(cliente.obternome());
	                }
	            }
	        }
	    }

	
	
	/**
	 * Procura o cliente com o id recebido como parametro e devolve-o caso exista.
	 * Caso n�o exista devolve null. Este metodo e utilizado noutros metodos do banco.
	 * @param userid id do cliente a procurar
	 * @return devolve o cliente com o id procurado ou null
	 */
	public static Cliente procurarCliente(int userid){
		
		 for (Cliente cliente : clientes) {
	            if (cliente.obteruserid() == userid) {
	                return cliente;
	            }
	        }
	        return null; //
	}
	
	/**
	 * Utiliza o userid para encontrar o respectivo cliente e se existir confirma
	 * que a password e a correcta para esse utilizador. Caso isso se verifique 
	 * devolve o cliente que fez login
	 * @param userid id do utilizador que esta a fazer login
	 * @param password passwor dod utilizador que esta a fazer login
	 * @return Cliente que acabou de fazer login ou null caso n�o coincidam as cred�nciais
	 */
	public static Cliente validarLogin(int userid, int password) {
		
		 Cliente cliente = procurarCliente(userid);
	        if (cliente != null && cliente.obterpassword() == password) {
	            return cliente; // Login bem-sucedido
	        }
	        return null; // Credenciais inválidas
	    }
	
	
	/**
	 * Cria um cliente com os dados recebidos e adiciona-o � lista de 
	 * clientes do banco
	 * @param nome nome do cliente a adicionar
	 * @param userid userid do cliente a adicionar
	 * @param password password do cliente a adicionar
	 */
	public static void criarCliente(String nome, int userid, int password){
		 Cliente novoCliente = new Cliente(nome, userid, password);
	        clientes.add(novoCliente);
	    }
	}

