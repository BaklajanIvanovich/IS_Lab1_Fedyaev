package org.example.bean;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.example.dto.HumanBeingDto;
import org.example.entity.HumanBeing;
import org.example.enums.Mood;
import org.example.enums.WeaponType;
import org.example.exception.BusinessException;
import org.example.service.HumanBeingService;

import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Named
@ViewScoped
public class HumanBeingBean implements Serializable {

    private static final Logger LOG = Logger.getLogger(HumanBeingBean.class.getName());

    @Inject
    private HumanBeingService service;

    private List<HumanBeing> humans;
    private List<HumanBeing> filteredHumans;
    private HumanBeingDto selectedDto;

    @PostConstruct
    public void init() {
        loadHumans();
        selectedDto = createEmptyDto();
    }

    private HumanBeingDto createEmptyDto() {
        HumanBeingDto dto = new HumanBeingDto();
        dto.setCoordX(0L);
        dto.setCoordY(0L);
        dto.setRealHero(false);
        dto.setHasToothpick(false);
        dto.setMood(Mood.SORROW);
        dto.setImpactSpeed(0);
        dto.setWeaponType(null);
        dto.setCarName(null);
        dto.setCarCool(null);
        return dto;
    }

    public void loadHumans() {
        humans = service.findAll();
    }

    public void openNew() {
        selectedDto = createEmptyDto();
    }

    public void openEdit(Integer id) {
        try {
            selectedDto = service.getDtoById(id);
        } catch (BusinessException e) {
            addMessage(FacesMessage.SEVERITY_WARN, "Ошибка", e.getMessage());
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Ошибка при загрузке героя id=" + id, e);
            addMessage(FacesMessage.SEVERITY_ERROR, "Ошибка",
                    "Не удалось загрузить героя. Попробуйте позже.");
        }
    }

    public void save() {
        try {
            if (selectedDto.getId() == null) {
                service.create(selectedDto);
                addMessage(FacesMessage.SEVERITY_INFO, "Успех", "Герой создан");
            } else {
                service.update(selectedDto);
                addMessage(FacesMessage.SEVERITY_INFO, "Успех", "Герой обновлен");
            }
            loadHumans();
        } catch (BusinessException e) {
            addMessage(FacesMessage.SEVERITY_WARN, "Ошибка", e.getMessage());
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Ошибка при сохранении героя", e);
            addMessage(FacesMessage.SEVERITY_ERROR, "Ошибка",
                    "Произошла техническая ошибка при сохранении. Попробуйте позже.");
        }
    }

    public void delete(Integer id) {
        try {
            service.delete(id);
            loadHumans();
            addMessage(FacesMessage.SEVERITY_INFO, "Успех", "Герой удален");
        } catch (BusinessException e) {
            addMessage(FacesMessage.SEVERITY_WARN, "Ошибка", e.getMessage());
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Ошибка при удалении героя id=" + id, e);
            addMessage(FacesMessage.SEVERITY_ERROR, "Ошибка",
                    "Произошла техническая ошибка при удалении. Попробуйте позже.");
        }
    }

    private void addMessage(FacesMessage.Severity severity, String summary, String detail) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(severity, summary, detail));
    }

    public List<HumanBeing> getHumans() { return humans; }
    public List<HumanBeing> getFilteredHumans() { return filteredHumans; }
    public void setFilteredHumans(List<HumanBeing> filteredHumans) { this.filteredHumans = filteredHumans; }

    public HumanBeingDto getSelectedDto() { return selectedDto; }
    public void setSelectedDto(HumanBeingDto selectedDto) { this.selectedDto = selectedDto; }

    public Mood[] getMoods() { return Mood.values(); }
    public WeaponType[] getWeaponTypes() { return WeaponType.values(); }
}