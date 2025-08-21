package br.com.uninter.gerenciadortarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.uninter.gerenciadortarefas.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    
}
