package org.example.bean;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.example.entity.HumanBeing;
import org.example.enums.WeaponType;
import org.example.exception.BusinessException;
import org.example.service.HumanBeingService;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Named
@RequestScoped
public class SpecialBean {

    private static final Logger LOG = Logger.getLogger(SpecialBean.class.getName());

    @Inject
    private HumanBeingService service;

    // Операция 1
    private Double averageImpactSpeed;

    public void calculateAverage() {
        try {
            averageImpactSpeed = service.getAverageImpactSpeed();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Ошибка при расчёте среднего impactSpeed", e);
            error("Не удалось рассчитать среднее значение.");
        }
    }

    public Double getAverageImpactSpeed() { return averageImpactSpeed; }

    // Операция 2
    private WeaponType searchWeaponType;
    private Long weaponCount;

    public void countByWeapon() {
        try {
            weaponCount = service.countByWeaponType(searchWeaponType);
        } catch (BusinessException e) {
            warn(e.getMessage());
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Ошибка при подсчёте по weaponType", e);
            error("Не удалось выполнить подсчёт.");
        }
    }

    public WeaponType getSearchWeaponType() { return searchWeaponType; }
    public void setSearchWeaponType(WeaponType searchWeaponType) { this.searchWeaponType = searchWeaponType; }
    public Long getWeaponCount() { return weaponCount; }

    // Операция 3
    private WeaponType greaterThanWeaponType;
    private List<HumanBeing> greaterWeaponsResult;

    public void findGreaterWeapons() {
        try {
            greaterWeaponsResult = service.findByWeaponTypeGreaterThan(greaterThanWeaponType);
        } catch (BusinessException e) {
            warn(e.getMessage());
            greaterWeaponsResult = null;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Ошибка при поиске weaponType > заданного", e);
            error("Не удалось выполнить поиск.");
            greaterWeaponsResult = null;
        }
    }

    public WeaponType getGreaterThanWeaponType() { return greaterThanWeaponType; }
    public void setGreaterThanWeaponType(WeaponType greaterThanWeaponType) { this.greaterThanWeaponType = greaterThanWeaponType; }
    public List<HumanBeing> getGreaterWeaponsResult() { return greaterWeaponsResult; }

    // Операция 4
    private Integer updatedCount;

    public void makeAllSad() {
        try {
            updatedCount = service.updateAllMoodsToSorrow();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Ошибка при обновлении настроения", e);
            error("Не удалось обновить настроение.");
        }
    }

    public Integer getUpdatedCount() { return updatedCount; }

    // Операция 5
    private Integer ladaCount;

    public void giveLadas() {
        try {
            ladaCount = service.giveCarsToEveryone();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Ошибка при выдаче Lada Kalina", e);
            error("Не удалось выдать машины.");
        }
    }

    public Integer getLadaCount() { return ladaCount; }

    // Для выпадающих списков
    public WeaponType[] getWeaponTypes() { return WeaponType.values(); }

    // --- Вспомогательные ---

    private void info(String detail) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Успех", detail));
    }

    private void warn(String detail) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_WARN, "Ошибка", detail));
    }

    private void error(String detail) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ошибка", detail));
    }
}