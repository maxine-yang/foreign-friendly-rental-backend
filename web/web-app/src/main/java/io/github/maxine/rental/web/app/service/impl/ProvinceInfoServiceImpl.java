package io.github.maxine.rental.web.app.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.github.maxine.rental.model.entity.ProvinceInfo;
import io.github.maxine.rental.web.app.service.ProvinceInfoService;
import io.github.maxine.rental.web.app.mapper.ProvinceInfoMapper;
import org.springframework.stereotype.Service;

/**
* @author liubo
* @description 针对表【province_info】的数据库操作Service实现
* @createDate 2023-07-26 11:12:39
*/
@Service
public class ProvinceInfoServiceImpl extends ServiceImpl<ProvinceInfoMapper, ProvinceInfo>
    implements ProvinceInfoService{

}




