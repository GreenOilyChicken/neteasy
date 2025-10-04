# 需求

首页、房屋租赁、求职招聘、车辆交易、生活服务、超级市场、登录注册、个人中心、收藏

ui按照设计图开发

功能：

1、最上面显示日期、澳币汇率

2、显示搜索框

3、搜索框右侧显示距元旦、春节

4、面包屑导航

5、筛选条件，城市只有墨尔本和悉尼

6、排序把最新发的房源提取出单独按钮

7、列表显示，置顶字体颜色和大小变化，分页不显示最后一页

8、发布按钮

9、房源详情页

10、联系方式选填，按条件渲染

11、收藏、评论功能

12、登录注册集成第三方服务

# 样式

```
主题颜色 #FE0000
```

# 数据库

## 房屋租赁 housing_rental

```sql
-- auto-generated definition
create table housing_rental
(
    id                   int auto_increment comment '唯一标识符'
        primary key,
    title                varchar(255)                        not null comment '标题',
    suburb               varchar(100)                        not null comment '所在suburb',
    address              varchar(255)                        not null comment '地址',
    source               varchar(50)                         null comment '来源',
    is_in_city           tinyint(1)                          null comment '房源是否在City',
    property_type        varchar(50)                         not null comment '类型',
    bedrooms             int                                 not null comment '室',
    bathrooms            int                                 not null comment '卫',
    carport              int                                 not null comment '车库',
    rent                 decimal(10, 2)                      not null comment '租金',
    rental_type          varchar(50)                         not null comment '出租方式',
    available_date       date                                not null comment '可入住时间',
    gender_requirement   varchar(50)                         null comment '性别要求',
    pet_policy           varchar(50)                         null comment '是否能养宠物',
    supporting_facility  varchar(50)                         null comment '配套设施',
    surrounding_facility varchar(50)                         null comment '周边设施',
    detailed_info        text                                null comment '详细信息',
    banner               text                                null comment '轮播图',
    contact_person       varchar(100)                        not null comment '联系人',
    phone_number         varchar(20)                         not null comment '联系电话',
    wechat               varchar(100)                        null comment '微信',
    qq                   varchar(100)                        null comment 'QQ',
    email                varchar(100)                        null comment '邮箱',
    view_count           int       default 0                 not null comment '浏览量',
    create_time          timestamp default CURRENT_TIMESTAMP null comment '创建时间',
    update_time          timestamp default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP comment '更新时间'
    create_by            int                                 not null comment '创建人'
)
    comment '房屋租赁';
```



## 求职招聘 job_recruitment

```sql
-- auto-generated definition
create table job_recruitment
(
    id                     int auto_increment comment '唯一标识符'
        primary key,
    title                  varchar(255)                        not null comment '标题',
    city                   varchar(100)                        not null comment '城市',
    company_name           varchar(255)                        not null comment '公司名称',
    job_category           varchar(50)                         not null comment '职位分类',
    work_nature            varchar(50)                         not null comment '工作性质',
    visa_status            varchar(50)                         not null comment '签证状态',
    experience_requirement varchar(50)                         null comment '经验要求',
    education_requirement  varchar(50)                         null comment '学历要求',
    recruitment_number     int                                 not null comment '招聘人数',
    salary_treatment       varchar(50)                         not null comment '工资待遇',
    job_description        text                                null comment '职位描述&公司简介',
    banner                 text                                null comment '轮播图',
    contact_person         varchar(100)                        not null comment '联系人',
    phone_number           varchar(20)                         not null comment '电话',
    wechat                 varchar(100)                        null comment '微信',
    qq                     varchar(100)                        null comment 'QQ',
    email                  varchar(100)                        null comment '邮箱',
    view_count             int       default 0                 not null comment '浏览量',
    create_time            timestamp default CURRENT_TIMESTAMP null comment '创建时间',
    update_time            timestamp default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP comment '更新时间',
    create_by              int                                 not null comment '创建人'
)
    comment '求职招聘';
```



## 车辆交易 car_deal

