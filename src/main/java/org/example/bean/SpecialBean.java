package org.example.bean;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.example.service.HumanBeingService;
import org.example.enums.WeaponType;
import java.util.List;
import org.example.entity.HumanBeing;

@Named
@RequestScoped
public class SpecialBean {

    @Inject
    private HumanBeingService service;

    private Double averageImpactSpeed;

    public void calculateAverage() {
        averageImpactSpeed = service.getAverageImpactSpeed();
    }

    public Double getAverageImpactSpeed() {
        return averageImpactSpeed;
    }

    private WeaponType searchWeaponType;
    private Long weaponCount;

    public void countByWeapon() {
        if (searchWeaponType != null) {
            weaponCount = service.countByWeaponType(searchWeaponType);
        } else {
            weaponCount = null;
        }
    }

    public WeaponType getSearchWeaponType() { return searchWeaponType; }
    public void setSearchWeaponType(WeaponType searchWeaponType) { this.searchWeaponType = searchWeaponType; }
    public Long getWeaponCount() { return weaponCount; }
    public WeaponType[] getWeaponTypes() { return WeaponType.values(); }

    // операция 3
    private WeaponType greaterThanWeaponType;
    private List<HumanBeing> greaterWeaponsResult;

    public void findGreaterWeapons() {
        if (greaterThanWeaponType != null) {
            greaterWeaponsResult = service.findByWeaponTypeGreaterThan(greaterThanWeaponType);
        } else {
            greaterWeaponsResult = null;
        }
    }

    public WeaponType getGreaterThanWeaponType() { return greaterThanWeaponType; }
    public void setGreaterThanWeaponType(WeaponType greaterThanWeaponType) { this.greaterThanWeaponType = greaterThanWeaponType; }
    public List<HumanBeing> getGreaterWeaponsResult() { return greaterWeaponsResult; }

    // операция 4
    private Integer updatedCount;
    public void makeAllSad() {
        updatedCount = service.updateAllMoodsToSorrow();
    }
    public Integer getUpdatedCount() {
        return updatedCount;
    }

    // операция 5
    private Integer ladaCount;

    public void giveLadas() {
        ladaCount = service.giveCarsToEveryone();
    }

    public Integer getLadaCount() {
        return ladaCount;
    }
}