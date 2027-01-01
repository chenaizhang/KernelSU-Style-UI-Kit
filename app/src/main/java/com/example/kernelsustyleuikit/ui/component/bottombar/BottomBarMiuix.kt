package com.example.kernelsustyleuikit.ui.component.bottombar

import androidx.annotation.StringRes
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kernelsustyleuikit.R
import com.example.kernelsustyleuikit.ui.LocalMainPagerState
import com.example.kernelsustyleuikit.ui.component.FloatingBottomBar
import com.example.kernelsustyleuikit.ui.component.FloatingBottomBarItem
import com.example.kernelsustyleuikit.ui.theme.LocalEnableFloatingBottomBar
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.NavigationItem
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.blur.Backdrop
import top.yukonga.miuix.kmp.blur.LayerBackdrop
import top.yukonga.miuix.kmp.glass.GlassNavigationBar
import top.yukonga.miuix.kmp.glass.GlassNavigationItem
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.symbol.HomeFill
import top.yukonga.miuix.kmp.icon.symbol.SettingsFill
import top.yukonga.miuix.kmp.material.isRuntimeShaderSupported
import top.yukonga.miuix.kmp.symbol.toImageVector

internal fun floatingBarBottomPadding(navigationBarInset: Dp): Dp =
    if (navigationBarInset == 0.dp) 28.dp else navigationBarInset + 8.dp

@Composable
fun BottomBarMiuix(
    blurBackdrop: LayerBackdrop?,
    backdrop: Backdrop,
    modifier: Modifier,
) {
    val mainState = LocalMainPagerState.current
    val enableFloatingBottomBar = LocalEnableFloatingBottomBar.current

    val items = BottomBarDestination.entries.map { destination ->
        NavigationItem(
            label = stringResource(destination.label),
            icon = destination.icon,
        )
    }
    val guardedModifier = modifier.pointerInput(Unit) {
        detectTapGestures { }
    }
    if (!enableFloatingBottomBar) {
        GlassNavigationBar(
            items = items.map { item ->
                GlassNavigationItem(
                    icon = item.icon,
                    label = item.label,
                )
            },
            selectedIndex = mainState.selectedPage,
            onSelect = { mainState.animateToPage(it) },
            backdrop = blurBackdrop.takeIf { isRuntimeShaderSupported() },
            modifier = guardedModifier.padding(horizontal = 24.dp).widthIn(max = 400.dp),
        )
    } else {
        val bottomInset = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
        FloatingBottomBar(
            modifier = guardedModifier
                .padding(start = 28.dp, end = 28.dp, bottom = floatingBarBottomPadding(bottomInset)),
            selectedIndex = mainState.selectedPage,
            onSelected = { mainState.animateToPage(it) },
            backdrop = backdrop,
            tabsCount = items.size,
            isBlurEnabled = isRuntimeShaderSupported(),
        ) { activateTab ->
            items.forEachIndexed { index, item ->
                FloatingBottomBarItem(
                    selected = mainState.selectedPage == index,
                    onClick = {
                        activateTab(index)
                    },
                    modifier = Modifier.defaultMinSize(minWidth = 76.dp)
                ) {
                    // Icon and label take LocalContentColor so the FloatingBottomBar backdrop copy
                    // can recolor them to the accent tone inside the indicator pill.
                    Icon(imageVector = item.icon, contentDescription = item.label)
                    Text(
                        text = item.label,
                        fontSize = 11.sp,
                        lineHeight = 14.sp,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Visible
                    )
                }
            }
        }
    }
}

enum class BottomBarDestination(
    @get:StringRes val label: Int,
    val icon: ImageVector,
) {
    Home(R.string.home, MiuixIcons.Symbol.HomeFill.toImageVector()),
    Setting(R.string.settings, MiuixIcons.Symbol.SettingsFill.toImageVector())
}
