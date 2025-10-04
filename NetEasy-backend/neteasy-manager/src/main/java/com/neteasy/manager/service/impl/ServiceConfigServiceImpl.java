package com.neteasy.manager.service.impl;

import java.util.List;

import com.neteasy.manager.domain.vo.ServiceConfigVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neteasy.manager.mapper.ServiceConfigMapper;
import com.neteasy.manager.domain.ServiceConfig;
import com.neteasy.manager.service.IServiceConfigService;

/**
 * 房屋租赁配置Service业务层处理
 * 
 * @author zyuge
 * @date 2025-09-18
 */
@Service
public class ServiceConfigServiceImpl implements IServiceConfigService 
{
    @Autowired
    private ServiceConfigMapper serviceConfigMapper;

    /**
     * 查询房屋租赁配置
     * 
     * @param id 房屋租赁配置主键
     * @return 房屋租赁配置
     */
    @Override
    public ServiceConfig selectServiceConfigById(Long id)
    {
        return serviceConfigMapper.selectServiceConfigById(id);
    }

    /**
     * 查询房屋租赁配置列表
     * 
     * @param serviceConfig 房屋租赁配置
     * @return 房屋租赁配置
     */
    @Override
    public List<ServiceConfig> selectServiceConfigList(ServiceConfig serviceConfig)
    {
        return serviceConfigMapper.selectServiceConfigList(serviceConfig);
    }

    /**
     * 新增房屋租赁配置
     * 
     * @param serviceConfig 房屋租赁配置
     * @return 结果
     */
    @Override
    public int insertServiceConfig(ServiceConfig serviceConfig)
    {
        return serviceConfigMapper.insertServiceConfig(serviceConfig);
    }

    /**
     * 修改房屋租赁配置
     * 
     * @param serviceConfig 房屋租赁配置
     * @return 结果
     */
    @Override
    public int updateServiceConfig(ServiceConfig serviceConfig)
    {
        return serviceConfigMapper.updateServiceConfig(serviceConfig);
    }

    /**
     * 批量删除房屋租赁配置
     * 
     * @param ids 需要删除的房屋租赁配置主键
     * @return 结果
     */
    @Override
    public int deleteServiceConfigByIds(Long[] ids)
    {
        return serviceConfigMapper.deleteServiceConfigByIds(ids);
    }

    /**
     * 删除房屋租赁配置信息
     * 
     * @param id 房屋租赁配置主键
     * @return 结果
     */
    @Override
    public int deleteServiceConfigById(Long id)
    {
        return serviceConfigMapper.deleteServiceConfigById(id);
    }

    @Override
    public List<ServiceConfigVo> selectServiceConfigListWithFrontend(ServiceConfig serviceConfig) {
        return serviceConfigMapper.selectServiceConfigListWithFrontend(serviceConfig);
    }
}
