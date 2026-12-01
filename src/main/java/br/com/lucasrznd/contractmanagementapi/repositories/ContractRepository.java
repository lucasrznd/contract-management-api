package br.com.lucasrznd.contractmanagementapi.repositories;

import br.com.lucasrznd.contractmanagementapi.entities.Contract;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface ContractRepository extends JpaRepository<Contract, Long>, JpaSpecificationExecutor<Contract> {

    /**
     * Fetches company and seller in the same query, avoiding N+1 selects when listing contracts.
     */
    @Override
    @EntityGraph(attributePaths = {"clientCompany", "seller"})
    Page<Contract> findAll(Specification<Contract> spec, Pageable pageable);

    @Query("SELECT c FROM Contract c ORDER BY c.id DESC LIMIT 5")
    List<Contract> findLastFiveOrderByIdDesc();

    @Query("SELECT c FROM Contract c WHERE (:companyId IS NULL OR c.clientCompany.id = :companyId) " +
            "AND (:sellerId IS NULL OR c.seller.id = :sellerId) " +
            "AND c.startDate BETWEEN :startDate AND :endDate")
    List<Contract> findByCompanyAndSellerAndDateRange(LocalDate startDate, LocalDate endDate, Long companyId, UUID sellerId);

    List<Contract> findByClientCompanyIdAndSellerId(Long companyId, UUID sellerId);

}
