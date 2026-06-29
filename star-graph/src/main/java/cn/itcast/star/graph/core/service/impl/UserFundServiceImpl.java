package cn.itcast.star.graph.core.service.impl;

import cn.itcast.star.graph.core.mapper.UserFundMapper;
import cn.itcast.star.graph.core.pojo.UserFund;
import cn.itcast.star.graph.core.service.UserFundService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
* <p>
* sg_user_fund Service 接口实现
* </p>
*
* @author miukoo
* @since 2024-08-27 11:11:49
*/
@Service
@Transactional
@Slf4j
public class UserFundServiceImpl extends ServiceImpl<UserFundMapper, UserFund> implements UserFundService {


}