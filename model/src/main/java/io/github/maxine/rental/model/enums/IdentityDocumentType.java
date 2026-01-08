package io.github.maxine.rental.model.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Japan rental domain adaptation (MVP)
 * 
 * 身份證件類型枚舉
 * <p>
 * 用於標識外國人入居者的身份證件類型，支持護照、在留卡等外國人證件。
 * 保留 ID_CARD 類型用於兼容歷史數據中的中國身份證記錄。
 * </p>
 */
public enum IdentityDocumentType implements BaseEnum {

    /**
     * 護照
     * <p>用於外國人入居者的護照證件</p>
     */
    PASSPORT(1, "護照"),

    /**
     * 在留卡
     * <p>用於外國人入居者的日本在留卡證件</p>
     */
    RESIDENCE_CARD(2, "在留卡"),

    /**
     * 身份證
     * <p>保留用於兼容歷史數據中的中國身份證記錄，新數據建議使用護照或在留卡</p>
     */
    ID_CARD(3, "身份證");

    @EnumValue
    @JsonValue
    private Integer code;

    private String name;

    IdentityDocumentType(Integer code, String name) {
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
