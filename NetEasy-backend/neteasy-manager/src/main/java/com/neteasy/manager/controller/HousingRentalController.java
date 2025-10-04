package com.neteasy.manager.controller;

import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSON;
import com.neteasy.common.annotation.Anonymous;
import com.neteasy.common.core.domain.entity.SysUser;
import com.neteasy.common.utils.DateUtils;
import com.neteasy.manager.domain.vo.HousingRentalDetailVo;
import com.neteasy.manager.domain.vo.HousingRentalVo;
import com.neteasy.system.service.ISysUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.neteasy.common.annotation.Log;
import com.neteasy.common.core.controller.BaseController;
import com.neteasy.common.core.domain.AjaxResult;
import com.neteasy.common.enums.BusinessType;
import com.neteasy.manager.domain.HousingRental;
import com.neteasy.manager.service.IHousingRentalService;
import com.neteasy.common.utils.poi.ExcelUtil;
import com.neteasy.common.core.page.TableDataInfo;

/**
 * 房屋租赁Controller
 * 
 * @author zyuge
 * @date 2025-09-17
 */
@RestController
@RequestMapping("/manager/housingRental")
@Slf4j
public class HousingRentalController extends BaseController
{
    @Autowired
    private IHousingRentalService housingRentalService;

    @Autowired
    private ISysUserService userService;

    @Autowired
    private com.neteasy.manager.mapper.ServiceCommentMapper serviceCommentMapper;

    @Anonymous
    @GetMapping("/front/list")
    public TableDataInfo listWithFrontend(HousingRental h)
    {
        startPage();
        h.setStatus(1);
        List<HousingRental> list = housingRentalService.selectHousingRentalList(h);

        // 转换为 List<HousingRentalVo>
        List<HousingRentalVo> voList = list.stream().map(housingRental -> {
            HousingRentalVo vo = new HousingRentalVo();

            // 将 HousingRental 的属性复制到 HousingRentalVo
            BeanUtils.copyProperties(housingRental, vo);

            // 处理createByName
            vo.setCreateByName(userService.selectUserById(Long.parseLong(housingRental.getCreateBy())).getNickName());

            // 处理 banner 字段，提取第一个链接作为 cover
            String cover = "";
            String bannerJson = housingRental.getBanner();
            if (bannerJson != null && !bannerJson.trim().isEmpty()) {
                try {
                    // 将 JSON 字符串解析为 List<String>
                    List<String> bannerList = JSON.parseArray(bannerJson, String.class);
                    if (bannerList != null && !bannerList.isEmpty()) {
                        cover = bannerList.get(0); // 取第一个图片链接
                    }
                } catch (Exception e) {
                     log.warn("解析 banner JSON 失败: {}", bannerJson, e);
                }
            }
            vo.setCover(cover); // 设置 cover

            return vo;
        }).collect(Collectors.toList());

        return getDataTable(voList);
    }

    @Anonymous
    @GetMapping("/front/detail/{id}")
    public AjaxResult detail(@PathVariable Long id) {
        HousingRental housingRental = housingRentalService.selectHousingRentalById(id);

        HousingRentalDetailVo vo = new HousingRentalDetailVo();
        BeanUtils.copyProperties(housingRental, vo);

        SysUser user = userService.selectUserById(Long.parseLong(housingRental.getCreateBy()));

        vo.setCreateByName(user.getNickName());
        vo.setUserAvatar(user.getAvatar());
        vo.setRegisterTime(user.getCreateTime());
        vo.setPhoneNumber("******" + vo.getPhoneNumber().substring(6));

        // 查询评论数量
        Integer commentCount = serviceCommentMapper.selectCommentCountByPost(id, "房屋租赁");
        vo.setCommentCount(commentCount != null ? commentCount.longValue() : 0L);

        return success(vo);
    }

    @Anonymous
    @PostMapping("/show-phone/{id}")
    public AjaxResult showPhone(@PathVariable Long id){
        HousingRental housingRental = housingRentalService.selectHousingRentalById(id);
        return success().put("data", housingRental.getPhoneNumber());
    }

    @Anonymous
    @PostMapping("/front/view/{id}")
    public AjaxResult view(@PathVariable Long id) {
        HousingRental housingRental = housingRentalService.selectHousingRentalById(id);
        if(housingRental == null) return error("数据不存在");
        housingRental.setViewCount(housingRental.getViewCount() + 1);
        housingRentalService.updateHousingRental(housingRental);
        return success().put("data", housingRental.getViewCount());
    }

    @PostMapping ("/add")
    public AjaxResult addWithFrontend(@Validated @RequestBody HousingRental housingRental){
        housingRental.setCreateBy(String.valueOf(getUserId()));
        return  toAjax(housingRentalService.insertHousingRental(housingRental));
    }

    /**
     * 查询房屋租赁列表
     */
    @PreAuthorize("@ss.hasPermi('manager:housingRental:list')")
    @GetMapping("/list")
    public TableDataInfo list(HousingRental housingRental)
    {
        startPage();
        List<HousingRental> list = housingRentalService.selectHousingRentalList(housingRental);
        return getDataTable(list);
    }

    /**
     * 导出房屋租赁列表
     */
    @PreAuthorize("@ss.hasPermi('manager:housingRental:export')")
    @Log(title = "房屋租赁", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HousingRental housingRental)
    {
        List<HousingRental> list = housingRentalService.selectHousingRentalList(housingRental);
        ExcelUtil<HousingRental> util = new ExcelUtil<HousingRental>(HousingRental.class);
        util.exportExcel(response, list, "房屋租赁数据");
    }

    /**
     * 获取房屋租赁详细信息
     */
    @PreAuthorize("@ss.hasPermi('manager:housingRental:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(housingRentalService.selectHousingRentalById(id));
    }

    /**
     * 新增房屋租赁
     */
    @PreAuthorize("@ss.hasPermi('manager:housingRental:add')")
    @Log(title = "房屋租赁", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HousingRental housingRental)
    {
        housingRental.setCreateBy(String.valueOf(getUserId()));
        return toAjax(housingRentalService.insertHousingRental(housingRental));
    }

    /**
     * 修改房屋租赁
     */
    @PreAuthorize("@ss.hasPermi('manager:housingRental:edit')")
    @Log(title = "房屋租赁", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HousingRental housingRental)
    {
        housingRental.setUpdateTime(DateUtils.getNowDate());
        return toAjax(housingRentalService.updateHousingRental(housingRental));
    }

    /**
     * 删除房屋租赁
     */
    @PreAuthorize("@ss.hasPermi('manager:housingRental:remove')")
    @Log(title = "房屋租赁", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(housingRentalService.deleteHousingRentalByIds(ids));
    }
}
