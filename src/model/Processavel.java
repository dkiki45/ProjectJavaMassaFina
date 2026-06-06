package model;
/*
    Garante que qualquer objeto que precise gerar um log 
    durante a simulação seja obrigado a ter um método para isso
    padronizando o codigo e evitando chamadas incorretas.
*/
public interface Processavel {
    String gerarLog();
}