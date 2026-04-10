package com.entity.model;

import com.entity.DongmanshipinEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 动漫信息
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2030-04-18 23:59:58
 */
public class DongmanshipinModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 动漫分类
	 */
	
	private String dongmanfenlei;
		
	/**
	 * 标签
	 */
	
	private String biaoqian;
		
	/**
	 * 动漫图片
	 */
	
	private String dongmantupian;
		
	/**
	 * 动漫信息
	 */
	
	private String dongmanshipin;
		
	/**
	 * 作者
	 */
	
	private String xingming;
		
	/**
	 * 上架日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date shangjiariqi;
		
	/**
	 * 动漫简介
	 */
	
	private String dongmanjianjie;
		
	/**
	 * 最近点击时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date clicktime;
		
	/**
	 * 评论数
	 */
	
	private Integer discussnum;
		
	/**
	 * 收藏数
	 */
	
	private Integer storeupnum;
				
	
	/**
	 * 设置：动漫分类
	 */
	 
	public void setDongmanfenlei(String dongmanfenlei) {
		this.dongmanfenlei = dongmanfenlei;
	}
	
	/**
	 * 获取：动漫分类
	 */
	public String getDongmanfenlei() {
		return dongmanfenlei;
	}
				
	
	/**
	 * 设置：标签
	 */
	 
	public void setBiaoqian(String biaoqian) {
		this.biaoqian = biaoqian;
	}
	
	/**
	 * 获取：标签
	 */
	public String getBiaoqian() {
		return biaoqian;
	}
				
	
	/**
	 * 设置：动漫图片
	 */
	 
	public void setDongmantupian(String dongmantupian) {
		this.dongmantupian = dongmantupian;
	}
	
	/**
	 * 获取：动漫图片
	 */
	public String getDongmantupian() {
		return dongmantupian;
	}
				
	
	/**
	 * 设置：动漫信息
	 */
	 
	public void setDongmanshipin(String dongmanshipin) {
		this.dongmanshipin = dongmanshipin;
	}
	
	/**
	 * 获取：动漫信息
	 */
	public String getDongmanshipin() {
		return dongmanshipin;
	}
				
	
	/**
	 * 设置：作者
	 */
	 
	public void setXingming(String xingming) {
		this.xingming = xingming;
	}
	
	/**
	 * 获取：作者
	 */
	public String getXingming() {
		return xingming;
	}
				
	
	/**
	 * 设置：上架日期
	 */
	 
	public void setShangjiariqi(Date shangjiariqi) {
		this.shangjiariqi = shangjiariqi;
	}
	
	/**
	 * 获取：上架日期
	 */
	public Date getShangjiariqi() {
		return shangjiariqi;
	}
				
	
	/**
	 * 设置：动漫简介
	 */
	 
	public void setDongmanjianjie(String dongmanjianjie) {
		this.dongmanjianjie = dongmanjianjie;
	}
	
	/**
	 * 获取：动漫简介
	 */
	public String getDongmanjianjie() {
		return dongmanjianjie;
	}
				
	
	/**
	 * 设置：最近点击时间
	 */
	 
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}
				
	
	/**
	 * 设置：评论数
	 */
	 
	public void setDiscussnum(Integer discussnum) {
		this.discussnum = discussnum;
	}
	
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussnum() {
		return discussnum;
	}
				
	
	/**
	 * 设置：收藏数
	 */
	 
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}
			
}
