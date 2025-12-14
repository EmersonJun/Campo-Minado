package br.com.cod3r.cm.modelo;

import java.util.ArrayList;
import java.util.List;
import br.com.cod3r.cm.excecao.ExplosaoException;

public class Campo {
    private final int coluna;
    private final int linha;

    private boolean aberto;
    private boolean marcado;
    private boolean minado;

    private List<Campo> vizinhos = new ArrayList<Campo>();
    public Campo(int coluna, int linha) {
        this.coluna = coluna;
        this.linha = linha;
    }

    public boolean adicionarVizinho(Campo vizinho){
        boolean linhaDiferente = linha != vizinho.linha;
        boolean colunaDiferente = coluna != vizinho.coluna;
        boolean diagonal = colunaDiferente && linhaDiferente;

        int deltaLinha = Math.abs(linha - vizinho.linha);
        int deltaColuna = Math.abs(coluna - vizinho.coluna);
        int deltaGeral = deltaLinha + deltaColuna;

        if (deltaGeral == 1 && !diagonal) {
            vizinhos.add(vizinho);
            return true;
        } else if (deltaGeral == 2 && diagonal){
            vizinhos.add(vizinho);
            return true;
        } else {
            return false;
        }
    }

    void alternarMarcacao(){
        if (!aberto) {
            marcado = !marcado;
        }
    }

    boolean abrir(){
        if (!aberto && !marcado) {
            aberto = true;
            if (minado) {
                throw new ExplosaoException();
            } 
            if (vizinhacaSegura()) {
                vizinhos.forEach(v -> v.abrir());
            }
            return true;
        } else {
            return false;
        }
    }

    boolean vizinhacaSegura(){
        return vizinhos.stream().noneMatch(v -> v.minado);
    }

    void minar(){
        minado = true;
    }

    boolean ObjetivoAlcancado(){
        boolean alcancado = !minado && aberto;
        boolean protegido = minado && marcado;
        return alcancado || protegido;
    }

    long minasNaVizinhanca(){
        return vizinhos.stream().filter(v -> v.minado).count();
    }

    void reinicar (){
        aberto = false;
        minado = false;
        marcado = false;
    }

    public boolean isMinado(){
        return minado;
    }
    public boolean isMarcado(){
        return marcado;
    }

    
    void setAberto(boolean aberto) {
        this.aberto = aberto;
    }

    public boolean isAberto(){
        return aberto;
    }
    public boolean isFechado(){
        return !aberto;
    }
    public int getColuna() {
        return coluna;
    }

    public int getLinha() {
        return linha;
    }
    
    public String toString(){
        if (marcado) {
            return "x";
        } else if(aberto && minado){
            return "*";
        } else if(aberto && minasNaVizinhanca() > 0){
            return Long.toString(minasNaVizinhanca());
        } else if(aberto){
            return " ";
        } else {
            return "?";
        }
    }

    public List<Campo> getVizinhos() {
        return vizinhos;
    }
}
