package cinema.Dados;

import java.util.Optional;


public interface Dado<T> {
    Optional<T> buscar(String id);
    void salvar(T t);
}