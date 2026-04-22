package com.re.session13_bai4.repository;

import com.re.session13_bai4.model.Medicine;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Medicine> findExpiredMedicines(LocalDate today) {
        try (Session session = sessionFactory.openSession()) {
            Query<Medicine> query = session.createQuery(
                    "FROM Medicine m WHERE m.expiryDate < :today",
                    Medicine.class
            );
            query.setParameter("today", today);
            return query.getResultList();
        }
    }
}
