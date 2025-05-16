package repository;


import org.springframework.data.jpa.repository.JpaRepository;
import model.OrdemServico;

public interface OrdemServicoRepository extends JpaRepository<OrdemServico, Long> {}
