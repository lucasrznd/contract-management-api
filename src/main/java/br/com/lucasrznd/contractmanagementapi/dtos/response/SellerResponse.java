package br.com.lucasrznd.contractmanagementapi.dtos.response;

import java.util.UUID;

public record SellerResponse(UUID id,
                             String name,
                             String phoneNumber,
                             String urlImage) {
}
