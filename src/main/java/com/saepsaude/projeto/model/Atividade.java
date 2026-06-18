package com.saepsaude.projeto.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "tb_atividade")
public class Atividade {
    @Id
    @GeneratedValue
    private Long id;
    private String tipoAtividade;
    private Double distancia_percorrida;
    private Integer duracaoAtividade;
    private Integer quantidadeCalorias;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "Usuario_id")
    private Usuario usuario_id;
}
