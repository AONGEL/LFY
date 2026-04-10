package com.entity.view;

import com.entity.DiscussdongmanshipinEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 动漫信息评论表
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2030-04-18 23:59:59
 */
@TableName("discussdongmanshipin")
public class DiscussdongmanshipinView  extends DiscussdongmanshipinEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussdongmanshipinView(){
	}
 
 	public DiscussdongmanshipinView(DiscussdongmanshipinEntity discussdongmanshipinEntity){
 	try {
			BeanUtils.copyProperties(this, discussdongmanshipinEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
