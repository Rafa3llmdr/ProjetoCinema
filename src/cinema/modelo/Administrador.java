package cinema.modelo;

import java.io.Serializable;

public class Administrador extends Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    public Administrador(String login, String senha) {
        super(login, senha);
    }

    @Override
    public String getTipo() {
        return "ADMIN";
    }
}
