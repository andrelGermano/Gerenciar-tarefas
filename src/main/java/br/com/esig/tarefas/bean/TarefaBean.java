package br.com.esig.tarefas.bean;

import br.com.esig.tarefas.model.Prioridade;
import br.com.esig.tarefas.model.Situacao;
import br.com.esig.tarefas.model.Tarefa;
import br.com.esig.tarefas.repository.TarefaRepository;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import java.io.Serializable;
import java.util.List;

@ManagedBean
@SessionScoped
public class TarefaBean implements Serializable {

    private Tarefa tarefa = new Tarefa();
    private List<Tarefa> tarefas;
    private List<Tarefa> historico;
    private boolean mostrarHistorico = false;

    private Long filtroNumero;
    private String filtroTitulo;
    private String filtroResponsavel;
    private Situacao filtroSituacao = Situacao.EM_ANDAMENTO;
    private Prioridade filtroPrioridade;

    private final TarefaRepository repository = new TarefaRepository();

    public String novoTarefa() {
        tarefa = new Tarefa();
        return "cadastrar?faces-redirect=true";
    }

    public String salvar() {
        try {
            repository.salvar(tarefa);
            tarefa = new Tarefa();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Tarefa salva com sucesso!", null));
            return "listar?faces-redirect=true";
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao salvar tarefa: " + e.getMessage(), null));
            return null;
        }
    }

    public String editar(Long id) {
        tarefa = repository.buscarPorId(id);
        return "cadastrar?faces-redirect=true";
    }

    public void remover(Long id) {
        try {
            repository.remover(id);
            buscar();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Tarefa removida.", null));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao remover tarefa.", null));
        }
    }

    public void concluir(Long id) {
        try {
            Tarefa t = repository.buscarPorId(id);
            t.setSituacao(Situacao.CONCLUIDA);
            repository.salvar(t);
            buscar();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Tarefa concluída.", null));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erro ao concluir tarefa.", null));
        }
    }

    public void buscar() {
        tarefas = repository.listar(filtroNumero, filtroTitulo, filtroResponsavel, filtroSituacao, filtroPrioridade);
    }

    public void toggleHistorico() {
        mostrarHistorico = !mostrarHistorico;
        if (mostrarHistorico) {
            historico = repository.listarExcluidos();
        }
    }

    public List<Tarefa> getTarefas() {
        if (tarefas == null) {
            buscar();
        }
        return tarefas;
    }

    public List<String> getResponsaveis() {
        return repository.listarResponsaveis();
    }

    public Prioridade[] getPrioridades() {
        return Prioridade.values();
    }

    public Situacao[] getSituacoes() {
        return Situacao.values();
    }

    public Tarefa getTarefa() { return tarefa; }
    public void setTarefa(Tarefa tarefa) { this.tarefa = tarefa; }

    public Long getFiltroNumero() { return filtroNumero; }
    public void setFiltroNumero(Long filtroNumero) { this.filtroNumero = filtroNumero; }

    public String getFiltroTitulo() { return filtroTitulo; }
    public void setFiltroTitulo(String filtroTitulo) { this.filtroTitulo = filtroTitulo; }

    public String getFiltroResponsavel() { return filtroResponsavel; }
    public void setFiltroResponsavel(String filtroResponsavel) { this.filtroResponsavel = filtroResponsavel; }

    public Situacao getFiltroSituacao() { return filtroSituacao; }
    public void setFiltroSituacao(Situacao filtroSituacao) { this.filtroSituacao = filtroSituacao; }

    public Prioridade getFiltroPrioridade() { return filtroPrioridade; }
    public void setFiltroPrioridade(Prioridade filtroPrioridade) { this.filtroPrioridade = filtroPrioridade; }

    public List<Tarefa> getHistorico() { return historico; }
    public boolean isMostrarHistorico() { return mostrarHistorico; }
}
