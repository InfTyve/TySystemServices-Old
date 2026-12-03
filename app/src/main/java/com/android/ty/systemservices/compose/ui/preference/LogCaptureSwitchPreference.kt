package com.android.ty.systemservices.compose.ui.preference

import android.content.Context
import android.util.AttributeSet
import com.android.ty.systemservices.log.LogSettings

/**
 * 「日志获取」开关（设置页版本）。
 *
 * 外观完全复用 [ComposeSwitchPreference]——也就是 Compose 侧 `SwitchWidget`
 * 的那套 BaseWidget + Switch 渲染，跟开发者页保持一致。
 *
 * 持久化不写 Preference 默认的 SharedPreferences，而是交给 [LogSettings]：
 * 日志模块只认这一个来源，DevScreen / LogScreen / 本开关改的都是同一份状态。
 */
class LogCaptureSwitchPreference @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : ComposeSwitchPreference(context, attrs) {

    init {
        key = KEY
        isPersistent = true
    }

    /** 初始值直接读日志模块，忽略 XML 的 defaultValue */
    override fun onSetInitialValue(defaultValue: Any?) {
        isChecked = LogSettings.isCaptureEnabled(context)
    }

    override fun getPersistedBoolean(defaultValue: Boolean): Boolean =
        LogSettings.isCaptureEnabled(context)

    override fun persistBoolean(value: Boolean): Boolean {
        LogSettings.setCaptureEnabled(context, value)
        return true
    }

    companion object {
        const val KEY = "log_capture"
    }
}
