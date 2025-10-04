package com.neteasy.manager.mapper;

import com.neteasy.manager.domain.vo.UserPostVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ServiceUserMapper {
    List<UserPostVo> getPostsByUserId(@Param("userId") Long userId);
}
