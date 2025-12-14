package br.com.cod3r.cm.visao;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;

import br.com.cod3r.cm.excecao.ExplosaoException;
import br.com.cod3r.cm.excecao.SairException;
import br.com.cod3r.cm.modelo.Tabuleiro;

public class TabuleiroConsole {
        private Tabuleiro tabuleiro;
        Scanner scanner = new Scanner(System.in);

        public TabuleiroConsole(Tabuleiro tabuleiro){
            this.tabuleiro = tabuleiro;    

            executarJogo();
        }

        private void executarJogo() {
            try {
                boolean continuar = true;
                
                while (continuar) {
                    cicloDoJogo();
                    System.out.println("outra partida? (S/N)");
                    String resposta = scanner.nextLine();
                    if ("n".equalsIgnoreCase(resposta)) {
                        continuar = false;
                    } else {
                        tabuleiro.reinicar();
                    }
                }
            } catch (SairException e) {
                System.out.println("tchau");
            } finally {
                scanner.close();
            }
        }

        private void cicloDoJogo() {
            try {
                while (!tabuleiro.ObjetivoAlcancado()) {
                    System.out.println(tabuleiro);

                    String digitado = capturarValorDigitado("digite (x, y): ");

                    Iterator<Integer> xy = Arrays.stream(digitado.split(","))
                        .map(e -> Integer.parseInt(e.trim())).iterator();
                    
                    digitado = capturarValorDigitado("1 - Abrir\n2 - (Des)Marcar");

                    if ("1".equals(digitado)) {
                        tabuleiro.abrir(xy.next(), xy.next());
                    } else if ("2".equals(digitado)) {
                        tabuleiro.alternarMarcacao(xy.next(), xy.next());
                    }
                }
                System.out.println(tabuleiro);
                System.out.println("voce ganhou");
            } catch (ExplosaoException e) {
                System.out.println(tabuleiro);
                System.out.println("voce perdeu");
            }
        }
        private String capturarValorDigitado(String texto){
            System.out.println(texto);
            String digitado = scanner.nextLine();

            if ("sair".equalsIgnoreCase(digitado)) {
                throw new SairException();
            }
            return digitado;
        }

        
}
