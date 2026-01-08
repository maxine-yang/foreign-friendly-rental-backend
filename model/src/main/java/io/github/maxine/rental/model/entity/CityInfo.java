package io.github.maxine.rental.model.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * Japan rental domain adaptation (MVP)
 * 
 * 城市信息实体类（日本业务场景：市区町村）
 * 在日本租赁业务中，此表用于存储市区町村（如：新宿区、渋谷区、横浜市等）信息
 */
@Schema(description = "城市信息表（日本业务场景：市区町村）")
@TableName(value = "city_info")
@Data
public class CityInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "城市名称")
    @TableField(value = "name")
    private String name;

    @Schema(description = "所属省份id")
    @TableField(value = "province_id")
    private Integer provinceId;

}