package fiap.com.br.Mottu.motos;

import fiap.com.br.Mottu.mecanico.Mecanico;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Moto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String modelo;

    @NotBlank
    private String marca;

    @NotNull
    @Enumerated(EnumType.STRING)
    private StatusMoto status;

    private String problema;

    @ManyToOne
    @JoinColumn(name = "mecanico_id")
    private Mecanico mecanicoResponsavel;

    @NotNull
    private Integer ano;

    @NotNull
    private Double precoPorDia;
}