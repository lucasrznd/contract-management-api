package br.com.lucasrznd.contractmanagementapi.entities;

import br.com.lucasrznd.contractmanagementapi.utils.UuidV7;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@With
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tb_company")
public class ClientCompany {

    @Id
    @UuidV7
    private UUID id;

    @Column(unique = true)
    private String businessName;

    @Column(unique = true)
    private String tradeName;

    private String registrationNumber;

    private String cpf;
    private String stateRegistration;
    private String phoneNumber;
    private String email;
    private String streetName;
    private String avenueName;
    private Integer number;
    private String city;
    private String state;
    private String zipCode;

    /**
     * Object storage key of the company image.
     */
    @Column(columnDefinition = "TEXT")
    private String imageKey;

    public String getFullAddress() {
        StringBuilder sb = new StringBuilder();
        sb.append(streetName).append(", ").append(avenueName).append(", ");
        sb.append(number).append(", ").append(city);

        return sb.toString().toUpperCase();
    }

    public String getFullAddressWithArea() {
        StringBuilder sb = new StringBuilder();
        sb.append(streetName).append(", ").append(avenueName).append(", ");
        sb.append(number).append(", ").append(city).append(", ");
        sb.append(state).append(", ").append(zipCode);

        return sb.toString().toUpperCase();
    }

}
