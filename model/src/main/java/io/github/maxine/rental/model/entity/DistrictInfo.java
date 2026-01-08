package io.github.maxine.rental.model.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * Japan rental domain adaptation (MVP)
 * 
 * 地区信息实体类
 * 在日本租赁业务中，此表用于存储更细粒度的地区信息（如：町、丁目等）
 */
@Schema(description = "地区信息表")
@TableName(value = "district_info")
@Data
public class DistrictInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "区域名称")
    @TableField(value = "name")
    private String name;

    @Schema(description = "所属城市id")
    @TableField(value = "city_id")
    private Integer cityId;

}