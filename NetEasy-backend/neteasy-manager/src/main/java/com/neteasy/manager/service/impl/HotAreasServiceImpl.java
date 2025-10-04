package com.neteasy.manager.service.impl;

import java.util.List;
import com.neteasy.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neteasy.manager.mapper.HotAreasMapper;
import com.neteasy.manager.domain.HotAreas;
import com.neteasy.manager.service.IHotAreasService;

/**
 * 热门区域Service业务层处理
 * 
 * @author zyuge
 * @date 2025-10-02
 */
@Service
public class HotAreasServiceImpl implements IHotAreasService 
{
    @Autowired
    private HotAreasMapper hotAreasMapper;

    /**
     * 查询热门区域
     * 
     * @param id 热门区域主键
     * @return 热门区域
     */
    @Override
    public HotAreas selectHotAreasById(Long id)
    {
        return hotAreasMapper.selectHotAreasById(id);
    }

    /**
     * 查询热门区域列表
     * 
     * @param hotAreas 热门区域
     * @return 热门区域
     */
    @Override
    public List<HotAreas> selectHotAreasList(HotAreas hotAreas)
    {
        return hotAreasMapper.selectHotAreasList(hotAreas);
    }

    /**
     * 新增热门区域
     * 
     * @param hotAreas 热门区域
     * @return 结果
     */
    @Override
    public int insertHotAreas(HotAreas hotAreas)
    {
        hotAreas.setCreateTime(DateUtils.getNowDate());
        return hotAreasMapper.insertHotAreas(hotAreas);
    }

    /**
     * 修改热门区域
     * 
     * @param hotAreas 热门区域
     * @return 结果
     */
    @Override
    public int updateHotAreas(HotAreas hotAreas)
    {
        hotAreas.setUpdateTime(DateUtils.getNowDate());
        return hotAreasMapper.updateHotAreas(hotAreas);
    }

    /**
     * 批量删除热门区域
     * 
     * @param ids 需要删除的热门区域主键
     * @return 结果
     */
    @Override
    public int deleteHotAreasByIds(Long[] ids)
    {
        return hotAreasMapper.deleteHotAreasByIds(ids);
    }

    /**
     * 删除热门区域信息
     * 
     * @param id 热门区域主键
     * @return 结果
     */
    @Override
    public int deleteHotAreasById(Long id)
    {
        return hotAreasMapper.deleteHotAreasById(id);
    }
}
