package io.github.maxine.rental.web.app.mapper;

import io.github.maxine.rental.model.entity.FeeValue;
import io.github.maxine.rental.web.app.vo.fee.FeeValueVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * @author liubo
 * @description 针对表【fee_value(杂项费用值表)】的数据库操作Mapper
 * @createDate 2023-07-26 11:12:39
 * @Entity io.github.maxine.rental.model.entity.FeeValue
 */
public interface FeeValueMapper extends BaseMapper<FeeValue> {

    List<FeeValueVo> selectListByApartmentId(Long id);
}




