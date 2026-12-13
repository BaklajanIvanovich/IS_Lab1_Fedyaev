package org.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.example.enums.Mood;
import org.example.enums.WeaponType;
import java.time.LocalDateTime;

@Entity
@Table(name = "human_being")
public class HumanBeing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Имя не может быть пустым")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "Координаты не могут быть null")
    @OneToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "coordinates_id", nullable = false)
    private Coordinates coordinates;

    @Column(nullable = false, updatable = false)
    private LocalDateTime creationDate;

    @NotNull(message = "Поле realHero не может быть null")
    @Column(nullable = false)
    private Boolean realHero;

    @Column(nullable = false)
    private boolean hasToothpick;

    @OneToOne(cascade = CascadeType.ALL, optional = true)
    @JoinColumn(name = "car_id")
    private Car car;

    @NotNull(message = "Настроение не может быть null")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Mood mood;

    @NotNull(message = "ImpactSpeed не может быть null")
    @Max(value = 95, message = "ImpactSpeed не может быть больше 95")
    @Column(nullable = false)
    private Integer impactSpeed;

    @Enumerated(EnumType.STRING)
    private WeaponType weaponType;

    public HumanBeing() {}

    @PrePersist
    protected void onCreate() {
        creationDate = LocalDateTime.now();
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Coordinates getCoordinates() { return coordinates; }
    public void setCoordinates(Coordinates coordinates) { this.coordinates = coordinates; }
    public LocalDateTime getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDateTime creationDate) { this.creationDate = creationDate; }
    public Boolean getRealHero() { return realHero; }
    public void setRealHero(Boolean realHero) { this.realHero = realHero; }
    public boolean isHasToothpick() { return hasToothpick; }
    public void setHasToothpick(boolean hasToothpick) { this.hasToothpick = hasToothpick; }
    public Car getCar() { return car; }
    public void setCar(Car car) { this.car = car; }
    public Mood getMood() { return mood; }
    public void setMood(Mood mood) { this.mood = mood; }
    public Integer getImpactSpeed() { return impactSpeed; }
    public void setImpactSpeed(Integer impactSpeed) { this.impactSpeed = impactSpeed; }
    public WeaponType getWeaponType() { return weaponType; }
    public void setWeaponType(WeaponType weaponType) { this.weaponType = weaponType; }
}