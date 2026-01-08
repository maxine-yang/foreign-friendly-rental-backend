package io.github.maxine.rental.model.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Japan rental domain adaptation (MVP)
 * 
 * 租约状态枚举
 * 已扩展支持日本租赁业务中的审查流程状态（REVIEWING, REVIEW_APPROVED, REVIEW_REJECTED）
 */
public enum LeaseStatus implements BaseEnum {

    SIGNING(1, "签约待确认"),
    SIGNED(2, "已签约"),
    CANCELED(3, "已取消"),
    EXPIRED(4, "已到期"),
    WITHDRAWING(5, "退租待确认"),
    WITHDRAWN(6, "已退租"),
    RENEWING(7, "续约待确认"),
    REVIEWING(8, "審查中"),
    REVIEW_APPROVED(9, "審查通過"),
    REVIEW_REJECTED(10, "審查不通過");

    @EnumValue
    @JsonValue
    private Integer code;

    private String name;

    LeaseStatus(Integer code, String name) {
        this.code = code;
        this.name = name;
    }

    @Override
    public Integer getCode() {
        return this.code;
    }

    @Override
    public String getName() {
        return this.name;
    }

}
