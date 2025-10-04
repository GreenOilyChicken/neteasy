package com.neteasy.manager.service;

import java.util.List;
import com.neteasy.manager.domain.SydneySuburb;

/**
 * 悉尼suburbService接口
 * 
 * @author zyuge
 * @date 2025-09-18
 */
public interface ISydneySuburbService 
{
    /**
     * 查询悉尼suburb
     * 
     * @param id 悉尼suburb主键
     * @return 悉尼suburb
     */
    public SydneySuburb selectSydneySuburbById(Long id);

    /**
     * 查询悉尼suburb列表
     * 
     * @param sydneySuburb 悉尼suburb
     * @return 悉尼suburb集合
     */
    public List<SydneySuburb> selectSydneySuburbList(SydneySuburb sydneySuburb);

    /**
     * 新增悉尼suburb
     * 
     * @param sydneySuburb 悉尼suburb
     * @return 结果
     */
    public int insertSydneySuburb(SydneySuburb sydneySuburb);

    /**
     * 修改悉尼suburb
     * 
     * @param sydneySuburb 悉尼suburb
     * @return 结果
     */
    public int updateSydneySuburb(SydneySuburb sydneySuburb);

    /**
     * 批量删除悉尼suburb
     * 
     * @param ids 需要删除的悉尼suburb主键集合
     * @return 结果
     */
    public int deleteSydneySuburbByIds(Long[] ids);

    /**
     * 删除悉尼suburb信息
     * 
     * @param id 悉尼suburb主键
     * @return 结果
     */
    public int deleteSydneySuburbById(Long id);

    List<String> selectSydneySuburbListOnlyName();
}
