package ForumHUB.ApiREST.projeto.model;

public enum Perfil {
    ALUNO,
    MODERADOR,
    ADMINISTRADOR;

    public String toAuthority() {
        return "ROLE_" + name();
    }
}

