package com.entity.model;

import com.entity.HuiyuankaEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 会员卡
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2030-04-18 23:59:58
 */
public class HuiyuankaModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 会员卡名
	 */
	
	private String huiyuankaming;
		
	/**
	 * 图片
	 */
	
	private String tupian;
		
	/**
	 * 卡型
	 */
	
	private String kaxing;
		
	/**
	 * 价格
	 */
	
	private Double yue;
		
	/**
	 * 有效期
	 */
	
	private String youxiaoqi;
		
	/**
	 * 会员功能
	 */
	
	private String huiyuangongneng;
				
	
	/**
	 * 设置：会员卡名
	 */
	 
	public void setHuiyuankaming(String huiyuankaming) {
		this.huiyuankaming = huiyuankaming;
	}
	
	/**
	 * 获取：会员卡名
	 */
	public String getHuiyuankaming() {
		return huiyuankaming;
	}
				
	
	/**
	 * 设置：图片
	 */
	 
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
	}
				
	
	/**
	 * 设置：卡型
	 */
	 
	public void setKaxing(String kaxing) {
		this.kaxing = kaxing;
	}
	
	/**
	 * 获取：卡型
	 */
	public String getKaxing() {
		return kaxing;
	}
				
	
	/**
	 * 设置：价格
	 */
	 
	public void setYue(Double yue) {
		this.yue = yue;
	}
	
	/**
	 * 获取：价格
	 */
	public Double getYue() {
		return yue;
	}
				
	
	/**
	 * 设置：有效期
	 */
	 
	public void setYouxiaoqi(String youxiaoqi) {
		this.youxiaoqi = youxiaoqi;
	}
	
	/**
	 * 获取：有效期
	 */
	public String getYouxiaoqi() {
		return youxiaoqi;
	}
				
	
	/**
	 * 设置：会员功能
	 */
	 
	public void setHuiyuangongneng(String huiyuangongneng) {
		this.huiyuangongneng = huiyuangongneng;
	}
	
	/**
	 * 获取：会员功能
	 */
	public String getHuiyuangongneng() {
		return huiyuangongneng;
	}
			
}
