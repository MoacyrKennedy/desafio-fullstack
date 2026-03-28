package com.example.ejb;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.math.BigDecimal;

@Stateless
public class BeneficioEjbService {

    @PersistenceContext
    private EntityManager em;

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void transfer(Long fromId, Long toId, BigDecimal amount) {
        if (fromId == null || toId == null) {
            throw new IllegalArgumentException("Os IDs de origem e destino não podem ser nulos.");
        }

        if (fromId.equals(toId)) {
            throw new IllegalArgumentException("A conta de origem não pode ser igual à de destino.");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor da transferência precisa ser maior que zero.");
        }

        Beneficio origem = em.find(Beneficio.class, fromId);
        Beneficio destino = em.find(Beneficio.class, toId);

        if (origem == null) {
            throw new IllegalArgumentException("Benefício de origem não encontrado.");
        }

        if (destino == null) {
            throw new IllegalArgumentException("Benefício de destino não encontrado.");
        }

        if (origem.getValor().compareTo(amount) < 0) {
            throw new RuntimeException("Saldo insuficiente na conta de origem.");
        }

        origem.setValor(origem.getValor().subtract(amount));
        destino.setValor(destino.getValor().add(amount));
    }
}