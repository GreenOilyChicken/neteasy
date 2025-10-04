package com.neteasy.manager.service;

import java.util.List;
import com.neteasy.manager.domain.MelbourneSuburb;

/**
 * 墨尔本suburbService接口
 * 
 * @author zyuge
 * @date 2025-09-18
 */
public interface IMelbourneSuburbService 
{
    /**
     * 查询墨尔本suburb
     * 
     * @param id 墨尔本suburb主键
     * @return 墨尔本suburb
     */
    public MelbourneSuburb selectMelbourneSuburbById(Long id);

    /**
     * 查询墨尔本suburb列表
     * 
     * @param melbourneSuburb 墨尔本suburb
     * @return 墨尔本suburb集合
     */
    public List<MelbourneSuburb> selectMelbourneSuburbList(MelbourneSuburb melbourneSuburb);

    /**
     * 新增墨尔本suburb
     * 
     * @param melbourneSuburb 墨尔本suburb
     * @return 结果
     */
    public int insertMelbourneSuburb(MelbourneSuburb melbourneSuburb);

    /**
     * 修改墨尔本suburb
     * 
     * @param melbourneSuburb 墨尔本suburb
     * @return 结果
     */
    public int updateMelbourneSuburb(MelbourneSuburb melbourneSuburb);

    /**
     * 批量删除墨尔本suburb
     * 
     * @param ids 需要删除的墨尔本suburb主键集合
     * @return 结果
     */
    public int deleteMelbourneSuburbByIds(Long[] ids);

    /**
     * 删除墨尔本suburb信息
     * 
     * @param id 墨尔本suburb主键
     * @return 结果
     */
    public int deleteMelbourneSuburbById(Long id);

    List<String> selectMelbourneSuburbListOnlyName();
}
