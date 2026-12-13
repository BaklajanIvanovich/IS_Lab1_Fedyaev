package org.example.bean;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.example.entity.Car;
import org.example.entity.Coordinates;
import org.example.entity.HumanBeing;
import org.example.enums.Mood;
import org.example.enums.WeaponType;
import org.example.service.HumanBeingService;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class HumanBeingBean implements Serializable {

    @Inject
    private HumanBeingService service;

    private List<HumanBeing> humans;
    private List<HumanBeing> filteredHumans;

    private HumanBeing selectedHuman;

    private Long coordX;
    private Long coordY;
    private String carName;
    private Boolean carCool;

    @PostConstruct
    public void init() {
        loadHumans();
        selectedHuman = createEmptyHuman();
    }

    // метод для пустышки
    private HumanBeing createEmptyHuman() {
        HumanBeing human = new HumanBeing();

        Coordinates coords = new Coordinates();
        coords.setX(0);
        coords.setY(0);
        human.setCoordinates(coords);
        human.setCar(null);
        human.setRealHero(false);
        human.setHasToothpick(false);
        human.setMood(Mood.SORROW);
        human.setImpactSpeed(0);
        human.setWeaponType(null);

        return human;
    }

    public void loadHumans() {
        humans = service.findAll();
    }

    // открыть окошко создания
    public void openNew() {
        selectedHuman = createEmptyHuman();
        coordX = null;
        coordY = null;
        carName = null;
        carCool = null;
    }

    // Открыть окошко редактирования
    public void openEdit(HumanBeing human) {
        this.selectedHuman = human;
        this.coordX = human.getCoordinates() != null ? human.getCoordinates().getX() : null;
        this.coordY = human.getCoordinates() != null ? human.getCoordinates().getY() : null;
        if (human.getCar() != null) {
            this.carName = human.getCar().getName();
            this.carCool = human.getCar().getCool();
        } else {
            this.carName = null;
            this.carCool = null;
        }
    }

    public void save() {
        try {
            if (selectedHuman.getCoordinates() == null) {
                selectedHuman.setCoordinates(new Coordinates());
            }
            selectedHuman.getCoordinates().setX(coordX != null ? coordX : 0);
            selectedHuman.getCoordinates().setY(coordY != null ? coordY : 0);

            if (carName != null || carCool != null) {
                if (selectedHuman.getCar() == null) {
                    selectedHuman.setCar(new Car());
                }
                selectedHuman.getCar().setName(carName);
                selectedHuman.getCar().setCool(carCool);
            } else {
                selectedHuman.setCar(null);
            }

            if (selectedHuman.getId() == null) {
                service.create(selectedHuman);
                addMessage("Успех", "Герой создан");
            } else {
                service.update(selectedHuman);
                addMessage("Успех", "Герой обновлен");
            }
            loadHumans();
        } catch (Exception e) {
            addMessage("Ошибка", "Не удалось сохранить: " + e.getMessage());
        }
    }

    public void delete(HumanBeing human) {
        try {
            service.delete(human.getId());
            loadHumans();
            addMessage("Успех", "Герой удален");
        } catch (Exception e) {
            addMessage("Ошибка", "Нельзя удалить: " + e.getMessage());
        }
    }

    private void addMessage(String summary, String detail) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, summary, detail));
    }

    public List<HumanBeing> getHumans() { return humans; }
    public List<HumanBeing> getFilteredHumans() { return filteredHumans; }
    public void setFilteredHumans(List<HumanBeing> filteredHumans) { this.filteredHumans = filteredHumans; }
    public HumanBeing getSelectedHuman() { return selectedHuman; }
    public void setSelectedHuman(HumanBeing selectedHuman) { this.selectedHuman = selectedHuman; }
    public Long getCoordX() { return coordX; }
    public void setCoordX(Long coordX) { this.coordX = coordX; }
    public Long getCoordY() { return coordY; }
    public void setCoordY(Long coordY) { this.coordY = coordY; }
    public String getCarName() { return carName; }
    public void setCarName(String carName) { this.carName = carName; }
    public Boolean getCarCool() { return carCool; }
    public void setCarCool(Boolean carCool) { this.carCool = carCool; }
    public Mood[] getMoods() { return Mood.values(); }
    public WeaponType[] getWeaponTypes() { return WeaponType.values(); }
}