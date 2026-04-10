package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 会员卡
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2030-04-18 23:59:58
 */
@TableName("huiyuanka")
public class HuiyuankaEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public HuiyuankaEntity() {
		
	}
	
	public HuiyuankaEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
    private Long id;
	/**
	 * 会员卡编号
	 */
					
	private String huiyuankabianhao;
	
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
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：会员卡编号
	 */
	public void setHuiyuankabianhao(String huiyuankabianhao) {
		this.huiyuankabianhao = huiyuankabianhao;
	}
	/**
	 * 获取：会员卡编号
	 */
	public String getHuiyuankabianhao() {
		return huiyuankabianhao;
	}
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
