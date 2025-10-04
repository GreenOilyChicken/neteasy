package com.neteasy.manager.mapper;

import java.util.List;
import com.neteasy.manager.domain.ServiceConfig;
import com.neteasy.manager.domain.vo.ServiceConfigVo;

/**
 * 房屋租赁配置Mapper接口
 * 
 * @author zyuge
 * @date 2025-09-18
 */
public interface ServiceConfigMapper 
{
    /**
     * 查询房屋租赁配置
     * 
     * @param id 房屋租赁配置主键
     * @return 房屋租赁配置
     */
    public ServiceConfig selectServiceConfigById(Long id);

    /**
     * 查询房屋租赁配置列表
     * 
     * @param serviceConfig 房屋租赁配置
     * @return 房屋租赁配置集合
     */
    public List<ServiceConfig> selectServiceConfigList(ServiceConfig serviceConfig);

    /**
     * 新增房屋租赁配置
     * 
     * @param serviceConfig 房屋租赁配置
     * @return 结果
     */
    public int insertServiceConfig(ServiceConfig serviceConfig);

    /**
     * 修改房屋租赁配置
     * 
     * @param serviceConfig 房屋租赁配置
     * @return 结果
     */
    public int updateServiceConfig(ServiceConfig serviceConfig);

    /**
     * 删除房屋租赁配置
     * 
     * @param id 房屋租赁配置主键
     * @return 结果
     */
    public int deleteServiceConfigById(Long id);

    /**
     * 批量删除房屋租赁配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteServiceConfigByIds(Long[] ids);

    List<ServiceConfigVo> selectServiceConfigListWithFrontend(ServiceConfig serviceConfig);
}
