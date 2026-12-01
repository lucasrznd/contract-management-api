package br.com.lucasrznd.contractmanagementapi.dtos.response;

import java.util.UUID;

public record CompanyResponse(UUID id,
                              String businessName,
                              String tradeName,
                              String registrationNumber,
                              String cpf,
                              String stateRegistration,
                              String phoneNumber,
                              String email,
                              String streetName,
                              String avenueName,
                              Integer number,
                              String city,
                              String state,
                              String zipCode,
                              String urlImage) {
}
