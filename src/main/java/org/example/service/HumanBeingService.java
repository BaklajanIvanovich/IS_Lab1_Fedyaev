package org.example.service;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.dto.HumanBeingDto;
import org.example.entity.Car;
import org.example.entity.HumanBeing;
import org.example.enums.Mood;
import org.example.enums.WeaponType;
import org.example.exception.BusinessException;
import org.example.mapper.HumanBeingMapper;

import java.util.ArrayList;
import java.util.List;

@Stateless
public class HumanBeingService {

    @PersistenceContext(unitName = "humanBeingPU")
    private EntityManager em;

    @Inject
    private HumanBeingMapper mapper;

    public List<HumanBeing> findAll() {
        return em.createQuery("SELECT h FROM HumanBeing h", HumanBeing.class)
                .getResultList();
    }

    public HumanBeing findById(Integer id) {
        return em.find(HumanBeing.class, id);
    }

    public HumanBeingDto getDtoById(Integer id) {
        HumanBeing human = findById(id);
        if (human == null) {
            throw new BusinessException("Герой с ID " + id + " не найден");
        }
        return mapper.toDto(human);
    }

    public HumanBeing create(HumanBeingDto dto) {
        HumanBeing human = mapper.toEntity(dto);
        em.persist(human);
        return human;
    }

    public HumanBeing update(HumanBeingDto dto) {
        if (dto.getId() == null) {
            throw new BusinessException("Не указан ID для обновления");
        }
        HumanBeing human = em.find(HumanBeing.class, dto.getId());
        if (human == null) {
            throw new BusinessException("Герой с ID " + dto.getId() + " не найден");
        }
        mapper.updateEntityFromDto(dto, human);
        return em.merge(human);
    }

    public void delete(Integer id) {
        HumanBeing human = findById(id);
        if (human == null) {
            throw new BusinessException("Герой с ID " + id + " не найден");
        }

        if (human.getCar() != null) {
            Long otherWithCar = em.createQuery(
                            "SELECT COUNT(h) FROM HumanBeing h WHERE h.car.id = :carId AND h.id <> :id",
                            Long.class)
                    .setParameter("carId", human.getCar().getId())
                    .setParameter("id", id)
                    .getSingleResult();
            if (otherWithCar > 0) {
                throw new BusinessException(
                        "Нельзя удалить героя: с ним связаны другие объекты (машина используется другими героями)");
            }
        }

        if (human.getCoordinates() != null) {
            Long otherWithCoords = em.createQuery(
                            "SELECT COUNT(h) FROM HumanBeing h WHERE h.coordinates.id = :coordId AND h.id <> :id",
                            Long.class)
                    .setParameter("coordId", human.getCoordinates().getId())
                    .setParameter("id", id)
                    .getSingleResult();
            if (otherWithCoords > 0) {
                throw new BusinessException(
                        "Нельзя удалить героя: с ним связаны другие объекты (координаты используются другими героями)");
            }
        }

        em.remove(human);
    }

    //Спецоперации

    public Double getAverageImpactSpeed() {
        return em.createQuery("SELECT AVG(h.impactSpeed) FROM HumanBeing h", Double.class)
                .getSingleResult();
    }

    public Long countByWeaponType(WeaponType weaponType) {
        if (weaponType == null) {
            throw new BusinessException("Не выбрано оружие для подсчёта");
        }
        return em.createQuery("SELECT COUNT(h) FROM HumanBeing h WHERE h.weaponType = :wt", Long.class)
                .setParameter("wt", weaponType)
                .getSingleResult();
    }

    public List<HumanBeing> findByWeaponTypeGreaterThan(WeaponType weaponType) {
        if (weaponType == null) {
            throw new BusinessException("Не выбрано оружие для поиска");
        }
        List<WeaponType> greaterTypes = new ArrayList<>();
        for (WeaponType w : WeaponType.values()) {
            if (w.ordinal() > weaponType.ordinal()) {
                greaterTypes.add(w);
            }
        }
        if (greaterTypes.isEmpty()) {
            return new ArrayList<>();
        }
        return em.createQuery(
                        "SELECT h FROM HumanBeing h WHERE h.weaponType IN :types",
                        HumanBeing.class)
                .setParameter("types", greaterTypes)
                .getResultList();
    }

    public int updateAllMoodsToSorrow() {
        return em.createQuery("UPDATE HumanBeing h SET h.mood = :sorrow")
                .setParameter("sorrow", Mood.SORROW)
                .executeUpdate();
    }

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