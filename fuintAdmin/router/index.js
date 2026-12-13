


{
  path: '/mt',
  component: Layout,
  children: [
    {
      path: 'mt-staff',
      component: () => import('@/views/mt/mtStaff/index'),
      name: 'MtStaffIndex',
      meta: { title: '店铺员工', icon: 'dashboard', affix: true }
    },
    {
      path: 'mt-staff-form',
      component: () => import('@/views/mt/mtStaff/form'),
      name: 'MtStaffForm',
      meta: { title: '店铺员工-编辑', icon: 'dashboard', affix: true }
    },
    {
      path: 'mt-staff-cell',
      component: () => import('@/views/mt/mtStaff/MtStaffCell'),
      name: 'MtStaffCell',
      meta: { title: '店铺员工-行编辑', icon: 'dashboard', affix: true }
    }
  ]
},

