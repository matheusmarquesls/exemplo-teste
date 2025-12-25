package school.sptech.exemplo_teste.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import school.sptech.exemplo_teste.entity.Empresa;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
}
