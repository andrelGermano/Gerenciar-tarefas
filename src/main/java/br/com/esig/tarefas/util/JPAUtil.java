package br.com.esig.tarefas.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAUtil {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("tarefas_pu");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
