package com.neteasy.manager.service.impl;

import java.util.List;
import com.neteasy.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neteasy.manager.mapper.SydneySuburbMapper;
import com.neteasy.manager.domain.SydneySuburb;
import com.neteasy.manager.service.ISydneySuburbService;

/**
 * 悉尼suburbService业务层处理
 * 
 * @author zyuge
 * @date 2025-09-18
 */
@Service
public class SydneySuburbServiceImpl implements ISydneySuburbService 
{
    @Autowired
    private SydneySuburbMapper sydneySuburbMapper;

    /**
     * 查询悉尼suburb
     * 
     * @param id 悉尼suburb主键
     * @return 悉尼suburb
     */
    @Override
    public SydneySuburb selectSydneySuburbById(Long id)
    {
        return sydneySuburbMapper.selectSydneySuburbById(id);
    }

    /**
     * 查询悉尼suburb列表
     * 
     * @param sydneySuburb 悉尼suburb
     * @return 悉尼suburb
     */
    @Override
    public List<SydneySuburb> selectSydneySuburbList(SydneySuburb sydneySuburb)
    {
        return sydneySuburbMapper.selectSydneySuburbList(sydneySuburb);
    }

    /**
     * 新增悉尼suburb
     * 
     * @param sydneySuburb 悉尼suburb
     * @return 结果
     */
    @Override
    public int insertSydneySuburb(SydneySuburb sydneySuburb)
    {
        sydneySuburb.setCreateTime(DateUtils.getNowDate());
        return sydneySuburbMapper.insertSydneySuburb(sydneySuburb);
    }

    /**
     * 修改悉尼suburb
     * 
     * @param sydneySuburb 悉尼suburb
     * @return 结果
     */
    @Override
    public int updateSydneySuburb(SydneySuburb sydneySuburb)
    {
        sydneySuburb.setUpdateTime(DateUtils.getNowDate());
        return sydneySuburbMapper.updateSydneySuburb(sydneySuburb);
    }

    /**
     * 批量删除悉尼suburb
     * 
     * @param ids 需要删除的悉尼suburb主键
     * @return 结果
     */
    @Override
    public int deleteSydneySuburbByIds(Long[] ids)
    {
        return sydneySuburbMapper.deleteSydneySuburbByIds(ids);
    }

    /**
     * 删除悉尼suburb信息
     * 
     * @param id 悉尼suburb主键
     * @return 结果
     */
    @Override
    public int deleteSydneySuburbById(Long id)
    {
        return sydneySuburbMapper.deleteSydneySuburbById(id);
    }

    @Override
    public List<String> selectSydneySuburbListOnlyName() {
        return sydneySuburbMapper.selectSydneySuburbListOnlyName();
    }
}
