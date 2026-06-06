package model;

public class CapacidadeExcedidaException extends Exception {
    public CapacidadeExcedidaException(String mensagem) {
        super(mensagem); // Repassa a mensagem de erro para a superclasse do Java
    }
}