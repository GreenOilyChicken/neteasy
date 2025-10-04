package com.neteasy.manager.service;

import com.neteasy.manager.domain.vo.UserPostVo;

import java.util.List;

public interface IServiceUserService {

    List<UserPostVo> getPostsByUserId(Long userId);
}
