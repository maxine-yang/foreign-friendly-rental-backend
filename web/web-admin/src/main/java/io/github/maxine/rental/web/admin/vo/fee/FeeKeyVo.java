package io.github.maxine.rental.web.admin.vo.fee;

import io.github.maxine.rental.model.entity.FeeKey;
import io.github.maxine.rental.model.entity.FeeValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;


@Data
public class FeeKeyVo extends FeeKey {

    @Schema(description = "杂费value列表")
    private List<FeeValue> feeValueList;
}
