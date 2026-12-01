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
@Table(name = "tb_seller")
public class Seller {

    @Id
    @UuidV7
    private UUID id;
    private String name;
    private String phoneNumber;

    /**
     * Object storage key of the seller image (or a legacy external URL).
     */
    @Column(columnDefinition = "TEXT")
    private String imageKey;

}
