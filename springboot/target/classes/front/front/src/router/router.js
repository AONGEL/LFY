import VueRouter from 'vue-router'

//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Messages from '../pages/messages/list'
import Forum from '../pages/forum/list'
import ForumAdd from '../pages/forum/add'
import ForumDetail from '../pages/forum/detail'
import MyForumList from '../pages/forum/myForumList'
import Storeup from '../pages/storeup/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import payList from '../pages/pay'
import AddrList from '../pages/shop-address/list'
import AddrAdd from '../pages/shop-address/addOrUpdate'
import Order from '../pages/shop-order/list'
import OrderConfirm from '../pages/shop-order/confirm'
import Cart from '../pages/shop-cart/list'

import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import chongzhijiluList from '../pages/chongzhijilu/list'
import chongzhijiluDetail from '../pages/chongzhijilu/detail'
import chongzhijiluAdd from '../pages/chongzhijilu/add'
import huiyuankaList from '../pages/huiyuanka/list'
import huiyuankaDetail from '../pages/huiyuanka/detail'
import huiyuankaAdd from '../pages/huiyuanka/add'
import huiyuangoumaiList from '../pages/huiyuangoumai/list'
import huiyuangoumaiDetail from '../pages/huiyuangoumai/detail'
import huiyuangoumaiAdd from '../pages/huiyuangoumai/add'
import biaoqianList from '../pages/biaoqian/list'
import biaoqianDetail from '../pages/biaoqian/detail'
import biaoqianAdd from '../pages/biaoqian/add'
import dongmanfenleiList from '../pages/dongmanfenlei/list'
import dongmanfenleiDetail from '../pages/dongmanfenlei/detail'
import dongmanfenleiAdd from '../pages/dongmanfenlei/add'
import dongmanshipinList from '../pages/dongmanshipin/list'
import dongmanshipinDetail from '../pages/dongmanshipin/detail'
import dongmanshipinAdd from '../pages/dongmanshipin/add'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'
import aboutusList from '../pages/aboutus/list'
import aboutusDetail from '../pages/aboutus/detail'
import aboutusAdd from '../pages/aboutus/add'
import systemintroList from '../pages/systemintro/list'
import systemintroDetail from '../pages/systemintro/detail'
import systemintroAdd from '../pages/systemintro/add'
import friendlinkList from '../pages/friendlink/list'
import friendlinkDetail from '../pages/friendlink/detail'
import friendlinkAdd from '../pages/friendlink/add'
import discussdongmanshipinList from '../pages/discussdongmanshipin/list'
import discussdongmanshipinDetail from '../pages/discussdongmanshipin/detail'
import discussdongmanshipinAdd from '../pages/discussdongmanshipin/add'
import discussnewsList from '../pages/discussnews/list'
import discussnewsDetail from '../pages/discussnews/detail'
import discussnewsAdd from '../pages/discussnews/add'
import shangpinxinxiList from '../pages/shangpinxinxi/list'
import shangpinxinxiDetail from '../pages/shangpinxinxi/detail'
import shangpinxinxiAdd from '../pages/shangpinxinxi/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'messages',
					component: Messages
				},
				{
					path: 'forum',
					component: Forum
				},
				{
					path: 'forumAdd',
					component: ForumAdd
				},
				{
					path: 'forumDetail',
					component: ForumDetail
				},
				{
					path: 'myForumList',
					component: MyForumList
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'yonghu',
					component: yonghuList
				},
				{
					path: 'yonghuDetail',
					component: yonghuDetail
				},
				{
					path: 'yonghuAdd',
					component: yonghuAdd
				},
				{
					path: 'chongzhijilu',
					component: chongzhijiluList
				},
				{
					path: 'chongzhijiluDetail',
					component: chongzhijiluDetail
				},
				{
					path: 'chongzhijiluAdd',
					component: chongzhijiluAdd
				},
				{
					path: 'huiyuanka',
					component: huiyuankaList
				},
				{
					path: 'huiyuankaDetail',
					component: huiyuankaDetail
				},
				{
					path: 'huiyuankaAdd',
					component: huiyuankaAdd
				},
				{
					path: 'huiyuangoumai',
					component: huiyuangoumaiList
				},
				{
					path: 'huiyuangoumaiDetail',
					component: huiyuangoumaiDetail
				},
				{
					path: 'huiyuangoumaiAdd',
					component: huiyuangoumaiAdd
				},
				{
					path: 'biaoqian',
					component: biaoqianList
				},
				{
					path: 'biaoqianDetail',
					component: biaoqianDetail
				},
				{
					path: 'biaoqianAdd',
					component: biaoqianAdd
				},
				{
					path: 'dongmanfenlei',
					component: dongmanfenleiList
				},
				{
					path: 'dongmanfenleiDetail',
					component: dongmanfenleiDetail
				},
				{
					path: 'dongmanfenleiAdd',
					component: dongmanfenleiAdd
				},
				{
					path: 'dongmanshipin',
					component: dongmanshipinList
				},
				{
					path: 'dongmanshipinDetail',
					component: dongmanshipinDetail
				},
				{
					path: 'dongmanshipinAdd',
					component: dongmanshipinAdd
				},
				{
					path: 'newstype',
					component: newstypeList
				},
				{
					path: 'newstypeDetail',
					component: newstypeDetail
				},
				{
					path: 'newstypeAdd',
					component: newstypeAdd
				},
				{
					path: 'aboutus',
					component: aboutusList
				},
				{
					path: 'aboutusDetail',
					component: aboutusDetail
				},
				{
					path: 'aboutusAdd',
					component: aboutusAdd
				},
				{
					path: 'systemintro',
					component: systemintroList
				},
				{
					path: 'systemintroDetail',
					component: systemintroDetail
				},
				{
					path: 'systemintroAdd',
					component: systemintroAdd
				},
				{
					path: 'friendlink',
					component: friendlinkList
				},
				{
					path: 'friendlinkDetail',
					component: friendlinkDetail
				},
				{
					path: 'friendlinkAdd',
					component: friendlinkAdd
				},
				{
					path: 'discussdongmanshipin',
					component: discussdongmanshipinList
				},
				{
					path: 'discussdongmanshipinDetail',
					component: discussdongmanshipinDetail
				},
				{
					path: 'discussdongmanshipinAdd',
					component: discussdongmanshipinAdd
				},
				{
					path: 'discussnews',
					component: discussnewsList
				},
				{
					path: 'discussnewsDetail',
					component: discussnewsDetail
				},
				{
					path: 'discussnewsAdd',
					component: discussnewsAdd
				},
				{
					path: 'shangpinxinxi',
					component: shangpinxinxiList
				},
				{
					path: 'shangpinxinxiDetail',
					component: shangpinxinxiDetail
				},
				{
					path: 'shangpinxinxiAdd',
					component: shangpinxinxiAdd
				},
				{
					path: 'shop-address/list',
					component: AddrList
				},
				{
					path: 'shop-address/addOrUpdate',
					component: AddrAdd
				},
				{
					path: 'shop-order/order',
					component: Order
				},
				{
					path: 'shop-order/orderConfirm',
					component: OrderConfirm
				},
				{
					path: 'cart',
					component: Cart
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
