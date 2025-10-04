package com.neteasy.manager.service.impl;

import com.neteasy.manager.domain.vo.UserPostVo;
import com.neteasy.manager.mapper.ServiceUserMapper;
import com.neteasy.manager.service.IServiceUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceUserServiceImpl implements IServiceUserService {

    @Autowired
    private ServiceUserMapper serviceUserMapper;

    @Override
    public List<UserPostVo> getPostsByUserId(Long userId) {
        return serviceUserMapper.getPostsByUserId(userId);
    }
}