```sql
-- auto-generated definition
create table car_deal
(
    id                      int auto_increment comment '唯一标识符'
        primary key,
    title                   varchar(255)                        not null comment '标题',
    city                    varchar(100)                        not null comment '城市',
    source                  varchar(50)                         not null comment '来源',
    car_brand               varchar(100)                        not null comment '车辆品牌',
    car_model               varchar(100)                        not null comment '车辆型号',
    car_type                varchar(50)                         not null comment '车型',
    transmission            varchar(50)                         not null comment '变速箱',
    color                   varchar(50)                         null comment '颜色',
    drive_type              varchar(50)                         null comment '驱动',
    seat_number             varchar(50)                         null comment '座位数',
    door_number             varchar(50)                         null comment '门数',
    fuel_type               varchar(50)                         not null comment '燃油类型',
    displacement            decimal(5, 2)                       null comment '排量',
    mileage                 int                                 not null comment '行驶里程',
    maintenance_record      varchar(50)                         null comment '保养记录',
    first_registration_date date                                null comment '首次上牌日期',
    price                   decimal(10, 2)                      not null comment '价格',
    detailed_info           text                                null comment '车辆详细介绍',
    banner                  text                                null comment '轮播图',
    contact_person          varchar(100)                        not null comment '联系人',
    phone_number            varchar(20)                         not null comment '电话',
    wechat                  varchar(100)                        null comment '微信',
    qq                      varchar(100)                        null comment 'QQ',
    email                   varchar(100)                        null comment '邮箱',
    view_count              int       default 0                 not null comment '浏览量',
    create_time             timestamp default CURRENT_TIMESTAMP null comment '创建时间',
    update_time             timestamp default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP comment '更新时间',
    create_by               int                                 not null comment '创建人'
)
    comment '车辆交易';
```

## 生活服务 life_service

```sql
-- auto-generated definition
create table life_service
(
    id                  int auto_increment comment '唯一标识符'
        primary key,
    title               varchar(255)                        not null comment '标题',
    city                varchar(100)                        not null comment '城市',
    service_category    varchar(100)                        not null comment '服务分类',
    company_name        varchar(255)                        null comment '公司名称',
    company_address     varchar(255)                        null comment '公司地址',
    company_website     varchar(255)                        null comment '公司网址',
    company_description varchar(255)                        null comment '公司简介',
    service_items       varchar(255)                        null comment '服务项目',
    service_area        varchar(255)                        null comment '服务区域',
    detailed_info       text                                null comment '详细信息',
    banner              text                                null comment '轮播图',
    contact_person      varchar(100)                        not null comment '联系人',
    phone_number        varchar(20)                         not null comment '电话',
    wechat              varchar(100)                        null comment '微信',
    qq                  varchar(100)                        null comment 'QQ',
    email               varchar(100)                        null comment '邮箱',
    view_count          int       default 0                 not null comment '浏览量',
    create_time         timestamp default CURRENT_TIMESTAMP null comment '创建时间',
    update_time         timestamp default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP comment '更新时间',
    create_by           int                                 not null comment '创建人'
)
    comment '生活服务';
```

## 超级市场 supermarket

```sql
-- auto-generated definition
create table supermarket
(
    id             int auto_increment comment '唯一标识符'
        primary key,
    title          varchar(255)                             not null comment '标题',
    city           varchar(100)                             not null comment '所在城市',
    address        varchar(255)                             not null comment '地址',
    category       varchar(100)                             not null comment '类别',
    price          decimal(10, 2) default 0.00              null comment '价格',
    detailed_info  text                                     null comment '详细信息',
    banner         text                                     null comment '轮播图',
    contact_person varchar(100)                             not null comment '联系人',
    phone_number   varchar(20)                              not null comment '联系电话',
    wechat         varchar(100)                             null comment '微信',
    qq             varchar(100)                             null comment 'QQ',
    email          varchar(100)                             null comment '邮箱',
    view_count     int            default 0                 not null comment '浏览量',
    create_time    timestamp      default CURRENT_TIMESTAMP null comment '创建时间',
    update_time    timestamp      default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP comment '更新时间',
    create_by      int                                      not null comment '创建人'
)
    comment '超级市场';
```



# 问题

汇率、定位、澳洲手机号登录

用户等级

个人信息页面的收藏和浏览历史

手机号绑定怎么对应的是个人信息，邮箱绑定和修改密码按他的来吗

# 待解决

## 评论功能

1、@他人

2、二级回复功能

# 账号

## yeeyi

```
密西西比河
567567
```

