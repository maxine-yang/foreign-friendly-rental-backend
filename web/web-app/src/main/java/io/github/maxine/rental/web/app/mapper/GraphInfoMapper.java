package io.github.maxine.rental.web.app.mapper;

import io.github.maxine.rental.model.entity.GraphInfo;
import io.github.maxine.rental.model.enums.ItemType;
import io.github.maxine.rental.web.app.vo.graph.GraphVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author liubo
* @description 针对表【graph_info(图片信息表)】的数据库操作Mapper
* @createDate 2023-07-26 11:12:39
* @Entity io.github.maxine.rental.model.entity.GraphInfo
*/
public interface GraphInfoMapper extends BaseMapper<GraphInfo> {

    List<GraphVo> selectListByItemTypeAndId(ItemType itemType, Long id);
}




