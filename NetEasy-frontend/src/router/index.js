import { createWebHistory, createRouter } from 'vue-router'
import Layout from '@/layout/index.vue'
import HousingRental from '@/views/HousingRental/index.vue'
import HousingRentalDetail from '@/views/HousingRental/detail.vue'
import HousingRentalPost from '@/views/HousingRental/post.vue'
import Login from '@/views/login.vue'
import Profile from '@/views/user/profile.vue'
import AccountSettings from '@/views/user/accountSettings.vue'

import DraggableImageUpload from '@/components/DraggableImageUpload'

// 公共路由
export const constantRoutes = [
  {
    path: '/',
    component: Layout,
    children: [
      // {
      //   path: '/',
      //   redirect: '/property-rent'
      // },
      {
        path: '/',
        name: 'DraggableImageUpload',
        component: DraggableImageUpload
      },
      {
        path: '/auth/:action',
        name: 'Login',
        component: Login
      },
      {
        path: '/profile',
        name: 'Profile',
        component: Profile
      },
      {
        path: '/account/settings',
        name: 'AccountSettings',
        component: AccountSettings
      },
      {
        path: '/property-rent',
        name: 'HousingRental',
        component: HousingRental
      },
      {
        path: '/property-rent/post',
        name: 'HousingRentalPost',
        component: HousingRentalPost
      },
      {
        path: '/property-rent/:id',
        name: 'HousingRentalDetail',
        component: HousingRentalDetail
      },
      
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes: constantRoutes,
});

export default router;
