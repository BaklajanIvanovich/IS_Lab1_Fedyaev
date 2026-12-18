package org.example.mapper;

import jakarta.enterprise.context.ApplicationScoped;
import org.example.dto.HumanBeingDto;
import org.example.entity.Car;
import org.example.entity.Coordinates;
import org.example.entity.HumanBeing;

@ApplicationScoped
public class HumanBeingMapper {

    public HumanBeing toEntity(HumanBeingDto dto) {
        HumanBeing human = new HumanBeing();
        updateEntityFromDto(dto, human);
        return human;
    }

    public void updateEntityFromDto(HumanBeingDto dto, HumanBeing human) {
        human.setName(dto.getName());
        human.setRealHero(dto.getRealHero());
        human.setHasToothpick(dto.isHasToothpick());
        human.setMood(dto.getMood());
        human.setImpactSpeed(dto.getImpactSpeed());
        human.setWeaponType(dto.getWeaponType());

        Coordinates coords = human.getCoordinates();
        if (coords == null) {
            coords = new Coordinates();
            human.setCoordinates(coords);
        }
        coords.setX(dto.getCoordX() != null ? dto.getCoordX() : 0L);
        coords.setY(dto.getCoordY() != null ? dto.getCoordY() : 0L);

        if (dto.getCarName() != null || dto.getCarCool() != null) {
            Car car = human.getCar();
            if (car == null) {
                car = new Car();
                human.setCar(car);
            }
            car.setName(dto.getCarName());
            car.setCool(dto.getCarCool());
        } else {
            human.setCar(null);
        }
    }

    public HumanBeingDto toDto(HumanBeing human) {
        HumanBeingDto dto = new HumanBeingDto();
        dto.setId(human.getId());
        dto.setName(human.getName());
        dto.setRealHero(human.getRealHero());
        dto.setHasToothpick(human.isHasToothpick());
        dto.setMood(human.getMood());
        dto.setImpactSpeed(human.getImpactSpeed());
        dto.setWeaponType(human.getWeaponType());

        if (human.getCoordinates() != null) {
            dto.setCoordX(human.getCoordinates().getX());
            dto.setCoordY(human.getCoordinates().getY());
        }
        if (human.getCar() != null) {
            dto.setCarName(human.getCar().getName());
            dto.setCarCool(human.getCar().getCool());
        }
        return dto;
    }
}