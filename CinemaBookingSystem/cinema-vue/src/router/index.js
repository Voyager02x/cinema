import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
      { path: '/menu',component: () => import('../views/Menu.vue'),children: [
      { path: 'homeview',name: 'homeview',meta:{title:'首页'},component: () => import('../views/menu/HomeView.vue'),},
      { path: 'person',name: 'personUser',meta:{title:'个人资料'},component: () => import('../views/menu/Person.vue'),},
      { path: 'password',name: 'passwordUser',meta:{title:'修改密码'},component: () => import('../views/menu/Password.vue'),},
      { path: 'movies',name: 'moviesUser',meta:{title:'选择电影'},component: () => import('../views/menu/Movies.vue'),},
      { path: 'ticket',name: 'ticket',meta:{title:'购票界面'},component: () => import('../views/menu/Ticket.vue'),},
      { path: 'theatreInfo',name: 'theatreInfo',meta:{title:'影院界面'},component: () => import('../views/menu/TheatreInfo.vue'),},
      { path: 'chooseCinema',name: 'chooseCinema',meta:{title:'选择影院'},component: () => import('../views/menu/ChooseCinema.vue'),},
      // props: (route) => ({ moviesId: route.query.moviesId })},    // 明确接收参数  
      { path: 'seatSelection',name: 'seatSelection',meta:{title:'选座界面'},component: () => import('../views/menu/SeatSelection.vue'),},
      { path: 'amount',name: 'amount',meta:{title:'充值界面'},component: () => import('../views/menu/Amount.vue'),},
      { path: 'order',name: 'order',meta:{title:'订单界面'},component: () => import('../views/menu/Order.vue'),},
      { path: 'theatre',name: 'theatre',meta:{title:'影院查看'},component: () => import('../views/menu/Theatre.vue'),}
    ],
    },
    { path: '/',redirect: '/login',},
    { path: '/manager',component: () => import('../views/Manager.vue'),children: [
      { path: 'home',name: 'home',meta:{title:'主页'},component: () => import('../views/manager/Home.vue'),},
      { path: 'test',name: 'test',meta:{title:'测试页'},component: () => import('../views/Test.vue'),},
      { path: 'data',name: 'data',meta:{title:'数据页'},component: () => import('../views/manager/Data.vue'),},
      { path: 'employee',name: 'employee',meta:{title:'员工信息'},component: () => import('../views/Employee.vue'),},
      { path: 'admin',name: 'admin',meta:{title:'管理员信息'},component: () => import('../views/manager/Admin.vue'),},
      { path: 'user',name: 'user',meta:{title:'用户信息'},component: () => import('../views/manager/User.vue'),},
      { path: 'cinema',name: 'cinema',meta:{title:'影院管理'},component: () => import('../views/manager/Cinema.vue'),},
      { path: 'person',name: 'person',meta:{title:'个人信息'},component: () => import('../views/manager/Person.vue'),},
      { path: 'password',name: 'password',meta:{title:'修改密码'},component: () => import('../views/manager/Password.vue'),},
      { path: 'type',name: 'type',meta:{title:'电影类型'},component: () => import('../views/manager/Type.vue'),},
      { path: 'area',name: 'area',meta:{title:'电影区域'},component: () => import('../views/manager/Area.vue'),},
      { path: 'movies',name: 'movies',meta:{title:'电影信息'},component: () => import('../views/manager/Movies.vue'),},
      { path: 'cinemaInfo',name: 'cinemaInfo',meta:{title:'影院信息'},component: () => import('../views/manager/CinemaInfo.vue'),},
      { path: 'halls',name: 'halls',meta:{title:'影厅信息'},component: () => import('../views/manager/Halls.vue'),},
      { path: 'schedule',name: 'schedule',meta:{title:'排片计划'},component: () => import('../views/manager/Schedule.vue'),},
      { path: 'orders',name: 'orders',meta:{title:'订单管理'},component: () => import('../views/manager/Orders.vue'),},
      { path: 'tickets',name: 'tickets',meta:{title:'影票管理'},component: () => import('../views/manager/Tickets.vue'),}
      ],
    },
    { path: '/login',name: 'login',meta:{title:'登录系统'},component: () => import('../views/Login.vue'),},
    { path: '/register',name: 'register',meta:{title:'欢迎注册'},component: () => import('@/views/Register.vue'),},
    { path: '/404',name: 'NotFound',meta:{title:'404找不到页面'},component: () => import('../views/common/404.vue'),},
    { path: '/:pathMatch(.*)',redirect:'/404',},
  ],
})

router.beforeEach((to,from,next)=>{
  document.title = to.meta.title
  next()
})

export default router
