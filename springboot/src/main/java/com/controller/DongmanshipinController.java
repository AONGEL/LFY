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

import com.entity.DongmanshipinEntity;
import com.entity.view.DongmanshipinView;

import com.service.DongmanshipinService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.EncryptUtil;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;
import com.service.YonghuService;
import com.entity.YonghuEntity;

/**
 * 动漫信息
 * 后端接口
 * @author 
 * @email 
 * @date 2030-04-18 23:59:58
 */
@RestController
@RequestMapping("/dongmanshipin")
public class DongmanshipinController {
    @Autowired
    private DongmanshipinService dongmanshipinService;

    @Autowired
    private StoreupService storeupService;

    @Autowired
    private YonghuService yonghuService;



    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DongmanshipinEntity dongmanshipin,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			Long userId = (Long)request.getSession().getAttribute("userId");
			YonghuEntity yonghu = yonghuService.selectById(userId);
			if(yonghu != null) {
				dongmanshipin.setXingming(yonghu.getXingming());
			}
		}
        EntityWrapper<DongmanshipinEntity> ew = new EntityWrapper<DongmanshipinEntity>();

		PageUtils page = dongmanshipinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dongmanshipin), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DongmanshipinEntity dongmanshipin, 
		HttpServletRequest request){
        EntityWrapper<DongmanshipinEntity> ew = new EntityWrapper<DongmanshipinEntity>();

		PageUtils page = dongmanshipinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dongmanshipin), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DongmanshipinEntity dongmanshipin){
       	EntityWrapper<DongmanshipinEntity> ew = new EntityWrapper<DongmanshipinEntity>();
      	ew.allEq(MPUtil.allEQMapPre( dongmanshipin, "dongmanshipin")); 
        return R.ok().put("data", dongmanshipinService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DongmanshipinEntity dongmanshipin){
        EntityWrapper< DongmanshipinEntity> ew = new EntityWrapper< DongmanshipinEntity>();
 		ew.allEq(MPUtil.allEQMapPre( dongmanshipin, "dongmanshipin")); 
		DongmanshipinView dongmanshipinView =  dongmanshipinService.selectView(ew);
		return R.ok("查询动漫信息成功").put("data", dongmanshipinView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DongmanshipinEntity dongmanshipin = dongmanshipinService.selectById(id);
		dongmanshipin.setClicktime(new Date());
		dongmanshipinService.updateById(dongmanshipin);
        dongmanshipin = dongmanshipinService.selectView(new EntityWrapper<DongmanshipinEntity>().eq("id", id));
        return R.ok().put("data", dongmanshipin);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DongmanshipinEntity dongmanshipin = dongmanshipinService.selectById(id);
		dongmanshipin.setClicktime(new Date());
		dongmanshipinService.updateById(dongmanshipin);
        dongmanshipin = dongmanshipinService.selectView(new EntityWrapper<DongmanshipinEntity>().eq("id", id));
        return R.ok().put("data", dongmanshipin);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DongmanshipinEntity dongmanshipin, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(dongmanshipin);
        dongmanshipinService.insert(dongmanshipin);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DongmanshipinEntity dongmanshipin, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(dongmanshipin);
        dongmanshipinService.insert(dongmanshipin);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DongmanshipinEntity dongmanshipin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dongmanshipin);
        dongmanshipinService.updateById(dongmanshipin);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        dongmanshipinService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	
	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DongmanshipinEntity dongmanshipin, HttpServletRequest request,String pre){
        EntityWrapper<DongmanshipinEntity> ew = new EntityWrapper<DongmanshipinEntity>();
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
		PageUtils page = dongmanshipinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dongmanshipin), params), params));
        return R.ok().put("data", page);
    }


    /**
     * 协同算法（按收藏推荐）
     */
    @RequestMapping("/autoSort2")
    public R autoSort2(@RequestParam Map<String, Object> params,DongmanshipinEntity dongmanshipin, HttpServletRequest request){
        String userId = request.getSession().getAttribute("userId").toString();
        String inteltypeColumn = "dongmanfenlei";
        List<StoreupEntity> storeups = storeupService.selectList(new EntityWrapper<StoreupEntity>().eq("type", 1).eq("userid", userId).eq("tablename", "dongmanshipin").orderBy("addtime", false));
        List<String> inteltypes = new ArrayList<String>();
        Integer limit = params.get("limit")==null?10:Integer.parseInt(params.get("limit").toString());
        List<DongmanshipinEntity> dongmanshipinList = new ArrayList<DongmanshipinEntity>();
        //去重
        if(storeups!=null && storeups.size()>0) {
            for(StoreupEntity s : storeups) {
                dongmanshipinList.addAll(dongmanshipinService.selectList(new EntityWrapper<DongmanshipinEntity>().eq(inteltypeColumn, s.getInteltype())));
            }
        }
        EntityWrapper<DongmanshipinEntity> ew = new EntityWrapper<DongmanshipinEntity>();
        params.put("sort", "id");
        params.put("order", "desc");
        PageUtils page = dongmanshipinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dongmanshipin), params), params));
        List<DongmanshipinEntity> pageList = (List<DongmanshipinEntity>)page.getList();
        if(dongmanshipinList.size()<limit) {
            int toAddNum = (limit-dongmanshipinList.size())<=pageList.size()?(limit-dongmanshipinList.size()):pageList.size();
            for(DongmanshipinEntity o1 : pageList) {
                boolean addFlag = true;
                for(DongmanshipinEntity o2 : dongmanshipinList) {
                    if(o1.getId().intValue()==o2.getId().intValue()) {
                        addFlag = false;
                        break;
                    }
                }
                if(addFlag) {
                    dongmanshipinList.add(o1);
                    if(--toAddNum==0) break;
                }
            }
        } else if(dongmanshipinList.size()>limit) {
            dongmanshipinList = dongmanshipinList.subList(0, limit);
        }
        page.setList(dongmanshipinList);
        return R.ok().put("data", page);
    }




    /**
     * （按值统计）
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}")
    public R value(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName,HttpServletRequest request) {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        EntityWrapper<DongmanshipinEntity> ew = new EntityWrapper<DongmanshipinEntity>();
        List<Map<String, Object>> result = dongmanshipinService.selectValue(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }

    /**
     * （按值统计(多)）
     */
    @RequestMapping("/valueMul/{xColumnName}")
    public R valueMul(@PathVariable("xColumnName") String xColumnName,@RequestParam String yColumnNameMul, HttpServletRequest request) {
        String[] yColumnNames = yColumnNameMul.split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        EntityWrapper<DongmanshipinEntity> ew = new EntityWrapper<DongmanshipinEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = dongmanshipinService.selectValue(params, ew);
            for(Map<String, Object> m : result) {
                for(String k : m.keySet()) {
                    if(m.get(k) instanceof Date) {
                        m.put(k, sdf.format((Date)m.get(k)));
                    }
                }
            }
            result2.add(result);
        }
        return R.ok().put("data", result2);
    }

    /**
     * （按值统计）时间统计类型
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}/{timeStatType}")
    public R valueDay(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType,HttpServletRequest request) {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("timeStatType", timeStatType);
        EntityWrapper<DongmanshipinEntity> ew = new EntityWrapper<DongmanshipinEntity>();
        List<Map<String, Object>> result = dongmanshipinService.selectTimeStatValue(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }

    /**
     * （按值统计）时间统计类型(多)
     */
    @RequestMapping("/valueMul/{xColumnName}/{timeStatType}")
    public R valueMulDay(@PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType,@RequestParam String yColumnNameMul,HttpServletRequest request) {
        String[] yColumnNames = yColumnNameMul.split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("timeStatType", timeStatType);
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        EntityWrapper<DongmanshipinEntity> ew = new EntityWrapper<DongmanshipinEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = dongmanshipinService.selectTimeStatValue(params, ew);
            for(Map<String, Object> m : result) {
                for(String k : m.keySet()) {
                    if(m.get(k) instanceof Date) {
                        m.put(k, sdf.format((Date)m.get(k)));
                    }
                }
            }
            result2.add(result);
        }
        return R.ok().put("data", result2);
    }

    /**
     * 分组统计
     */
    @RequestMapping("/group/{columnName}")
    public R group(@PathVariable("columnName") String columnName,HttpServletRequest request) {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("column", columnName);
        EntityWrapper<DongmanshipinEntity> ew = new EntityWrapper<DongmanshipinEntity>();
        List<Map<String, Object>> result = dongmanshipinService.selectGroup(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }




    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,DongmanshipinEntity dongmanshipin, HttpServletRequest request){
        EntityWrapper<DongmanshipinEntity> ew = new EntityWrapper<DongmanshipinEntity>();
        int count = dongmanshipinService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dongmanshipin), params), params));
        return R.ok().put("data", count);
    }



}
