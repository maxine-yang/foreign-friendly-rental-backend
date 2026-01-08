package io.github.maxine.rental.model.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import io.github.maxine.rental.model.enums.IdentityDocumentType;
import io.github.maxine.rental.model.enums.LeaseSourceType;
import io.github.maxine.rental.model.enums.LeaseStatus;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Japan rental domain adaptation (MVP)
 * 
 * 租约信息实体类
 * 已适配日本租赁业务场景，支持外国人入居者身份信息管理
 */
@Schema(description = "租约信息表")
@TableName(value = "lease_agreement")
@Data
public class LeaseAgreement extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "承租人手机号码")
    @TableField(value = "phone")
    private String phone;

    @Schema(description = "承租人姓名")
    @TableField(value = "name")
    private String name;

    /**
     * 證件號碼（通用身份信息字段）
     * <p>
     * 用於外國人入居者身份確認，支持以下證件類型：
     * <ul>
     *   <li>護照號碼（PASSPORT）</li>
     *   <li>在留卡號碼（RESIDENCE_CARD）</li>
     *   <li>身份證號碼（ID_CARD，保留用於兼容歷史數據）</li>
     * </ul>
     * </p>
     * <p>
     * 數據庫字段：identification_number（保持不變以兼容現有數據）
     * </p>
     */
    @Schema(description = "證件號碼（用於外國人入居者身份確認，支持護照、在留卡、身份證）")
    @TableField(value = "identification_number")
    private String documentNumber;

    /**
     * 證件類型
     * <p>
     * 用於標識 documentNumber 字段中存儲的證件類型。
     * 允許為空，默認值為 ID_CARD（用於兼容已有數據）。
     * </p>
     * <p>
     * 該字段用於外國人入居者身份確認，支持護照、在留卡等外國人證件類型。
     * 保留 ID_CARD 類型是為了兼容歷史數據中的中國身份證記錄。
     * </p>
     */
    @Schema(description = "證件類型（1:護照 2:在留卡 3:身份證，允許為空，默認ID_CARD用於兼容歷史數據）")
    @TableField(value = "document_type")
    private IdentityDocumentType documentType;

    @Schema(description = "签约公寓id")
    @TableField(value = "apartment_id")
    private Long apartmentId;

    @Schema(description = "签约房间id")
    @TableField(value = "room_id")
    private Long roomId;

    @Schema(description = "租约开始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @TableField(value = "lease_start_date")
    private Date leaseStartDate;

    @Schema(description = "租约结束日期")
    @TableField(value = "lease_end_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date leaseEndDate;

    @Schema(description = "租期id")
    @TableField(value = "lease_term_id")
    private Long leaseTermId;

    @Schema(description = "租金（元/月）")
    @TableField(value = "rent")
    private BigDecimal rent;

    @Schema(description = "押金（元）")
    @TableField(value = "deposit")
    private BigDecimal deposit;

    @Schema(description = "支付类型id")
    @TableField(value = "payment_type_id")
    private Long paymentTypeId;

    @Schema(description = "租约状态")
    @TableField(value = "status")
    private LeaseStatus status;

    @Schema(description = "租约来源")
    @TableField(value = "source_type")
    private LeaseSourceType sourceType;

    @Schema(description = "备注信息")
    @TableField(value = "additional_info")
    private String additionalInfo;

}