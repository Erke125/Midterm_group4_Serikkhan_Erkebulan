package kz.narxoz.Midterm2.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pc_table")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PcEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String model;
    private int price;

    @ManyToOne
    @JoinTable(name = "brand_id")
    private BrandEntity brand;

}
