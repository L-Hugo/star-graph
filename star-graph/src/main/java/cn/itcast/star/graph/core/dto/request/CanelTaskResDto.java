package cn.itcast.star.graph.core.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CanelTaskResDto {

    private String tempId = "";
    private Long index;

}