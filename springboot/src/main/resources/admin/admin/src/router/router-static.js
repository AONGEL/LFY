import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
    import news from '@/views/modules/news/list'
    import aboutus from '@/views/modules/aboutus/list'
    import biaoqian from '@/views/modules/biaoqian/list'
    import huiyuanka from '@/views/modules/huiyuanka/list'
    import huiyuangoumai from '@/views/modules/huiyuangoumai/list'
    import dongmanshipin from '@/views/modules/dongmanshipin/list'
    import dongmanfenlei from '@/views/modules/dongmanfenlei/list'
    import friendlink from '@/views/modules/friendlink/list'
    import forum from '@/views/modules/forum/list'
    import systemintro from '@/views/modules/systemintro/list'
    import yonghu from '@/views/modules/yonghu/list'
    import discussdongmanshipin from '@/views/modules/discussdongmanshipin/list'
    import discussnews from '@/views/modules/discussnews/list'
    import messages from '@/views/modules/messages/list'
    import config from '@/views/modules/config/list'
    import chongzhijilu from '@/views/modules/chongzhijilu/list'
    import newstype from '@/views/modules/newstype/list'
    import shangpinxinxi from '@/views/modules/shangpinxinxi/list'
    import cart from '@/views/modules/cart/list'
    import address from '@/views/modules/address/list'
    import orders from '@/views/modules/orders/list'


//2.配置路由   注意：名字
export const routes = [{
    path: '/',
    name: '系统首页',
    component: Index,
    children: [{
      // 这里不设置值，是把main作为默认页面
      path: '/',
      name: '系统首页',
      component: Home,
      meta: {icon:'', title:'center', affix: true}
    }, {
      path: '/updatePassword',
      name: '修改密码',
      component: UpdatePassword,
      meta: {icon:'', title:'updatePassword'}
    }, {
      path: '/pay',
      name: '支付',
      component: pay,
      meta: {icon:'', title:'pay'}
    }, {
      path: '/center',
      name: '个人信息',
      component: center,
      meta: {icon:'', title:'center'}
    }
      ,{
	path: '/news',
        name: '公告资讯',
        component: news
      }
      ,{
	path: '/aboutus',
        name: '关于我们',
        component: aboutus
      }
      ,{
	path: '/biaoqian',
        name: '标签',
        component: biaoqian
      }
      ,{
	path: '/huiyuanka',
        name: '会员卡',
        component: huiyuanka
      }
      ,{
	path: '/huiyuangoumai',
        name: '会员购买',
        component: huiyuangoumai
      }
      ,{
	path: '/dongmanshipin',
        name: '动漫信息',
        component: dongmanshipin
      }
      ,{
	path: '/dongmanfenlei',
        name: '动漫分类',
        component: dongmanfenlei
      }
      ,{
	path: '/friendlink',
        name: '友情链接',
        component: friendlink
      }
      ,{
	path: '/forum',
        name: '交流论坛',
        component: forum
      }
      ,{
	path: '/systemintro',
        name: '系统简介',
        component: systemintro
      }
      ,{
	path: '/yonghu',
        name: '用户',
        component: yonghu
      }
      ,{
	path: '/discussdongmanshipin',
        name: '动漫信息评论',
        component: discussdongmanshipin
      }
      ,{
	path: '/discussnews',
        name: '公告资讯',
        component: discussnews
      }
      ,{
	path: '/messages',
        name: '留言反馈',
        component: messages
      }
      ,{
	path: '/config',
        name: '轮播图管理',
        component: config
      }
      ,{
	path: '/chongzhijilu',
        name: '充值记录',
        component: chongzhijilu
      }
      ,{
	path: '/newstype',
        name: '公告资讯分类',
        component: newstype
      }
      ,{
	path: '/shangpinxinxi',
        name: '商品信息',
        component: shangpinxinxi
      }
      ,{
	path: '/cart',
        name: '购物车',
        component: cart
      }
      ,{
	path: '/address',
        name: '地址',
        component: address
      }
      ,{
        path: '/orders/:status',
        name: '订单管理',
        component: orders
      }
    ]
  },
  {
    path: '/login',
    name: 'login',
    component: Login,
    meta: {icon:'', title:'login'}
  },
  {
    path: '/register',
    name: 'register',
    component: register,
    meta: {icon:'', title:'register'}
  },
  {
    path: '*',
    component: NotFound
  }
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
  mode: 'hash',
  /*hash模式改为history*/
  routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
   return originalPush.call(this, location).catch(err => err)
}
export default router;
