package com.dao;

import com.entity.DongmanshipinEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DongmanshipinVO;
import com.entity.view.DongmanshipinView;


/**
 * 动漫信息
 * 
 * @author 
 * @email 
 * @date 2030-04-18 23:59:58
 */
public interface DongmanshipinDao extends BaseMapper<DongmanshipinEntity> {
	
	List<DongmanshipinVO> selectListVO(@Param("ew") Wrapper<DongmanshipinEntity> wrapper);
	
	DongmanshipinVO selectVO(@Param("ew") Wrapper<DongmanshipinEntity> wrapper);
	
	List<DongmanshipinView> selectListView(@Param("ew") Wrapper<DongmanshipinEntity> wrapper);

	List<DongmanshipinView> selectListView(Pagination page,@Param("ew") Wrapper<DongmanshipinEntity> wrapper);

	
	DongmanshipinView selectView(@Param("ew") Wrapper<DongmanshipinEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DongmanshipinEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DongmanshipinEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DongmanshipinEntity> wrapper);



}
