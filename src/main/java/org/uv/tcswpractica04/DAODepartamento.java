/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica04;

import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author josealanth
 */
public class DAODepartamento implements IDAOGeneral<Departamento, Long>{

    @Override
    public boolean guardar(Departamento pojo) {
        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();
        
        try {
            session.save(pojo);
            t.commit();
            return true;

        } catch (Exception e) {
            return false;

        } finally {
            session.close();

        }    }

    @Override
    public Departamento eliminar(Long id) {
        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();
        
        try {
            Departamento departamento = findByID(id);
            if (departamento != null) {
                session.delete(departamento);
                Departamento dep = new Departamento();
                dep.setClave(id);
                t.commit();
                return dep;
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;

        } finally {
            session.close();
        }
    }

    @Override
    public Departamento modificar(Departamento pojo, Long id) {
        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();
        
        try {
            Departamento departamentoExistente = findByID(id);
            if (departamentoExistente != null) {
                departamentoExistente.setNombre(pojo.getNombre());
                session.update(departamentoExistente);
                t.commit();
                return departamentoExistente;
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;

        } finally {
            session.close();
        }    }

    @Override
    public Departamento findByID(Long id) {
        Session session = HibernateUtil.getSession();
        Departamento departamento = null;
        try {
            departamento = session.get(Departamento.class, id);
        } catch (Exception e) {
            return null;
        } finally {
            session.close();
        }
        return departamento;
    }

    @Override
    public List<Departamento> findAll() {
        Session session = HibernateUtil.getSession();
        try {
            List<Departamento> departamentos = new ArrayList<>();
            departamentos = session.createQuery("FROM Departamento", Departamento.class).list();
            return departamentos;
        } catch (Exception e) {
            return null;
        } finally {
            session.close();
        }    
    }    
    
    public Departamento findByName(String name){
        Session session = HibernateUtil.getSession();
        try {
            Departamento departamento = session.createQuery(
                    "FROM Departamento d WHERE d.nombre = :name", Departamento.class) 
                    .setParameter("name", name).uniqueResult();
            return departamento;
        } catch (Exception e) {
            return null;
        } finally {
            session.close();
        } 
    }
}
