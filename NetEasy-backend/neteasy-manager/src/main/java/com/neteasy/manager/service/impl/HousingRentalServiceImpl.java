package com.neteasy.manager.service.impl;

import java.util.List;
import com.neteasy.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neteasy.manager.mapper.HousingRentalMapper;
import com.neteasy.manager.domain.HousingRental;
import com.neteasy.manager.service.IHousingRentalService;

/**
 * 房屋租赁Service业务层处理
 * 
 * @author zyuge
 * @date 2025-09-17
 */
@Service
public class HousingRentalServiceImpl implements IHousingRentalService 
{
    @Autowired
    private HousingRentalMapper housingRentalMapper;

    /**
     * 查询房屋租赁
     * 
     * @param id 房屋租赁主键
     * @return 房屋租赁
     */
    @Override
    public HousingRental selectHousingRentalById(Long id)
    {
        return housingRentalMapper.selectHousingRentalById(id);
    }

    /**
     * 查询房屋租赁列表
     * 
     * @param housingRental 房屋租赁
     * @return 房屋租赁
     */
    @Override
    public List<HousingRental> selectHousingRentalList(HousingRental housingRental)
    {
        return housingRentalMapper.selectHousingRentalList(housingRental);
    }

    /**
     * 新增房屋租赁
     * 
     * @param housingRental 房屋租赁
     * @return 结果
     */
    @Override
    public int insertHousingRental(HousingRental housingRental)
    {
        housingRental.setCreateTime(DateUtils.getNowDate());
        return housingRentalMapper.insertHousingRental(housingRental);
    }

    /**
     * 修改房屋租赁
     * 
     * @param housingRental 房屋租赁
     * @return 结果
     */
    @Override
    public int updateHousingRental(HousingRental housingRental)
    {
        return housingRentalMapper.updateHousingRental(housingRental);
    }

    /**
     * 批量删除房屋租赁
     * 
     * @param ids 需要删除的房屋租赁主键
     * @return 结果
     */
    @Override
    public int deleteHousingRentalByIds(Long[] ids)
    {
        return housingRentalMapper.deleteHousingRentalByIds(ids);
    }

    /**
     * 删除房屋租赁信息
     * 
     * @param id 房屋租赁主键
     * @return 结果
     */
    @Override
    public int deleteHousingRentalById(Long id)
    {
        return housingRentalMapper.deleteHousingRentalById(id);
    }
}
