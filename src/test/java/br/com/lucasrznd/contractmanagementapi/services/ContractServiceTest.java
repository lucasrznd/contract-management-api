package br.com.lucasrznd.contractmanagementapi.services;

import br.com.lucasrznd.contractmanagementapi.controllers.exceptions.ResourceNotFoundException;
import br.com.lucasrznd.contractmanagementapi.entities.Contract;
import br.com.lucasrznd.contractmanagementapi.mappers.ContractMapper;
import br.com.lucasrznd.contractmanagementapi.repositories.ContractRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static br.com.lucasrznd.contractmanagementapi.common.ContractConstants.*;
import static br.com.lucasrznd.contractmanagementapi.common.CompanyConstants.COMPANY_ID;
import static br.com.lucasrznd.contractmanagementapi.common.SellerConstants.SELLER_ID;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContractServiceTest {

    @InjectMocks
    private ContractService service;

    @Mock
    private ContractRepository repository;

    @Mock
    private PDFService pdfService;

    @Mock
    private ZapSignService zapSignService;

    @Mock
    private ContractMapper mapper;

    @Test
    public void saveContract_WithValidData_ReturnsContract() {
        when(mapper.toEntity(CONTRACT_REQUEST)).thenReturn(CONTRACT_ENTITY);
        when(repository.save(CONTRACT_ENTITY)).thenReturn(CONTRACT_ENTITY);
        when(mapper.toResponse(CONTRACT_ENTITY)).thenReturn(CONTRACT_RESPONSE);

        var savedContract = service.save(CONTRACT_REQUEST);

        assertThat(savedContract).isNotNull();
        verify(mapper).toEntity(CONTRACT_REQUEST);
        verify(repository).save(CONTRACT_ENTITY);
        verify(mapper).toResponse(CONTRACT_ENTITY);
    }

    @Test
    public void saveContract_WithInvalidClientCompany_ThrowsException() {
        var request = CONTRACT_REQUEST.withClientCompany(null);
        when(mapper.toEntity(request)).thenThrow(DataIntegrityViolationException.class);

        assertThatThrownBy(() -> service.save(request)).isInstanceOf(DataIntegrityViolationException.class);
        verify(repository, times(0)).save(any());
        verify(mapper, times(0)).toResponse(any());
    }

    @Test
    public void saveContract_WithInvalidAdvertisingOrder_ThrowsException() {
        var request = CONTRACT_REQUEST.withAdvertisingOrder(null);
        when(mapper.toEntity(request)).thenThrow(DataIntegrityViolationException.class);

        assertThatThrownBy(() -> service.save(request)).isInstanceOf(DataIntegrityViolationException.class);
        verify(repository, times(0)).save(any());
        verify(mapper, times(0)).toResponse(any());
    }

    @Test
    public void saveContract_WithInvalidSpotDuration_ThrowsException() {
        var request = CONTRACT_REQUEST.withSpotDuration(null);
        when(mapper.toEntity(request)).thenThrow(DataIntegrityViolationException.class);

        assertThatThrownBy(() -> service.save(request)).isInstanceOf(DataIntegrityViolationException.class);
        verify(repository, times(0)).save(any());
        verify(mapper, times(0)).toResponse(any());
    }

    @Test
    public void saveContract_WithInvalidStartDate_ThrowsException() {
        var request = CONTRACT_REQUEST.withStartDate(null);
        when(mapper.toEntity(request)).thenThrow(DataIntegrityViolationException.class);

        assertThatThrownBy(() -> service.save(request)).isInstanceOf(DataIntegrityViolationException.class);
        verify(repository, times(0)).save(any());
        verify(mapper, times(0)).toResponse(any());
    }

    @Test
    public void saveContract_WithInvalidEndDate_ThrowsException() {
        var request = CONTRACT_REQUEST.withEndDate(null);
        when(mapper.toEntity(request)).thenThrow(DataIntegrityViolationException.class);

        assertThatThrownBy(() -> service.save(request)).isInstanceOf(DataIntegrityViolationException.class);
        verify(repository, times(0)).save(any());
        verify(mapper, times(0)).toResponse(any());
    }

    @Test
    public void saveContract_WithInvalidMonthlyPrice_ThrowsException() {
        var request = CONTRACT_REQUEST.withMonthlyPrice(null);
        when(mapper.toEntity(request)).thenThrow(DataIntegrityViolationException.class);

        assertThatThrownBy(() -> service.save(request)).isInstanceOf(DataIntegrityViolationException.class);
        verify(repository, times(0)).save(any());
        verify(mapper, times(0)).toResponse(any());
    }

    @Test
    public void saveContract_WithInvalidPaymentMethod_ThrowsException() {
        var request = CONTRACT_REQUEST.withPaymentMethod(null);
        when(mapper.toEntity(request)).thenThrow(DataIntegrityViolationException.class);

        assertThatThrownBy(() -> service.save(request)).isInstanceOf(DataIntegrityViolationException.class);
        verify(repository, times(0)).save(any());
        verify(mapper, times(0)).toResponse(any());
    }

    @Test
    public void saveContract_WithInvalidPaymentDueDay_ThrowsException() {
        var request = CONTRACT_REQUEST.withPaymentDueDay(null);
        when(mapper.toEntity(request)).thenThrow(DataIntegrityViolationException.class);

        assertThatThrownBy(() -> service.save(request)).isInstanceOf(DataIntegrityViolationException.class);
        verify(repository, times(0)).save(any());
        verify(mapper, times(0)).toResponse(any());
    }

    @Test
    public void findContractById_WithExistingId_ReturnsContract() {
        when(repository.findById(CONTRACT_ID)).thenReturn(Optional.of(CONTRACT_ENTITY));
        when(mapper.toResponse(CONTRACT_ENTITY)).thenReturn(CONTRACT_RESPONSE);

        var foundContract = service.findById(CONTRACT_ID);

        assertThat(foundContract).isEqualTo(CONTRACT_RESPONSE);
        verify(repository).findById(CONTRACT_ID);
        verify(mapper).toResponse(CONTRACT_ENTITY);
    }

    @Test
    public void findContractById_WithUnexistingId_ThrowsException() {
        when(repository.findById(CONTRACT_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(CONTRACT_ID)).isInstanceOf(ResourceNotFoundException.class);
        verify(mapper, times(0)).toResponse(any());
    }

    @Test
    public void updateContract_WithExistingId_ReturnsUpdatedContract() {
        when(repository.findById(CONTRACT_ID)).thenReturn(Optional.of(CONTRACT_ENTITY));
        when(mapper.update(UPDATE_CONTRACT_REQUEST, CONTRACT_ENTITY)).thenReturn(UPDATED_ENTITY);
        when(repository.save(UPDATED_ENTITY)).thenReturn(UPDATED_ENTITY);
        when(mapper.toResponse(UPDATED_ENTITY)).thenReturn(CONTRACT_RESPONSE);

        var updatedContract = service.update(CONTRACT_ID, UPDATE_CONTRACT_REQUEST);

        assertThat(updatedContract).isNotNull();
        verify(mapper).update(UPDATE_CONTRACT_REQUEST, CONTRACT_ENTITY);
        verify(repository).save(UPDATED_ENTITY);
    }

    @Test
    public void updateContract_WithUnexistingId_ThrowsException() {
        when(repository.findById(CONTRACT_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.update(CONTRACT_ID, UPDATE_CONTRACT_REQUEST)).isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    public void listContracts_ReturnsPagedContracts() {
        var pageable = PageRequest.of(0, 10);
        when(repository.findAll(any(Specification.class), eq(pageable))).thenReturn(new PageImpl<>(List.of(CONTRACT_ENTITY), pageable, 1));
        when(mapper.toResponse(CONTRACT_ENTITY)).thenReturn(CONTRACT_RESPONSE);

        var contractsPage = service.findAll("text", pageable);

        assertThat(contractsPage).isNotNull();
        assertThat(contractsPage.getContent()).containsExactly(CONTRACT_RESPONSE);
        assertThat(contractsPage.getTotalElements()).isEqualTo(1);
        verify(repository).findAll(any(Specification.class), eq(pageable));
        verify(mapper).toResponse(CONTRACT_ENTITY);
    }

    @Test
    public void listContracts_WithExpirationNextWeek_ReturnsExpiringContracts() {
        when(repository.findAll()).thenReturn(CONTRACT_ENTITY_LIST);
        when(mapper.toResponse(CONTRACT_ENTITY_LIST.get(0))).thenReturn(CONTRACT_RESPONSE);

        var contracts = service.findAllByExpirationNextWeek();

        assertThat(contracts).isNotEmpty();
        assertThat(contracts.size()).isEqualTo(1);
        verify(repository).findAll();
        verify(mapper).toResponse(CONTRACT_ENTITY);
    }

    @Test
    public void listLastFiveContracts_ReturnsContracts() {
        List<Contract> contractEntityList = Arrays.asList(CONTRACT_ENTITY, CONTRACT_ENTITY,
                CONTRACT_ENTITY, CONTRACT_ENTITY, CONTRACT_ENTITY);

        when(repository.findLastFiveOrderByIdDesc()).thenReturn(contractEntityList);
        when(mapper.toResponse(CONTRACT_ENTITY)).thenReturn(CONTRACT_RESPONSE);

        var contracts = service.findLastFive();

        assertThat(contracts).isNotEmpty();
        assertThat(contracts.size()).isEqualTo(5);
        verify(repository).findLastFiveOrderByIdDesc();
        verify(mapper, times(5)).toResponse(any(Contract.class));
    }

    @Test
    public void listContracts_WithCompanyAndSellerAndDateRange_ReturnsContracts() {
        when(repository.findByCompanyAndSellerAndDateRange(LocalDate.of(2024, 1, 1),
                LocalDate.of(2025, 1, 1), COMPANY_ID, SELLER_ID)).thenReturn(CONTRACT_ENTITY_LIST);
        when(mapper.toResponse(CONTRACT_ENTITY_LIST.get(0))).thenReturn(CONTRACT_RESPONSE);

        var contracts = service.list(LocalDate.of(2024, 1, 1), LocalDate.of(2025, 1, 1), COMPANY_ID, SELLER_ID);

        assertThat(contracts).isNotEmpty();
        assertThat(contracts.size()).isEqualTo(1);
        verify(repository).findByCompanyAndSellerAndDateRange(LocalDate.of(2024, 1, 1), LocalDate.of(2025, 1, 1), COMPANY_ID, SELLER_ID);
        verify(mapper).toResponse(CONTRACT_ENTITY_LIST.get(0));
    }

    @Test
    public void countContracts_ReturnsContractsQuantity() {
        when(repository.count()).thenReturn(1L);

        var contractsQuantity = service.countContracts();

        assertThat(contractsQuantity).isNotNull();
        assertThat(contractsQuantity).isEqualTo(1);
        verify(repository).count();
    }

    @Test
    public void getTotalEstimatedRevenue_ReturnsTotalEstimatedRevenue() {
        Contract contract = new Contract(null, null, null, null, 0.30, 1, 0.45, 2, LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 3, 1), 600.00, 3, "10 Minutes", null, null, null, null, null);
        when(repository.findAll()).thenReturn(List.of(contract));

        String totalRevenue = service.totalEstimatedRevenue();

        assertThat(totalRevenue).isNotBlank();
        assertThat(totalRevenue).isEqualTo("R$ 1.200,00");
    }

    @Test
    public void deleteContract_WithExistingId_DoesNotThrowAnyException() {
        when(repository.findById(CONTRACT_ID)).thenReturn(Optional.of(CONTRACT_ENTITY));

        assertThatCode(() -> service.delete(CONTRACT_ID)).doesNotThrowAnyException();
        verify(repository).findById(CONTRACT_ID);
        verify(repository).delete(any(Contract.class));
    }

    @Test
    public void deleteContract_WithUnexistingId_ThrowsException() {
        assertThatCode(() -> service.delete(CONTRACT_ID)).isInstanceOf(ResourceNotFoundException.class);

        verify(repository).findById(CONTRACT_ID);
        verify(repository, times(0)).delete(any(Contract.class));
    }

}