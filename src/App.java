import java.time.LocalDate;

import entidades.Projeto;
import entidades.Tarefa;
import entidades.Usuario;
import enums.Prioridade;
import enums.StatusProjeto;
import enums.StatusUsuario;

public class App {
    public static void main(String[] args) {
        Usuario usuario = new Usuario();

        usuario.setId(1l);
        usuario.setNome("Ana Carolina de Souza");
        usuario.setCpf("123.456.789-00");
        usuario.setEmail("anacarolina@gmail.com");
        usuario.setSenha("ana@123");
        usuario.setDataNascimento(LocalDate.of(1995, 4, 12));
        usuario.setStatus(StatusUsuario.ATIVO);

        Projeto projeto = new Projeto();

        projeto.setId(1l);
        projeto.setNome("Sistema de Gestão de projetos");
        projeto.setDataInicio(LocalDate.of(2026, 5, 9));
        projeto.setStatus(StatusProjeto.ATIVO);
        projeto.setResponsavel(usuario);

        Tarefa tarefa = new Tarefa();

        tarefa.setId(1l);
        tarefa.setTitulo("Criação das entidades do Sistema");
        tarefa.setDataCriacao(LocalDate.now());
        tarefa.setPrioridade(Prioridade.ALTA);
        tarefa.setProjeto(projeto);
        tarefa.setUsuario(usuario);
    }
}
