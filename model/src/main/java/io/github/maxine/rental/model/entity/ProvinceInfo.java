package io.github.maxine.rental.model.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * Japan rental domain adaptation (MVP)
 * 
 * 省份信息实体类（日本业务场景：都道府県）
 * 在日本租赁业务中，此表用于存储都道府県（如：東京都、大阪府、北海道等）信息
 */
@Schema(description = "省份信息表（日本业务场景：都道府県）")
@TableName(value = "province_info")
@Data
public class ProvinceInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "省份名称")
    @TableField(value = "name")
    private String name;

}