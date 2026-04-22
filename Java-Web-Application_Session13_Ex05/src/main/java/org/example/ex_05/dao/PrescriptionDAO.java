package org.example.ex_05.dao;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.example.ex_05.model.entity.Prescription;
import org.hibernate.Hibernate;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PrescriptionDAO {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Prescription> findAll() {
        try (var session = sessionFactory.openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Prescription> cq = cb.createQuery(Prescription.class);
            Root<Prescription> root = cq.from(Prescription.class);
            cq.select(root);
            List<Prescription> results = session.createQuery(cq).getResultList();
            // Khởi tạo medicines collection khi session còn mở để tránh LazyInitializationException
            for (Prescription prescription : results) {
                Hibernate.initialize(prescription.getMedicines());
            }
            return results;
        }
    }

    public Prescription findById(Integer id) {
        try (var session = sessionFactory.openSession()) {
            Prescription prescription = session.get(Prescription.class, id);
            if (prescription != null) {
                Hibernate.initialize(prescription.getMedicines());  // ← Thêm dòng này
            }
            return prescription;
        }
    }


    public List<Prescription> findByPatientId(Integer patientId) {
        try (var session = sessionFactory.openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Prescription> cq = cb.createQuery(Prescription.class);
            Root<Prescription> root = cq.from(Prescription.class);
            cq.where(cb.equal(root.get("patientId"), patientId));
            List<Prescription> results = session.createQuery(cq).getResultList();
            // Khởi tạo medicines collection khi session còn mở để tránh LazyInitializationException
            for (Prescription prescription : results) {
                Hibernate.initialize(prescription.getMedicines());
            }
            return results;
        }
    }

    public void save(Prescription prescription) {
        Transaction transaction = null;
        try (var session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.saveOrUpdate(prescription);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }

    public void delete(Integer id) {
        Transaction transaction = null;
        try (var session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Prescription prescription = session.get(Prescription.class, id);
            if (prescription != null) {
                session.delete(prescription);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }
}
