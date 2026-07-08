package br.com.AutonomousAPI.dtos.request.freelancer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class CreateFreelancerDTO {

    @NotNull(message = "O gestor responsável deve ser informado.")
    @Positive(message = "O ID do gestor informado é inválido.")
    private Long managerId;

    @NotBlank(message = "O CPF do freelancer deve ser informado.")
    @Pattern(regexp = "\\d{11}", message = "O CPF deve conter exatamente 11 números, sem pontos ou traços.")
    private String cpf;

    @NotBlank(message = "O nome completo do freelancer deve ser informado.")
    private String name;

    @NotBlank(message = "O e-mail do freelancer deve ser informado.")
    @Email(message = "O e-mail informado é inválido. Exemplo: usuario@email.com")
    private String email;

    @NotBlank(message = "O telefone do freelancer deve ser informado.")
    @Pattern(regexp = "\\d{11}", message = "O telefone deve conter DDD e número, totalizando 11 dígitos.")
    private String phone;

    public CreateFreelancerDTO() {

    }

    public CreateFreelancerDTO(Long managerId, String cpf, String name, String email, String phone) {
        this.managerId = managerId;
        this.cpf = cpf;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public Long getManagerId() {
        return managerId;
    }

    public void setManagerId(Long managerId) {
        this.managerId = managerId;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getName() {
        return name;
    }

    public void setNome(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
