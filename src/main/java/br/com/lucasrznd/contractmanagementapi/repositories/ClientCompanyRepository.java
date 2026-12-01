package br.com.lucasrznd.contractmanagementapi.repositories;

import br.com.lucasrznd.contractmanagementapi.entities.ClientCompany;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ClientCompanyRepository extends JpaRepository<ClientCompany, UUID>, JpaSpecificationExecutor<ClientCompany> {

    Optional<ClientCompany> findByTradeName(final String tradeName);

}
