package org.example.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.enums.Mood;
import org.example.enums.WeaponType;

public class HumanBeingDto {

    private Integer id;

    @NotBlank(message = "Имя не может быть пустым")
    private String name;

    @NotNull(message = "Координата X обязательна")
    @Max(value = 977, message = "X не может быть больше 977")
    private Long coordX;

    @NotNull(message = "Координата Y обязательна")
    private Long coordY;

    @NotNull(message = "Поле realHero обязательно")
    private Boolean realHero;

    private boolean hasToothpick;

    @NotNull(message = "Настроение обязательно")
    private Mood mood;

    @NotNull(message = "ImpactSpeed обязателен")
    @Max(value = 95, message = "ImpactSpeed не может быть больше 95")
    @Min(value = 0, message = "ImpactSpeed не может быть меньше 0")
    private Integer impactSpeed;

    private WeaponType weaponType;

    private String carName;
    private Boolean carCool;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Long getCoordX() { return coordX; }
    public void setCoordX(Long coordX) { this.coordX = coordX; }

    public Long getCoordY() { return coordY; }
    public void setCoordY(Long coordY) { this.coordY = coordY; }

    public Boolean getRealHero() { return realHero; }
    public void setRealHero(Boolean realHero) { this.realHero = realHero; }

    public boolean isHasToothpick() { return hasToothpick; }
    public void setHasToothpick(boolean hasToothpick) { this.hasToothpick = hasToothpick; }

    public Mood getMood() { return mood; }
    public void setMood(Mood mood) { this.mood = mood; }

    public Integer getImpactSpeed() { return impactSpeed; }
    public void setImpactSpeed(Integer impactSpeed) { this.impactSpeed = impactSpeed; }

    public WeaponType getWeaponType() { return weaponType; }
    public void setWeaponType(WeaponType weaponType) { this.weaponType = weaponType; }

    public String getCarName() { return carName; }
    public void setCarName(String carName) { this.carName = carName; }

    public Boolean getCarCool() { return carCool; }
    public void setCarCool(Boolean carCool) { this.carCool = carCool; }
}