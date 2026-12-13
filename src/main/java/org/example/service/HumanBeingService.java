package org.example.service;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.entity.HumanBeing;
import java.util.List;
import org.example.enums.WeaponType;
import org.example.enums.Mood;
import org.example.entity.Car;

@Stateless
public class HumanBeingService {

    @PersistenceContext(unitName = "humanBeingPU")
    private EntityManager em;

    public List<HumanBeing> findAll() {
        return em.createQuery("SELECT h FROM HumanBeing h", HumanBeing.class)
                .getResultList();
    }

    public HumanBeing findById(Integer id) {
        return em.find(HumanBeing.class, id);
    }

    public void create(HumanBeing human) {
        em.persist(human);
    }

    public HumanBeing update(HumanBeing human) {
        return em.merge(human);
    }

    public void delete(Integer id) {
        HumanBeing human = findById(id);
        if (human != null) {
            em.remove(human);
        }
    }
    // спец операция 1
    public Double getAverageImpactSpeed() {
        return em.createQuery("SELECT AVG(h.impactSpeed) FROM HumanBeing h", Double.class)
                .getSingleResult();
    }
    // спец операция 2
    public Long countByWeaponType(WeaponType weaponType) {
        return em.createQuery("SELECT COUNT(h) FROM HumanBeing h WHERE h.weaponType = :wt", Long.class)
                .setParameter("wt", weaponType)
                .getSingleResult();
    }
    // спец операция 3
    public List<HumanBeing> findByWeaponTypeGreaterThan(WeaponType weaponType) {
        if (weaponType == null) {
            return new java.util.ArrayList<>();
        }
        List<HumanBeing> all = em.createQuery("SELECT h FROM HumanBeing h", HumanBeing.class)
                .getResultList();
        List<HumanBeing> result = new java.util.ArrayList<>();
        for (HumanBeing h : all) {
            if (h.getWeaponType() != null && h.getWeaponType().ordinal() > weaponType.ordinal()) {
                result.add(h);
            }
        }
        return result;
    }
    // спец операция 4
    public int updateAllMoodsToSorrow() {
        return em.createQuery("UPDATE HumanBeing h SET h.mood = :sorrow")
                .setParameter("sorrow", Mood.SORROW)
                .executeUpdate();
    }

    // спец операция
    public int giveCarsToEveryone() {
        List<HumanBeing> withoutCar = em.createQuery(
                        "SELECT h FROM HumanBeing h WHERE h.car IS NULL", HumanBeing.class)
                .getResultList();

        for (HumanBeing h : withoutCar) {
            Car lada = new Car();
            lada.setName("Lada Kalina");
            lada.setCool(true);

            h.setCar(lada);
            em.merge(h);
        }

        return withoutCar.size();
    }
}