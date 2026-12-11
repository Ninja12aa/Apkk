package com.swmansion.rnscreens.gamma.stack.header.toolbar;

import android.graphics.drawable.Drawable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.swmansion.rnscreens.gamma.stack.header.toolbar.StackHeaderToolbarMenuElementConfig;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StackHeaderToolbarMenuConfig.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b\u0011J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\"\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u000eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuConfig;", "", "groups", "", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuGroupConfig;", ViewHierarchyNode.JsonKeys.CHILDREN, "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuElementConfig;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getGroups", "()Ljava/util/List;", "getChildren", "updateItemIcon", "id", "", "icon", "Landroid/graphics/drawable/Drawable;", "updateItemIcon$react_native_screens_release", "updateChildrenIcon", "updateElementIcon", "element", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class StackHeaderToolbarMenuConfig {
    private final List<StackHeaderToolbarMenuElementConfig> children;
    private final List<StackHeaderToolbarMenuGroupConfig> groups;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StackHeaderToolbarMenuConfig copy$default(StackHeaderToolbarMenuConfig stackHeaderToolbarMenuConfig, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = stackHeaderToolbarMenuConfig.groups;
        }
        if ((i & 2) != 0) {
            list2 = stackHeaderToolbarMenuConfig.children;
        }
        return stackHeaderToolbarMenuConfig.copy(list, list2);
    }

    public final List<StackHeaderToolbarMenuGroupConfig> component1() {
        return this.groups;
    }

    public final List<StackHeaderToolbarMenuElementConfig> component2() {
        return this.children;
    }

    public final StackHeaderToolbarMenuConfig copy(List<StackHeaderToolbarMenuGroupConfig> groups, List<? extends StackHeaderToolbarMenuElementConfig> children) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(children, "children");
        return new StackHeaderToolbarMenuConfig(groups, children);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StackHeaderToolbarMenuConfig)) {
            return false;
        }
        StackHeaderToolbarMenuConfig stackHeaderToolbarMenuConfig = (StackHeaderToolbarMenuConfig) other;
        return Intrinsics.areEqual(this.groups, stackHeaderToolbarMenuConfig.groups) && Intrinsics.areEqual(this.children, stackHeaderToolbarMenuConfig.children);
    }

    public int hashCode() {
        return (this.groups.hashCode() * 31) + this.children.hashCode();
    }

    public String toString() {
        return "StackHeaderToolbarMenuConfig(groups=" + this.groups + ", children=" + this.children + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StackHeaderToolbarMenuConfig(List<StackHeaderToolbarMenuGroupConfig> groups, List<? extends StackHeaderToolbarMenuElementConfig> children) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(children, "children");
        this.groups = groups;
        this.children = children;
    }

    public final List<StackHeaderToolbarMenuGroupConfig> getGroups() {
        return this.groups;
    }

    public final List<StackHeaderToolbarMenuElementConfig> getChildren() {
        return this.children;
    }

    public final StackHeaderToolbarMenuConfig updateItemIcon$react_native_screens_release(String id, Drawable icon) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<StackHeaderToolbarMenuElementConfig> updateChildrenIcon = updateChildrenIcon(this.children, id, icon);
        return updateChildrenIcon != this.children ? copy$default(this, null, updateChildrenIcon, 1, null) : this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<StackHeaderToolbarMenuElementConfig> updateChildrenIcon(List<? extends StackHeaderToolbarMenuElementConfig> children, String id, Drawable icon) {
        int i = 0;
        for (StackHeaderToolbarMenuElementConfig stackHeaderToolbarMenuElementConfig : children) {
            int i2 = i + 1;
            StackHeaderToolbarMenuElementConfig updateElementIcon = updateElementIcon(stackHeaderToolbarMenuElementConfig, id, icon);
            if (updateElementIcon != stackHeaderToolbarMenuElementConfig) {
                List<StackHeaderToolbarMenuElementConfig> mutableList = CollectionsKt.toMutableList((Collection) children);
                mutableList.set(i, updateElementIcon);
                return mutableList;
            }
            i = i2;
        }
        return children;
    }

    private final StackHeaderToolbarMenuElementConfig updateElementIcon(StackHeaderToolbarMenuElementConfig element, String id, Drawable icon) {
        StackHeaderToolbarMenuItemConfig copy;
        if (Intrinsics.areEqual(element.getItem().getId(), id)) {
            if (icon != element.getItem().getIcon()) {
                copy = r1.copy((r32 & 1) != 0 ? r1.id : null, (r32 & 2) != 0 ? r1.title : null, (r32 & 4) != 0 ? r1.titleCondensed : null, (r32 & 8) != 0 ? r1.tooltipText : null, (r32 & 16) != 0 ? r1.hidden : false, (r32 & 32) != 0 ? r1.disabled : false, (r32 & 64) != 0 ? r1.showAsAction : null, (r32 & 128) != 0 ? r1.icon : icon, (r32 & 256) != 0 ? r1.iconTintColorNormal : null, (r32 & 512) != 0 ? r1.iconTintColorPressed : null, (r32 & 1024) != 0 ? r1.iconTintColorFocused : null, (r32 & 2048) != 0 ? r1.iconTintColorDisabled : null, (r32 & 4096) != 0 ? r1.groupId : null, (r32 & 8192) != 0 ? r1.itemType : null, (r32 & 16384) != 0 ? element.getItem().initialToggleState : false);
                if (element instanceof StackHeaderToolbarMenuElementConfig.MenuItem) {
                    return ((StackHeaderToolbarMenuElementConfig.MenuItem) element).copy(copy);
                }
                if (element instanceof StackHeaderToolbarMenuElementConfig.Submenu) {
                    return StackHeaderToolbarMenuElementConfig.Submenu.copy$default((StackHeaderToolbarMenuElementConfig.Submenu) element, copy, null, null, 6, null);
                }
                throw new NoWhenBranchMatchedException();
            }
        } else if (element instanceof StackHeaderToolbarMenuElementConfig.Submenu) {
            StackHeaderToolbarMenuElementConfig.Submenu submenu = (StackHeaderToolbarMenuElementConfig.Submenu) element;
            List<StackHeaderToolbarMenuElementConfig> updateChildrenIcon = updateChildrenIcon(submenu.getMenu().children, id, icon);
            if (updateChildrenIcon != submenu.getMenu().children) {
                return StackHeaderToolbarMenuElementConfig.Submenu.copy$default(submenu, null, copy$default(submenu.getMenu(), null, updateChildrenIcon, 1, null), null, 5, null);
            }
            return element;
        }
        return element;
    }
}
