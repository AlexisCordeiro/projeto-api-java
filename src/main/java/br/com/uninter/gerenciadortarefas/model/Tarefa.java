package br.com.uninter.gerenciadortarefas.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import lombok.Data; // Usando Lombok para reduzir código
import java.time.LocalDate;

@Entity
@Data // Anotação do Lombok que cria getters, setters, toString, etc.
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome; // Requisito: Nome da tarefa [cite: 35]
    private String responsavel; // Requisito: Responsável pela tarefa [cite: 37]
    private LocalDate dataEntrega; // Requisito: Data de entrega [cite: 36]
}