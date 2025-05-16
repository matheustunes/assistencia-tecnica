package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import model.FormaPagamento;

public interface FormaPagamentoRepository extends JpaRepository<FormaPagamento, Long> {}