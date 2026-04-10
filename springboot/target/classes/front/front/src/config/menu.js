const menu = {
    list() {
        return [{
            "backMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-phone",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "用户",
                    "menuJump": "列表",
                    "tableName": "yonghu"
                }], "menu": "用户管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-brand",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "商品信息",
                    "menuJump": "列表",
                    "tableName": "shangpinxinxi"
                }], "menu": "商品信息管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "支付"],
                    "appFrontIcon": "cuIcon-link",
                    "buttons": ["查看", "修改", "删除"],
                    "menu": "充值记录",
                    "menuJump": "列表",
                    "tableName": "chongzhijilu"
                }], "menu": "充值记录管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "购买"],
                    "appFrontIcon": "cuIcon-discover",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "会员卡",
                    "menuJump": "列表",
                    "tableName": "huiyuanka"
                }], "menu": "会员卡管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "会员类型统计", "会员金额统计", "首页总数", "首页统计"],
                    "appFrontIcon": "cuIcon-addressbook",
                    "buttons": ["查看", "修改", "删除", "首页总数", "首页统计"],
                    "menu": "会员购买",
                    "menuJump": "列表",
                    "tableName": "huiyuangoumai"
                }], "menu": "会员购买管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-explore",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "标签",
                    "menuJump": "列表",
                    "tableName": "biaoqian"
                }], "menu": "标签管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-cardboard",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "动漫分类",
                    "menuJump": "列表",
                    "tableName": "dongmanfenlei"
                }], "menu": "动漫分类管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "动漫分类统计", "动漫标签统计", "作者统计", "查看评论", "首页总数", "首页统计"],
                    "appFrontIcon": "cuIcon-skin",
                    "buttons": ["查看", "修改", "删除", "查看评论", "首页总数", "首页统计"],
                    "menu": "动漫信息",
                    "menuJump": "列表",
                    "tableName": "dongmanshipin"
                }], "menu": "动漫信息管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-group",
                    "buttons": ["查看", "删除"],
                    "menu": "交流论坛",
                    "tableName": "forum"
                }], "menu": "交流论坛"
            }, {
                "child": [{
                    "allButtons": ["查看", "修改", "回复", "删除"],
                    "appFrontIcon": "cuIcon-message",
                    "buttons": ["查看", "回复", "删除"],
                    "menu": "留言反馈",
                    "tableName": "messages"
                }], "menu": "留言反馈"
            }, {
                "child": [{
                    "allButtons": ["查看", "修改"],
                    "appFrontIcon": "cuIcon-circle",
                    "buttons": ["查看", "修改"],
                    "menu": "关于我们",
                    "tableName": "aboutus"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["查看", "修改"],
                    "menu": "轮播图管理",
                    "tableName": "config"
                }, {
                    "allButtons": ["查看", "修改"],
                    "appFrontIcon": "cuIcon-pay",
                    "buttons": ["查看", "修改"],
                    "menu": "系统简介",
                    "tableName": "systemintro"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "appFrontIcon": "cuIcon-news",
                    "buttons": ["新增", "查看", "修改", "删除", "查看评论"],
                    "menu": "公告资讯",
                    "tableName": "news"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-copy",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "友情链接",
                    "tableName": "friendlink"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-news",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "公告资讯分类",
                    "tableName": "newstype"
                }], "menu": "系统管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额", "确认收货", "物流"],
                    "appFrontIcon": "cuIcon-pay",
                    "buttons": ["查看", "删除", "物流"],
                    "menu": "已发货订单",
                    "tableName": "orders/已发货"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额"],
                    "appFrontIcon": "cuIcon-pic",
                    "buttons": ["查看", "删除"],
                    "menu": "未支付订单",
                    "tableName": "orders/未支付"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额", "发货", "物流", "核销"],
                    "appFrontIcon": "cuIcon-shop",
                    "buttons": ["查看", "删除", "发货"],
                    "menu": "已支付订单",
                    "tableName": "orders/已支付"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额", "物流", "退货审核"],
                    "appFrontIcon": "cuIcon-send",
                    "buttons": ["查看", "删除", "日销量", "月销量", "品销量", "类销量", "日销额", "月销额", "退货审核"],
                    "menu": "已完成订单",
                    "tableName": "orders/已完成"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额"],
                    "appFrontIcon": "cuIcon-link",
                    "buttons": ["查看", "删除"],
                    "menu": "已取消订单",
                    "tableName": "orders/已取消"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除", "导出", "日销量", "月销量", "年销量", "品销量", "类销量", "日销额", "月销额", "年销额", "品销额", "类销额", "物流"],
                    "appFrontIcon": "cuIcon-vip",
                    "buttons": ["查看", "删除"],
                    "menu": "已退款订单",
                    "tableName": "orders/已退款"
                }], "menu": "订单管理"
            }],
            "frontMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-brand",
                    "buttons": ["查看"],
                    "menu": "商品信息列表",
                    "menuJump": "列表",
                    "tableName": "shangpinxinxi"
                }], "menu": "商品信息模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "购买"],
                    "appFrontIcon": "cuIcon-present",
                    "buttons": ["查看", "购买"],
                    "menu": "会员卡列表",
                    "menuJump": "列表",
                    "tableName": "huiyuanka"
                }], "menu": "会员卡模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "动漫分类统计", "动漫标签统计", "作者统计", "查看评论", "首页总数", "首页统计"],
                    "appFrontIcon": "cuIcon-vip",
                    "buttons": ["查看"],
                    "menu": "动漫信息列表",
                    "menuJump": "列表",
                    "tableName": "dongmanshipin"
                }], "menu": "动漫信息模块"
            }],
            "hasBackLogin": "是",
            "hasBackRegister": "否",
            "hasFrontLogin": "否",
            "hasFrontRegister": "否",
            "roleName": "管理员",
            "tableName": "users"
        }, {
            "backMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "支付"],
                    "appFrontIcon": "cuIcon-link",
                    "buttons": ["新增", "查看", "支付"],
                    "menu": "充值记录",
                    "menuJump": "列表",
                    "tableName": "chongzhijilu"
                }], "menu": "充值记录管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "会员类型统计", "会员金额统计", "首页总数", "首页统计"],
                    "appFrontIcon": "cuIcon-addressbook",
                    "buttons": ["查看"],
                    "menu": "会员购买",
                    "menuJump": "列表",
                    "tableName": "huiyuangoumai"
                }], "menu": "会员购买管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "动漫分类统计", "动漫标签统计", "作者统计", "查看评论", "首页总数", "首页统计"],
                    "appFrontIcon": "cuIcon-skin",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "动漫信息",
                    "menuJump": "列表",
                    "tableName": "dongmanshipin"
                }], "menu": "动漫信息管理"
            }],
            "frontMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-brand",
                    "buttons": ["查看"],
                    "menu": "商品信息列表",
                    "menuJump": "列表",
                    "tableName": "shangpinxinxi"
                }], "menu": "商品信息模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "购买"],
                    "appFrontIcon": "cuIcon-present",
                    "buttons": ["查看", "购买"],
                    "menu": "会员卡列表",
                    "menuJump": "列表",
                    "tableName": "huiyuanka"
                }], "menu": "会员卡模块"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "动漫分类统计", "动漫标签统计", "作者统计", "查看评论", "首页总数", "首页统计"],
                    "appFrontIcon": "cuIcon-vip",
                    "buttons": ["查看"],
                    "menu": "动漫信息列表",
                    "menuJump": "列表",
                    "tableName": "dongmanshipin"
                }], "menu": "动漫信息模块"
            }],
            "hasBackLogin": "否",
            "hasBackRegister": "否",
            "hasFrontLogin": "是",
            "hasFrontRegister": "是",
            "roleName": "用户",
            "tableName": "yonghu"
        }]
    }
}
export default menu;
