package io.github.maxine.rental.web.admin.vo.attr;

import io.github.maxine.rental.model.entity.AttrKey;
import io.github.maxine.rental.model.entity.AttrValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;


@Data
public class AttrKeyVo extends AttrKey {

    @Schema(description = "属性value列表")
    private List<AttrValue> attrValueList;
}
