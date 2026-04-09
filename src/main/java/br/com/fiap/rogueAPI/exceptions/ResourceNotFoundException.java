package br.com.fiap.rogueAPI.exceptions;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resource, String id) {
        super(resource + " com id " + id + " não encontrado(a)");
    }
}