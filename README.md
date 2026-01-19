本仓库是《Android Jetpack应用指南》里面的代码整理

# Lifecycle

没有Lifecycle时，每次系统组件（Activity、Fragment、Service和Application）生命周期变化都要自己调用组件代码，耦合度高。有了Lifecycle，组件可以自己感知系统组件生命周期并调用方法