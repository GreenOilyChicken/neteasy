package com.neteasy.manager.service.impl;

import java.util.List;
import com.neteasy.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neteasy.manager.mapper.MelbourneSuburbMapper;
import com.neteasy.manager.domain.MelbourneSuburb;
import com.neteasy.manager.service.IMelbourneSuburbService;

/**
 * 墨尔本suburbService业务层处理
 * 
 * @author zyuge
 * @date 2025-09-18
 */
@Service
public class MelbourneSuburbServiceImpl implements IMelbourneSuburbService 
{
    @Autowired
    private MelbourneSuburbMapper melbourneSuburbMapper;

    /**
     * 查询墨尔本suburb
     * 
     * @param id 墨尔本suburb主键
     * @return 墨尔本suburb
     */
    @Override
    public MelbourneSuburb selectMelbourneSuburbById(Long id)
    {
        return melbourneSuburbMapper.selectMelbourneSuburbById(id);
    }

    /**
     * 查询墨尔本suburb列表
     * 
     * @param melbourneSuburb 墨尔本suburb
     * @return 墨尔本suburb
     */
    @Override
    public List<MelbourneSuburb> selectMelbourneSuburbList(MelbourneSuburb melbourneSuburb)
    {
        return melbourneSuburbMapper.selectMelbourneSuburbList(melbourneSuburb);
    }

    /**
     * 新增墨尔本suburb
     * 
     * @param melbourneSuburb 墨尔本suburb
     * @return 结果
     */
    @Override
    public int insertMelbourneSuburb(MelbourneSuburb melbourneSuburb)
    {
        melbourneSuburb.setCreateTime(DateUtils.getNowDate());
        return melbourneSuburbMapper.insertMelbourneSuburb(melbourneSuburb);
    }

    /**
     * 修改墨尔本suburb
     * 
     * @param melbourneSuburb 墨尔本suburb
     * @return 结果
     */
    @Override
    public int updateMelbourneSuburb(MelbourneSuburb melbourneSuburb)
    {
        melbourneSuburb.setUpdateTime(DateUtils.getNowDate());
        return melbourneSuburbMapper.updateMelbourneSuburb(melbourneSuburb);
    }

    /**
     * 批量删除墨尔本suburb
     * 
     * @param ids 需要删除的墨尔本suburb主键
     * @return 结果
     */
    @Override
    public int deleteMelbourneSuburbByIds(Long[] ids)
    {
        return melbourneSuburbMapper.deleteMelbourneSuburbByIds(ids);
    }

    /**
     * 删除墨尔本suburb信息
     * 
     * @param id 墨尔本suburb主键
     * @return 结果
     */
    @Override
    public int deleteMelbourneSuburbById(Long id)
    {
        return melbourneSuburbMapper.deleteMelbourneSuburbById(id);
    }

    @Override
    public List<String> selectMelbourneSuburbListOnlyName() {
        return melbourneSuburbMapper.selectMelbourneSuburbListOnlyName();
    }
}
