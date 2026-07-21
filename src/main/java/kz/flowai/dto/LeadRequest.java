package kz.flowai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Входящие данные формы "Оставить заявку".
 */
public class LeadRequest {

    @NotBlank(message = "Укажите имя")
    @Size(max = 100, message = "Имя слишком длинное")
    private String name;

    @NotBlank(message = "Укажите телефон")
    @Pattern(regexp = "^\\+?[0-9()\\-\\s]{7,20}$", message = "Некорректный формат телефона")
    private String phone;

    @Size(max = 150, message = "Название компании слишком длинное")
    private String company;

    @Size(max = 1000, message = "Сообщение слишком длинное")
    private String message;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
