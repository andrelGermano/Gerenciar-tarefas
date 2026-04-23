package br.com.esig.tarefas.repository;

import br.com.esig.tarefas.model.Prioridade;
import br.com.esig.tarefas.model.Situacao;
import br.com.esig.tarefas.model.Tarefa;
import br.com.esig.tarefas.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class TarefaRepository {

    public void salvar(Tarefa tarefa) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            if (tarefa.getId() == null) {
                em.persist(tarefa);
            } else {
                em.merge(tarefa);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void remover(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Tarefa tarefa = em.find(Tarefa.class, id);
            if (tarefa != null) {
                tarefa.setDeletado(true);
                em.merge(tarefa);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public Tarefa buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Tarefa.class, id);
        } finally {
            em.close();
        }
    }

    public List<Tarefa> listar(Long numero, String tituloDescricao, String responsavel, Situacao situacao, Prioridade prioridade) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            StringBuilder jpql = new StringBuilder("SELECT t FROM Tarefa t WHERE t.deletado = false");

            if (numero != null) {
                jpql.append(" AND t.id = :numero");
            }
            if (tituloDescricao != null && !tituloDescricao.trim().isEmpty()) {
                jpql.append(" AND (LOWER(t.titulo) LIKE :busca OR LOWER(t.descricao) LIKE :busca)");
            }
            if (responsavel != null && !responsavel.trim().isEmpty()) {
                jpql.append(" AND LOWER(t.responsavel) LIKE :responsavel");
            }
            if (situacao != null) {
                jpql.append(" AND t.situacao = :situacao");
            }
            if (prioridade != null) {
                jpql.append(" AND t.prioridade = :prioridade");
            }

            jpql.append(" ORDER BY t.id");

            TypedQuery<Tarefa> query = em.createQuery(jpql.toString(), Tarefa.class);

            if (numero != null) {
                query.setParameter("numero", numero);
            }
            if (tituloDescricao != null && !tituloDescricao.trim().isEmpty()) {
                query.setParameter("busca", "%" + tituloDescricao.toLowerCase() + "%");
            }
            if (responsavel != null && !responsavel.trim().isEmpty()) {
                query.setParameter("responsavel", "%" + responsavel.toLowerCase() + "%");
            }
            if (situacao != null) {
                query.setParameter("situacao", situacao);
            }
            if (prioridade != null) {
                query.setParameter("prioridade", prioridade);
            }

            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public List<String> listarResponsaveis() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT DISTINCT t.responsavel FROM Tarefa t WHERE t.deletado = false ORDER BY t.responsavel", String.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Tarefa> listarExcluidos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                    "SELECT t FROM Tarefa t WHERE t.deletado = true ORDER BY t.id", Tarefa.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
