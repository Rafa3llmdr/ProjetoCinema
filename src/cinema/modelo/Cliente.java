package cinema.modelo;

import java.io.Serializable;

public class Cliente extends Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    public Cliente(String login, String senha) {
        super(login, senha);
    }

    @Override
    public String getTipo() {
        return "CLIENTE";
    }
}
