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
public class DAOEmpleado implements IDAOGeneral<Empleado, Long>{

    @Override
    public boolean guardar(Empleado pojo) {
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

        }
    }

    @Override
    public Empleado eliminar(Long id) {
        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();
        
        try {
            Empleado empleado = findByID(id);
            if (empleado != null) {
                session.delete(empleado);
                Empleado emp = new Empleado();
                emp.setClave(id);
                t.commit();
                return emp;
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
    public Empleado modificar(Empleado pojo, Long id) {
        Session session = HibernateUtil.getSession();
        Transaction t = session.beginTransaction();
        
        try {
            Empleado empleadoExistente = findByID(id);
            if (empleadoExistente != null) {
                empleadoExistente.setNombre(pojo.getNombre());
                empleadoExistente.setDireccion(pojo.getDireccion());
                empleadoExistente.setTelefono(pojo.getTelefono());
                empleadoExistente.setDepartamento(pojo.getDepartamento());
                session.update(empleadoExistente);
                t.commit();
                return empleadoExistente;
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
    public Empleado findByID(Long id) {
        Session session = HibernateUtil.getSession();
        Empleado empleado = null;
        try {
            empleado = session.get(Empleado.class, id);
        } catch (Exception e) {
            return null;
        } finally {
            session.close();
        }
        return empleado;
    }

    @Override
    public List<Empleado> findAll() {
        Session session = HibernateUtil.getSession();
        try {
            List<Empleado> empleados = new ArrayList<>();
            empleados = session.createQuery("FROM Empleado", Empleado.class).list();
            return empleados;
        } catch (Exception e) {
            return null;
        } finally {
            session.close();
        }    
    }

}
