package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.DiscussdongmanshipinEntity;
import com.entity.view.DiscussdongmanshipinView;

import com.service.DiscussdongmanshipinService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.EncryptUtil;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 动漫信息评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2030-04-18 23:59:59
 */
@RestController
@RequestMapping("/discussdongmanshipin")
public class DiscussdongmanshipinController {
    @Autowired
    private DiscussdongmanshipinService discussdongmanshipinService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussdongmanshipinEntity discussdongmanshipin,
		HttpServletRequest request){
        EntityWrapper<DiscussdongmanshipinEntity> ew = new EntityWrapper<DiscussdongmanshipinEntity>();

		PageUtils page = discussdongmanshipinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussdongmanshipin), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DiscussdongmanshipinEntity discussdongmanshipin, 
		HttpServletRequest request){
        EntityWrapper<DiscussdongmanshipinEntity> ew = new EntityWrapper<DiscussdongmanshipinEntity>();

		PageUtils page = discussdongmanshipinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussdongmanshipin), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussdongmanshipinEntity discussdongmanshipin){
       	EntityWrapper<DiscussdongmanshipinEntity> ew = new EntityWrapper<DiscussdongmanshipinEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussdongmanshipin, "discussdongmanshipin")); 
        return R.ok().put("data", discussdongmanshipinService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussdongmanshipinEntity discussdongmanshipin){
        EntityWrapper< DiscussdongmanshipinEntity> ew = new EntityWrapper< DiscussdongmanshipinEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussdongmanshipin, "discussdongmanshipin")); 
		DiscussdongmanshipinView discussdongmanshipinView =  discussdongmanshipinService.selectView(ew);
		return R.ok("查询动漫信息评论表成功").put("data", discussdongmanshipinView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussdongmanshipinEntity discussdongmanshipin = discussdongmanshipinService.selectById(id);
        return R.ok().put("data", discussdongmanshipin);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussdongmanshipinEntity discussdongmanshipin = discussdongmanshipinService.selectById(id);
        return R.ok().put("data", discussdongmanshipin);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscussdongmanshipinEntity discussdongmanshipin, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discussdongmanshipin);
        discussdongmanshipinService.insert(discussdongmanshipin);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscussdongmanshipinEntity discussdongmanshipin, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discussdongmanshipin);
        discussdongmanshipinService.insert(discussdongmanshipin);
        return R.ok();
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscussdongmanshipinEntity discussdongmanshipin = discussdongmanshipinService.selectOne(new EntityWrapper<DiscussdongmanshipinEntity>().eq("", username));
        return R.ok().put("data", discussdongmanshipin);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussdongmanshipinEntity discussdongmanshipin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussdongmanshipin);
        discussdongmanshipinService.updateById(discussdongmanshipin);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discussdongmanshipinService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	
	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscussdongmanshipinEntity discussdongmanshipin, HttpServletRequest request,String pre){
        EntityWrapper<DiscussdongmanshipinEntity> ew = new EntityWrapper<DiscussdongmanshipinEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");
		PageUtils page = discussdongmanshipinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussdongmanshipin), params), params));
        return R.ok().put("data", page);
    }










}
