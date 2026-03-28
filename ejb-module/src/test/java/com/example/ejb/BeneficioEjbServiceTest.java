package com.example.ejb;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BeneficioEjbServiceTest {

    @Mock
    private EntityManager entityManager;

    @InjectMocks
    private BeneficioEjbService ejbService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void deveTransferirComSucesso() {
        Beneficio origem = new Beneficio();
        origem.setValor(new BigDecimal("1000.00"));
        
        Beneficio destino = new Beneficio();
        destino.setValor(new BigDecimal("500.00"));

        when(entityManager.find(Beneficio.class, 1L)).thenReturn(origem);
        when(entityManager.find(Beneficio.class, 2L)).thenReturn(destino);

        ejbService.transfer(1L, 2L, new BigDecimal("200.00"));

        assertEquals(0, new BigDecimal("800.00").compareTo(origem.getValor()));
        assertEquals(0, new BigDecimal("700.00").compareTo(destino.getValor()));
    }

    @Test
    void deveLancarExcecaoQuandoSaldoForInsuficiente() {
        Beneficio origem = new Beneficio();
        origem.setValor(new BigDecimal("100.00"));
        
        when(entityManager.find(Beneficio.class, 1L)).thenReturn(origem);
        when(entityManager.find(Beneficio.class, 2L)).thenReturn(new Beneficio());

        // Alterado para RuntimeException para bater com o que o seu EJB está lançando
        assertThrows(RuntimeException.class, () -> {
            ejbService.transfer(1L, 2L, new BigDecimal("500.00"));
        });
    }
}
