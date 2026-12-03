package com.android.ty.systemservices.compose.ui.preference

import android.content.Context
import android.text.format.Formatter
import android.util.AttributeSet
import android.widget.Toast
import androidx.preference.PreferenceManager
import com.android.ty.systemservices.R
import com.android.ty.systemservices.log.LogCleaner

/**
 * 「清理日志文件」条目。
 *
 * 点击就地清理（不跳页），因此不显示右侧「进入下一页」箭头；摘要实时显示
 * 当前占用的文件数与体积，清完立即刷新。
 *
 * 清理逻辑走 [LogCleaner]，与 [com.android.ty.systemservices.LogScreen] 底部的
 * 胶囊按钮完全相同，两边不会各清一半。
 */
class LogCleanPreference @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : ComposePreference(context, attrs) {

    init {
        isPersistent = false
    }

    override fun shouldShowArrow(): Boolean = false

    override fun onAttachedToHierarchy(preferenceManager: PreferenceManager) {
        super.onAttachedToHierarchy(preferenceManager)
        refreshSummary()
    }

    override fun onClick() {
        val removed = LogCleaner.clearAll(context)
        Toast.makeText(
            context,
            context.getString(R.string.log_files_cleared, removed.count),
            Toast.LENGTH_SHORT,
        ).show()
        refreshSummary()
        notifyChanged()
    }

    private fun refreshSummary() {
        val stats = LogCleaner.stats(context)
        summary = if (stats.isEmpty) {
            context.getString(R.string.log_storage_empty)
        } else {
            context.getString(
                R.string.log_storage_value,
                stats.count,
                Formatter.formatFileSize(context, stats.bytes),
            )
        }
    }
}
