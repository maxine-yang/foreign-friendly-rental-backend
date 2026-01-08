package io.github.maxine.rental.web.app.service;

import io.github.maxine.rental.model.entity.ApartmentInfo;
import io.github.maxine.rental.web.app.vo.apartment.ApartmentDetailVo;
import io.github.maxine.rental.web.app.vo.apartment.ApartmentItemVo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author liubo
 * @description 针对表【apartment_info(公寓信息表)】的数据库操作Service
 * @createDate 2023-07-26 11:12:39
 */
public interface ApartmentInfoService extends IService<ApartmentInfo> {
    ApartmentItemVo selectApartmentItemVoById(Long id);

    ApartmentDetailVo getApartmentDetailById(Long id);

}
