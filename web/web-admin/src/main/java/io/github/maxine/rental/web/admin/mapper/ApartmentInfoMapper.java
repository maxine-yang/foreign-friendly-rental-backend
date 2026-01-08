package io.github.maxine.rental.web.admin.mapper;

import io.github.maxine.rental.model.entity.ApartmentInfo;
import io.github.maxine.rental.model.enums.LeaseStatus;
import io.github.maxine.rental.web.admin.vo.apartment.ApartmentItemVo;
import io.github.maxine.rental.web.admin.vo.apartment.ApartmentQueryVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

/**
* @author liubo
* @description 针对表【apartment_info(公寓信息表)】的数据库操作Mapper
* @createDate 2023-07-24 15:48:00
* @Entity io.github.maxine.rental.model.ApartmentInfo
*/
public interface ApartmentInfoMapper extends BaseMapper<ApartmentInfo> {

    IPage<ApartmentItemVo> pageItem(Page<ApartmentItemVo> page, ApartmentQueryVo queryVo);

}




