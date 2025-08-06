package br.com.cod3r.cm.visao;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;

import br.com.cod3r.cm.excecao.ExplosaoException;
import br.com.cod3r.cm.excecao.SairException;
import br.com.cod3r.cm.modelo.Tabuleiro;

public class ConsoleTerminal {
	
	private Tabuleiro tabuleiro;

	private Scanner entrada = new Scanner(System.in);
	
	public ConsoleTerminal(Tabuleiro tabuleiro) {
		this.tabuleiro = tabuleiro;
		
		executarJogo();
	}

	private void executarJogo() {
		try {
			boolean continuar = true;
			
			while(continuar) {
				loopDoJogo();
				
				
				System.out.println("Deseja jogar novamente? (S/n)");
				String resposta  = entrada.nextLine();
				
				if("n".equalsIgnoreCase(resposta)) {
					continuar = false;
				}else {
					tabuleiro.reiniciar();
				}
			}
		}catch(SairException e) {
		System.out.println("Saindo do Jogo!");
		}finally {
			entrada.close();
		}
	}

	private void loopDoJogo() {
		try {
			while(!tabuleiro.objetivoAlcancado()) {
				System.out.println(tabuleiro);
				
				String digitado = capturaDoValor("Digite (X, Y): ");
				Iterator<Integer> xy = Arrays.stream(digitado.split(","))
						.map(e -> Integer.parseInt(e.trim())).iterator();
				
				digitado = capturaDoValor("1- Para abrir campo ou 2- (Des)marcar.");
				
				if("1".equals(digitado)) {
					tabuleiro.abrirCampo(xy.next(), xy.next());
				} else if ("2".equals(digitado)) {
					tabuleiro.alterarMarcacaoDeCampo(xy.next(), xy.next());
				}
				
			}
			
			System.out.println(tabuleiro);
			System.out.println("Você GANHOU!!");
		} catch (ExplosaoException e) {
			System.out.println(tabuleiro);
			System.out.println("Você PERDEU!!");
		}
			
	}
	
	private String capturaDoValor(String texto) {
		System.out.print(texto);
		
		String digitado = entrada.nextLine();
		
		if("Sair".equalsIgnoreCase(digitado)) {
			throw new SairException();
		}
		return digitado;
	}

}
