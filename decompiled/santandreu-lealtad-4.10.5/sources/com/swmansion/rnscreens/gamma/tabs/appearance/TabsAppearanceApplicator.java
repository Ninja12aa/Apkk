package com.swmansion.rnscreens.gamma.tabs.appearance;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MenuItem;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen;
import com.swmansion.rnscreens.utils.ColorUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TabsAppearanceApplicator.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J/\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0002\b\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearanceApplicator;", "", "bottomNavigationView", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "<init>", "(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V", "states", "", "", "[[I", "updateSharedAppearance", "", "context", "Landroid/content/Context;", "tabBarAppearance", "Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearance;", "isTabBarHidden", "", "updateFontStyles", "updateMenuItemAppearance", "menuItem", "Landroid/view/MenuItem;", "tabsScreen", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreen;", "updateBadgeAppearance", "appearance", "updateBadgeAppearance$react_native_screens_release", "Companion", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TabsAppearanceApplicator {
    public static final String TAG = "TabsAppearanceApplicator";
    private final BottomNavigationView bottomNavigationView;
    private final int[][] states;

    public TabsAppearanceApplicator(BottomNavigationView bottomNavigationView) {
        Intrinsics.checkNotNullParameter(bottomNavigationView, "bottomNavigationView");
        this.bottomNavigationView = bottomNavigationView;
        this.states = new int[][]{new int[]{-16842910}, new int[]{R.attr.state_selected}, new int[]{R.attr.state_focused}, new int[0]};
    }

    public final void updateSharedAppearance(Context context, TabsAppearance tabBarAppearance, boolean isTabBarHidden) {
        int i;
        Boolean tabBarItemActiveIndicatorEnabled;
        Integer tabBarItemActiveIndicatorColor;
        Integer tabBarItemRippleColor;
        ItemStateAppearance normal;
        Integer tabBarItemIconColor;
        ItemStateAppearance selected;
        Integer tabBarItemIconColor2;
        ItemStateAppearance focused;
        Integer tabBarItemIconColor3;
        ItemStateAppearance disabled;
        Integer tabBarItemIconColor4;
        ItemStateAppearance normal2;
        Integer tabBarItemTitleFontColor;
        ItemStateAppearance selected2;
        Integer tabBarItemTitleFontColor2;
        ItemStateAppearance focused2;
        Integer tabBarItemTitleFontColor3;
        ItemStateAppearance disabled2;
        Integer tabBarItemTitleFontColor4;
        Integer tabBarBackgroundColor;
        Intrinsics.checkNotNullParameter(context, "context");
        this.bottomNavigationView.setVisibility(!isTabBarHidden ? 0 : 8);
        this.bottomNavigationView.setBackgroundColor((tabBarAppearance == null || (tabBarBackgroundColor = tabBarAppearance.getTabBarBackgroundColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorSurfaceContainer, 0, 4, null) : tabBarBackgroundColor.intValue());
        this.bottomNavigationView.setItemTextColor(new ColorStateList(this.states, new int[]{(tabBarAppearance == null || (disabled2 = tabBarAppearance.getDisabled()) == null || (tabBarItemTitleFontColor4 = disabled2.getTabBarItemTitleFontColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnSurfaceVariant, 0, 4, null) : tabBarItemTitleFontColor4.intValue(), (tabBarAppearance == null || (selected2 = tabBarAppearance.getSelected()) == null || (tabBarItemTitleFontColor2 = selected2.getTabBarItemTitleFontColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnSurface, 0, 4, null) : tabBarItemTitleFontColor2.intValue(), (tabBarAppearance == null || (focused2 = tabBarAppearance.getFocused()) == null || (tabBarItemTitleFontColor3 = focused2.getTabBarItemTitleFontColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnSurfaceVariant, 0, 4, null) : tabBarItemTitleFontColor3.intValue(), (tabBarAppearance == null || (normal2 = tabBarAppearance.getNormal()) == null || (tabBarItemTitleFontColor = normal2.getTabBarItemTitleFontColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorSecondary, 0, 4, null) : tabBarItemTitleFontColor.intValue()}));
        this.bottomNavigationView.setItemIconTintList(new ColorStateList(this.states, new int[]{(tabBarAppearance == null || (disabled = tabBarAppearance.getDisabled()) == null || (tabBarItemIconColor4 = disabled.getTabBarItemIconColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnSurfaceVariant, 0, 4, null) : tabBarItemIconColor4.intValue(), (tabBarAppearance == null || (selected = tabBarAppearance.getSelected()) == null || (tabBarItemIconColor2 = selected.getTabBarItemIconColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnSecondaryContainer, 0, 4, null) : tabBarItemIconColor2.intValue(), (tabBarAppearance == null || (focused = tabBarAppearance.getFocused()) == null || (tabBarItemIconColor3 = focused.getTabBarItemIconColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnSurfaceVariant, 0, 4, null) : tabBarItemIconColor3.intValue(), (tabBarAppearance == null || (normal = tabBarAppearance.getNormal()) == null || (tabBarItemIconColor = normal.getTabBarItemIconColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnSurfaceVariant, 0, 4, null) : tabBarItemIconColor.intValue()}));
        String tabBarItemLabelVisibilityMode = tabBarAppearance != null ? tabBarAppearance.getTabBarItemLabelVisibilityMode() : null;
        boolean z = true;
        if (tabBarItemLabelVisibilityMode != null) {
            int hashCode = tabBarItemLabelVisibilityMode.hashCode();
            if (hashCode != -63201645) {
                if (hashCode != 1191572123) {
                    if (hashCode == 1648599514 && tabBarItemLabelVisibilityMode.equals("unlabeled")) {
                        i = 2;
                    }
                } else if (tabBarItemLabelVisibilityMode.equals("selected")) {
                    i = 0;
                }
            } else if (tabBarItemLabelVisibilityMode.equals("labeled")) {
                i = 1;
            }
            this.bottomNavigationView.setLabelVisibilityMode(i);
            this.bottomNavigationView.setItemRippleColor(ColorStateList.valueOf((tabBarAppearance != null || (tabBarItemRippleColor = tabBarAppearance.getTabBarItemRippleColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.itemRippleColor, 0, 4, null) : tabBarItemRippleColor.intValue()));
            int resolveColorAttr$default = (tabBarAppearance != null || (tabBarItemActiveIndicatorColor = tabBarAppearance.getTabBarItemActiveIndicatorColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorSecondaryContainer, 0, 4, null) : tabBarItemActiveIndicatorColor.intValue();
            BottomNavigationView bottomNavigationView = this.bottomNavigationView;
            if (tabBarAppearance != null && (tabBarItemActiveIndicatorEnabled = tabBarAppearance.getTabBarItemActiveIndicatorEnabled()) != null) {
                z = tabBarItemActiveIndicatorEnabled.booleanValue();
            }
            bottomNavigationView.setItemActiveIndicatorEnabled(z);
            this.bottomNavigationView.setItemActiveIndicatorColor(ColorStateList.valueOf(resolveColorAttr$default));
        }
        i = -1;
        this.bottomNavigationView.setLabelVisibilityMode(i);
        this.bottomNavigationView.setItemRippleColor(ColorStateList.valueOf((tabBarAppearance != null || (tabBarItemRippleColor = tabBarAppearance.getTabBarItemRippleColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.itemRippleColor, 0, 4, null) : tabBarItemRippleColor.intValue()));
        if (tabBarAppearance != null) {
        }
        BottomNavigationView bottomNavigationView2 = this.bottomNavigationView;
        if (tabBarAppearance != null) {
            z = tabBarItemActiveIndicatorEnabled.booleanValue();
        }
        bottomNavigationView2.setItemActiveIndicatorEnabled(z);
        this.bottomNavigationView.setItemActiveIndicatorColor(ColorStateList.valueOf(resolveColorAttr$default));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateFontStyles(android.content.Context r12, com.swmansion.rnscreens.gamma.tabs.appearance.TabsAppearance r13) {
        /*
            r11 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.google.android.material.bottomnavigation.BottomNavigationView r0 = r11.bottomNavigationView
            r1 = 0
            android.view.View r0 = r0.getChildAt(r1)
            java.lang.String r2 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            kotlin.sequences.Sequence r0 = androidx.core.view.ViewGroupKt.getChildren(r0)
            java.util.Iterator r0 = r0.iterator()
        L1b:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lee
            java.lang.Object r2 = r0.next()
            android.view.View r2 = (android.view.View) r2
            int r3 = com.google.android.material.R.id.navigation_bar_item_large_label_view
            android.view.View r3 = r2.findViewById(r3)
            android.widget.TextView r3 = (android.widget.TextView) r3
            int r4 = com.google.android.material.R.id.navigation_bar_item_small_label_view
            android.view.View r2 = r2.findViewById(r4)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r4 = 0
            if (r13 == 0) goto L3f
            java.lang.String r5 = r13.getTabBarItemTitleFontStyle()
            goto L40
        L3f:
            r5 = r4
        L40:
            java.lang.String r6 = "italic"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r13 == 0) goto L4d
            java.lang.String r6 = r13.getTabBarItemTitleFontWeight()
            goto L4e
        L4d:
            r6 = r4
        L4e:
            java.lang.String r7 = "bold"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L59
            r6 = 700(0x2bc, float:9.81E-43)
            goto L6e
        L59:
            if (r13 == 0) goto L6c
            java.lang.String r6 = r13.getTabBarItemTitleFontWeight()
            if (r6 == 0) goto L6c
            java.lang.Integer r6 = kotlin.text.StringsKt.toIntOrNull(r6)
            if (r6 == 0) goto L6c
            int r6 = r6.intValue()
            goto L6e
        L6c:
            r6 = 400(0x190, float:5.6E-43)
        L6e:
            com.facebook.react.common.assets.ReactFontManager$Companion r7 = com.facebook.react.common.assets.ReactFontManager.INSTANCE
            com.facebook.react.common.assets.ReactFontManager r7 = r7.getInstance()
            if (r13 == 0) goto L7c
            java.lang.String r8 = r13.getTabBarItemTitleFontFamily()
            if (r8 != 0) goto L7e
        L7c:
            java.lang.String r8 = ""
        L7e:
            android.content.res.AssetManager r9 = r12.getAssets()
            android.graphics.Typeface r5 = r7.getTypeface(r8, r6, r5, r9)
            r6 = 2
            r7 = 0
            if (r13 == 0) goto Laa
            java.lang.Float r8 = r13.getTabBarItemTitleSmallLabelFontSize()
            if (r8 == 0) goto Laa
            r9 = r8
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r9 <= 0) goto L9c
            goto L9d
        L9c:
            r8 = r4
        L9d:
            if (r8 == 0) goto Laa
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            float r8 = com.facebook.react.uimanager.PixelUtil.toPixelFromSP$default(r8, r7, r6, r4)
            goto Lb4
        Laa:
            android.content.res.Resources r8 = r12.getResources()
            int r9 = com.google.android.material.R.dimen.design_bottom_navigation_text_size
            float r8 = r8.getDimension(r9)
        Lb4:
            if (r13 == 0) goto Ld6
            java.lang.Float r9 = r13.getTabBarItemTitleLargeLabelFontSize()
            if (r9 == 0) goto Ld6
            r10 = r9
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            int r10 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r10 <= 0) goto Lc8
            goto Lc9
        Lc8:
            r9 = r4
        Lc9:
            if (r9 == 0) goto Ld6
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            float r4 = com.facebook.react.uimanager.PixelUtil.toPixelFromSP$default(r9, r7, r6, r4)
            goto Le0
        Ld6:
            android.content.res.Resources r4 = r12.getResources()
            int r6 = com.google.android.material.R.dimen.design_bottom_navigation_text_size
            float r4 = r4.getDimension(r6)
        Le0:
            r2.setTextSize(r1, r8)
            r2.setTypeface(r5)
            r3.setTextSize(r1, r4)
            r3.setTypeface(r5)
            goto L1b
        Lee:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.gamma.tabs.appearance.TabsAppearanceApplicator.updateFontStyles(android.content.Context, com.swmansion.rnscreens.gamma.tabs.appearance.TabsAppearance):void");
    }

    public final void updateMenuItemAppearance(MenuItem menuItem, TabsScreen tabsScreen) {
        StateListDrawable icon;
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Intrinsics.checkNotNullParameter(tabsScreen, "tabsScreen");
        if (!Intrinsics.areEqual(menuItem.getTitle(), tabsScreen.getTabTitle())) {
            menuItem.setTitle(tabsScreen.getTabTitle());
        }
        if (tabsScreen.getSelectedIcon() != null && tabsScreen.getIcon() != null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            int[] iArr = {R.attr.state_checked};
            Drawable selectedIcon = tabsScreen.getSelectedIcon();
            stateListDrawable.addState(iArr, selectedIcon != null ? selectedIcon.mutate() : null);
            int[] iArr2 = new int[0];
            Drawable icon2 = tabsScreen.getIcon();
            stateListDrawable.addState(iArr2, icon2 != null ? icon2.mutate() : null);
            icon = stateListDrawable;
        } else {
            icon = tabsScreen.getIcon();
        }
        if (Intrinsics.areEqual(menuItem.getIcon(), icon)) {
            return;
        }
        menuItem.setIcon(icon);
    }

    public final void updateBadgeAppearance$react_native_screens_release(Context context, MenuItem menuItem, TabsScreen tabsScreen, TabsAppearance appearance) {
        Integer tabBarItemBadgeBackgroundColor;
        Integer tabBarItemBadgeTextColor;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        Intrinsics.checkNotNullParameter(tabsScreen, "tabsScreen");
        int itemId = menuItem.getItemId();
        String badgeValue = tabsScreen.getBadgeValue();
        if (badgeValue == null) {
            BadgeDrawable badge = this.bottomNavigationView.getBadge(itemId);
            if (badge != null) {
                badge.setVisible(false);
                return;
            }
            return;
        }
        Integer intOrNull = StringsKt.toIntOrNull(badgeValue);
        BadgeDrawable orCreateBadge = this.bottomNavigationView.getOrCreateBadge(itemId);
        Intrinsics.checkNotNullExpressionValue(orCreateBadge, "getOrCreateBadge(...)");
        orCreateBadge.setVisible(true);
        orCreateBadge.clearText();
        orCreateBadge.clearNumber();
        if (intOrNull != null) {
            orCreateBadge.setNumber(intOrNull.intValue());
        } else if (!Intrinsics.areEqual(badgeValue, "")) {
            orCreateBadge.setText(badgeValue);
        }
        orCreateBadge.setBadgeTextColor((appearance == null || (tabBarItemBadgeTextColor = appearance.getTabBarItemBadgeTextColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, com.google.android.material.R.attr.colorOnError, 0, 4, null) : tabBarItemBadgeTextColor.intValue());
        orCreateBadge.setBackgroundColor((appearance == null || (tabBarItemBadgeBackgroundColor = appearance.getTabBarItemBadgeBackgroundColor()) == null) ? ColorUtilsKt.resolveColorAttr$default(context, androidx.appcompat.R.attr.colorError, 0, 4, null) : tabBarItemBadgeBackgroundColor.intValue());
    }
}
