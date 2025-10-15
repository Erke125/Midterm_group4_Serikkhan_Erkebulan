package kz.narxoz.Midterm2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PcDto {
    private Long id;
    private String model;
    private int price;


}
