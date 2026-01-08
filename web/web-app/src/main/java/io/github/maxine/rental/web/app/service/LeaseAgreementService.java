package io.github.maxine.rental.web.app.service;

import io.github.maxine.rental.model.entity.LeaseAgreement;
import io.github.maxine.rental.web.app.vo.agreement.AgreementDetailVo;
import io.github.maxine.rental.web.app.vo.agreement.AgreementItemVo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @author liubo
 * @description 针对表【lease_agreement(租约信息表)】的数据库操作Service
 * @createDate 2023-07-26 11:12:39
 */
public interface LeaseAgreementService extends IService<LeaseAgreement> {
    List<AgreementItemVo> listItem(String username);

    AgreementDetailVo getDetailById(Long id);
}
