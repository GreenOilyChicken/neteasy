package com.neteasy.manager.service;

import java.util.List;
import com.neteasy.manager.domain.HotAreas;

/**
 * 热门区域Service接口
 * 
 * @author zyuge
 * @date 2025-10-02
 */
public interface IHotAreasService 
{
    /**
     * 查询热门区域
     * 
     * @param id 热门区域主键
     * @return 热门区域
     */
    public HotAreas selectHotAreasById(Long id);

    /**
     * 查询热门区域列表
     * 
     * @param hotAreas 热门区域
     * @return 热门区域集合
     */
    public List<HotAreas> selectHotAreasList(HotAreas hotAreas);

    /**
     * 新增热门区域
     * 
     * @param hotAreas 热门区域
     * @return 结果
     */
    public int insertHotAreas(HotAreas hotAreas);

    /**
     * 修改热门区域
     * 
     * @param hotAreas 热门区域
     * @return 结果
     */
    public int updateHotAreas(HotAreas hotAreas);

    /**
     * 批量删除热门区域
     * 
     * @param ids 需要删除的热门区域主键集合
     * @return 结果
     */
    public int deleteHotAreasByIds(Long[] ids);

    /**
     * 删除热门区域信息
     * 
     * @param id 热门区域主键
     * @return 结果
     */
    public int deleteHotAreasById(Long id);
}
