package ForumHUB.ApiREST.projetoModeloChat.model;

public enum Perfil {
    ALUNO,
    MODERADOR,
    ADMINISTRADOR;

    public String toAuthority() {
        return "ROLE_" + name();
    }
}

