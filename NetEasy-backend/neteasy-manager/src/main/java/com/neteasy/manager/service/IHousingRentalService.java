package com.neteasy.manager.service;

import java.util.List;
import com.neteasy.manager.domain.HousingRental;

/**
 * 房屋租赁Service接口
 * 
 * @author zyuge
 * @date 2025-09-17
 */
public interface IHousingRentalService 
{
    /**
     * 查询房屋租赁
     * 
     * @param id 房屋租赁主键
     * @return 房屋租赁
     */
    public HousingRental selectHousingRentalById(Long id);

    /**
     * 查询房屋租赁列表
     * 
     * @param housingRental 房屋租赁
     * @return 房屋租赁集合
     */
    public List<HousingRental> selectHousingRentalList(HousingRental housingRental);

    /**
     * 新增房屋租赁
     * 
     * @param housingRental 房屋租赁
     * @return 结果
     */
    public int insertHousingRental(HousingRental housingRental);

    /**
     * 修改房屋租赁
     * 
     * @param housingRental 房屋租赁
     * @return 结果
     */
    public int updateHousingRental(HousingRental housingRental);

    /**
     * 批量删除房屋租赁
     * 
     * @param ids 需要删除的房屋租赁主键集合
     * @return 结果
     */
    public int deleteHousingRentalByIds(Long[] ids);

    /**
     * 删除房屋租赁信息
     * 
     * @param id 房屋租赁主键
     * @return 结果
     */
    public int deleteHousingRentalById(Long id);
}
