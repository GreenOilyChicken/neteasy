package com.neteasy.manager.controller;

import com.neteasy.common.core.controller.BaseController;
import com.neteasy.common.core.domain.AjaxResult;
import com.neteasy.common.core.page.TableDataInfo;
import com.neteasy.common.core.page.TableSupport;
import com.neteasy.common.utils.DateUtils;
import com.neteasy.manager.domain.HousingRental;
import com.neteasy.manager.domain.vo.UserPostVo;
import com.neteasy.manager.service.IHousingRentalService;
import com.neteasy.manager.service.IServiceUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/manager/serviceUser")
public class ServiceUserController extends BaseController {

    @Autowired
    private IServiceUserService serviceUserService;

    @Autowired
    private IHousingRentalService housingRentalService;

    @GetMapping("/post/list")
    public TableDataInfo postList() {
        startPage();
        Long userId = getUserId();
        return getDataTable(serviceUserService.getPostsByUserId(userId));
    }

    @PutMapping("/post/online/{serviceType}/{id}")
    public AjaxResult online(@PathVariable String serviceType, @PathVariable Long id) {
        if(serviceType.equals("房屋租赁")){
            HousingRental housingRental = housingRentalService.selectHousingRentalById(id);
            housingRental.setStatus(1);
            housingRentalService.updateHousingRental(housingRental);
        }
        return success();
    }

    @PutMapping("/post/offline/{serviceType}/{id}")
    public AjaxResult offline(@PathVariable String serviceType, @PathVariable Long id) {
        if(serviceType.equals("房屋租赁")){
            HousingRental housingRental = housingRentalService.selectHousingRentalById(id);
            housingRental.setStatus(0);
            int a = housingRentalService.updateHousingRental(housingRental);
        }
        return success();
    }

    @PutMapping("/post/top/{serviceType}/{id}")
    public AjaxResult top(@PathVariable String serviceType, @PathVariable Long id) {
        if(serviceType.equals("房屋租赁")){
            HousingRental housingRental = housingRentalService.selectHousingRentalById(id);
            housingRental.setUpdateTime(DateUtils.getNowDate());
            housingRentalService.updateHousingRental(housingRental);
        }
        return success();
    }
}
