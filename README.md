本仓库是《Android Jetpack应用指南》里面的代码整理

# Lifecycle

没有Lifecycle时，每次系统组件（Activity、Fragment、Service和Application）生命周期变化都要自己调用组件代码，耦合度高。有了Lifecycle，组件可以自己感知系统组件生命周期并调用方法

# Navigation

导航组件，用在单Activity多Fragment结构，避免手动用FragmentManager/FragmentTransaction管理Fragment切换

# ViewModel

请看安卓MVX发展史

# LiveData

LiveData（实时数据）将数据包装起来，使数据成为被观察者，当数据发生变化时自动通知观察者（包括页面）。

postValue()用在非UI线程，setValue()用在UI线程

# Room

Room搭配LiveData可以不用查询直接实现页面更新

Migration用来升级数据库

表的修改一般通过销毁重建实现

如果用户第一次安装，直接安装最新版；如果用户升级，会找Migration，找不到就报错，开发阶段可以开启fallbackToDestructiveMigration，失败了直接安装最新版