package br.com.serratec.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import br.com.serratec.entity.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

	//Forma mais longa
	
//	@Query(value = "SELECT * FROM FUNCIONARIO WHERE SALARIO BETWEEN :valorMinimo AND :valorMaximo", nativeQuery = true)
//	public Page<Funcionario> buscarFaixaSalarial(Double valorMinimo, Double valorMaximo, Pageable pageable);
//
//	@Query(value="SELECT * FROM FUNCIONARIO WHERE nome LIKE CONCAT('%', :parteNome, '%')", nativeQuery = true)
//	public Page<Funcionario> buscarNome(String parteNome, Pageable pageable);
	
	//forma mais curta
	public Page<Funcionario> findBySalarioBetween(Double valorMinimo, Double valorMaximo, Pageable pageable);
	public Page<Funcionario> findByNomeContaining(String parteNome, Pageable pageable);
}