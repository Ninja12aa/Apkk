package com.swmansion.rnscreens.gamma.stack.header.toolbar;

import android.graphics.drawable.Drawable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StackHeaderToolbarMenuElementOptions.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b/\b\u0080\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u00100\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u00101\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0003HÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003HÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003HÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003Jà\u0001\u00108\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00032\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00032\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\b2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\u000fHÖ\u0001J\t\u0010=\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b&\u0010\u001cR\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0011\u0010(\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006>"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuElementOptions;", "", "title", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;", "", "titleCondensed", "tooltipText", ViewProps.HIDDEN, "", "disabled", "showAsAction", "Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuItemShowAsAction;", "icon", "Landroid/graphics/drawable/Drawable;", "iconTintColorNormal", "", "iconTintColorPressed", "iconTintColorFocused", "iconTintColorDisabled", "checked", "menuTitle", "<init>", "(Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuItemShowAsAction;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Ljava/lang/Boolean;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;)V", "getTitle", "()Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;", "getTitleCondensed", "getTooltipText", "getHidden", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDisabled", "getShowAsAction", "()Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuItemShowAsAction;", "getIcon", "getIconTintColorNormal", "getIconTintColorPressed", "getIconTintColorFocused", "getIconTintColorDisabled", "getChecked", "getMenuTitle", "requiresIconTintColorUpdate", "getRequiresIconTintColorUpdate", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuItemShowAsAction;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;Ljava/lang/Boolean;Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarUpdate;)Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuElementOptions;", "equals", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class StackHeaderToolbarMenuElementOptions {
    private final Boolean checked;
    private final Boolean disabled;
    private final Boolean hidden;
    private final StackHeaderToolbarUpdate<Drawable> icon;
    private final StackHeaderToolbarUpdate<Integer> iconTintColorDisabled;
    private final StackHeaderToolbarUpdate<Integer> iconTintColorFocused;
    private final StackHeaderToolbarUpdate<Integer> iconTintColorNormal;
    private final StackHeaderToolbarUpdate<Integer> iconTintColorPressed;
    private final StackHeaderToolbarUpdate<String> menuTitle;
    private final StackHeaderToolbarMenuItemShowAsAction showAsAction;
    private final StackHeaderToolbarUpdate<String> title;
    private final StackHeaderToolbarUpdate<String> titleCondensed;
    private final StackHeaderToolbarUpdate<String> tooltipText;

    public static /* synthetic */ StackHeaderToolbarMenuElementOptions copy$default(StackHeaderToolbarMenuElementOptions stackHeaderToolbarMenuElementOptions, StackHeaderToolbarUpdate stackHeaderToolbarUpdate, StackHeaderToolbarUpdate stackHeaderToolbarUpdate2, StackHeaderToolbarUpdate stackHeaderToolbarUpdate3, Boolean bool, Boolean bool2, StackHeaderToolbarMenuItemShowAsAction stackHeaderToolbarMenuItemShowAsAction, StackHeaderToolbarUpdate stackHeaderToolbarUpdate4, StackHeaderToolbarUpdate stackHeaderToolbarUpdate5, StackHeaderToolbarUpdate stackHeaderToolbarUpdate6, StackHeaderToolbarUpdate stackHeaderToolbarUpdate7, StackHeaderToolbarUpdate stackHeaderToolbarUpdate8, Boolean bool3, StackHeaderToolbarUpdate stackHeaderToolbarUpdate9, int i, Object obj) {
        if ((i & 1) != 0) {
            stackHeaderToolbarUpdate = stackHeaderToolbarMenuElementOptions.title;
        }
        return stackHeaderToolbarMenuElementOptions.copy(stackHeaderToolbarUpdate, (i & 2) != 0 ? stackHeaderToolbarMenuElementOptions.titleCondensed : stackHeaderToolbarUpdate2, (i & 4) != 0 ? stackHeaderToolbarMenuElementOptions.tooltipText : stackHeaderToolbarUpdate3, (i & 8) != 0 ? stackHeaderToolbarMenuElementOptions.hidden : bool, (i & 16) != 0 ? stackHeaderToolbarMenuElementOptions.disabled : bool2, (i & 32) != 0 ? stackHeaderToolbarMenuElementOptions.showAsAction : stackHeaderToolbarMenuItemShowAsAction, (i & 64) != 0 ? stackHeaderToolbarMenuElementOptions.icon : stackHeaderToolbarUpdate4, (i & 128) != 0 ? stackHeaderToolbarMenuElementOptions.iconTintColorNormal : stackHeaderToolbarUpdate5, (i & 256) != 0 ? stackHeaderToolbarMenuElementOptions.iconTintColorPressed : stackHeaderToolbarUpdate6, (i & 512) != 0 ? stackHeaderToolbarMenuElementOptions.iconTintColorFocused : stackHeaderToolbarUpdate7, (i & 1024) != 0 ? stackHeaderToolbarMenuElementOptions.iconTintColorDisabled : stackHeaderToolbarUpdate8, (i & 2048) != 0 ? stackHeaderToolbarMenuElementOptions.checked : bool3, (i & 4096) != 0 ? stackHeaderToolbarMenuElementOptions.menuTitle : stackHeaderToolbarUpdate9);
    }

    public final StackHeaderToolbarUpdate<String> component1() {
        return this.title;
    }

    public final StackHeaderToolbarUpdate<Integer> component10() {
        return this.iconTintColorFocused;
    }

    public final StackHeaderToolbarUpdate<Integer> component11() {
        return this.iconTintColorDisabled;
    }

    /* renamed from: component12, reason: from getter */
    public final Boolean getChecked() {
        return this.checked;
    }

    public final StackHeaderToolbarUpdate<String> component13() {
        return this.menuTitle;
    }

    public final StackHeaderToolbarUpdate<String> component2() {
        return this.titleCondensed;
    }

    public final StackHeaderToolbarUpdate<String> component3() {
        return this.tooltipText;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getHidden() {
        return this.hidden;
    }

    /* renamed from: component5, reason: from getter */
    public final Boolean getDisabled() {
        return this.disabled;
    }

    /* renamed from: component6, reason: from getter */
    public final StackHeaderToolbarMenuItemShowAsAction getShowAsAction() {
        return this.showAsAction;
    }

    public final StackHeaderToolbarUpdate<Drawable> component7() {
        return this.icon;
    }

    public final StackHeaderToolbarUpdate<Integer> component8() {
        return this.iconTintColorNormal;
    }

    public final StackHeaderToolbarUpdate<Integer> component9() {
        return this.iconTintColorPressed;
    }

    public final StackHeaderToolbarMenuElementOptions copy(StackHeaderToolbarUpdate<String> title, StackHeaderToolbarUpdate<String> titleCondensed, StackHeaderToolbarUpdate<String> tooltipText, Boolean hidden, Boolean disabled, StackHeaderToolbarMenuItemShowAsAction showAsAction, StackHeaderToolbarUpdate<? extends Drawable> icon, StackHeaderToolbarUpdate<Integer> iconTintColorNormal, StackHeaderToolbarUpdate<Integer> iconTintColorPressed, StackHeaderToolbarUpdate<Integer> iconTintColorFocused, StackHeaderToolbarUpdate<Integer> iconTintColorDisabled, Boolean checked, StackHeaderToolbarUpdate<String> menuTitle) {
        return new StackHeaderToolbarMenuElementOptions(title, titleCondensed, tooltipText, hidden, disabled, showAsAction, icon, iconTintColorNormal, iconTintColorPressed, iconTintColorFocused, iconTintColorDisabled, checked, menuTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StackHeaderToolbarMenuElementOptions)) {
            return false;
        }
        StackHeaderToolbarMenuElementOptions stackHeaderToolbarMenuElementOptions = (StackHeaderToolbarMenuElementOptions) other;
        return Intrinsics.areEqual(this.title, stackHeaderToolbarMenuElementOptions.title) && Intrinsics.areEqual(this.titleCondensed, stackHeaderToolbarMenuElementOptions.titleCondensed) && Intrinsics.areEqual(this.tooltipText, stackHeaderToolbarMenuElementOptions.tooltipText) && Intrinsics.areEqual(this.hidden, stackHeaderToolbarMenuElementOptions.hidden) && Intrinsics.areEqual(this.disabled, stackHeaderToolbarMenuElementOptions.disabled) && this.showAsAction == stackHeaderToolbarMenuElementOptions.showAsAction && Intrinsics.areEqual(this.icon, stackHeaderToolbarMenuElementOptions.icon) && Intrinsics.areEqual(this.iconTintColorNormal, stackHeaderToolbarMenuElementOptions.iconTintColorNormal) && Intrinsics.areEqual(this.iconTintColorPressed, stackHeaderToolbarMenuElementOptions.iconTintColorPressed) && Intrinsics.areEqual(this.iconTintColorFocused, stackHeaderToolbarMenuElementOptions.iconTintColorFocused) && Intrinsics.areEqual(this.iconTintColorDisabled, stackHeaderToolbarMenuElementOptions.iconTintColorDisabled) && Intrinsics.areEqual(this.checked, stackHeaderToolbarMenuElementOptions.checked) && Intrinsics.areEqual(this.menuTitle, stackHeaderToolbarMenuElementOptions.menuTitle);
    }

    public int hashCode() {
        StackHeaderToolbarUpdate<String> stackHeaderToolbarUpdate = this.title;
        int hashCode = (stackHeaderToolbarUpdate == null ? 0 : stackHeaderToolbarUpdate.hashCode()) * 31;
        StackHeaderToolbarUpdate<String> stackHeaderToolbarUpdate2 = this.titleCondensed;
        int hashCode2 = (hashCode + (stackHeaderToolbarUpdate2 == null ? 0 : stackHeaderToolbarUpdate2.hashCode())) * 31;
        StackHeaderToolbarUpdate<String> stackHeaderToolbarUpdate3 = this.tooltipText;
        int hashCode3 = (hashCode2 + (stackHeaderToolbarUpdate3 == null ? 0 : stackHeaderToolbarUpdate3.hashCode())) * 31;
        Boolean bool = this.hidden;
        int hashCode4 = (hashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.disabled;
        int hashCode5 = (hashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        StackHeaderToolbarMenuItemShowAsAction stackHeaderToolbarMenuItemShowAsAction = this.showAsAction;
        int hashCode6 = (hashCode5 + (stackHeaderToolbarMenuItemShowAsAction == null ? 0 : stackHeaderToolbarMenuItemShowAsAction.hashCode())) * 31;
        StackHeaderToolbarUpdate<Drawable> stackHeaderToolbarUpdate4 = this.icon;
        int hashCode7 = (hashCode6 + (stackHeaderToolbarUpdate4 == null ? 0 : stackHeaderToolbarUpdate4.hashCode())) * 31;
        StackHeaderToolbarUpdate<Integer> stackHeaderToolbarUpdate5 = this.iconTintColorNormal;
        int hashCode8 = (hashCode7 + (stackHeaderToolbarUpdate5 == null ? 0 : stackHeaderToolbarUpdate5.hashCode())) * 31;
        StackHeaderToolbarUpdate<Integer> stackHeaderToolbarUpdate6 = this.iconTintColorPressed;
        int hashCode9 = (hashCode8 + (stackHeaderToolbarUpdate6 == null ? 0 : stackHeaderToolbarUpdate6.hashCode())) * 31;
        StackHeaderToolbarUpdate<Integer> stackHeaderToolbarUpdate7 = this.iconTintColorFocused;
        int hashCode10 = (hashCode9 + (stackHeaderToolbarUpdate7 == null ? 0 : stackHeaderToolbarUpdate7.hashCode())) * 31;
        StackHeaderToolbarUpdate<Integer> stackHeaderToolbarUpdate8 = this.iconTintColorDisabled;
        int hashCode11 = (hashCode10 + (stackHeaderToolbarUpdate8 == null ? 0 : stackHeaderToolbarUpdate8.hashCode())) * 31;
        Boolean bool3 = this.checked;
        int hashCode12 = (hashCode11 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        StackHeaderToolbarUpdate<String> stackHeaderToolbarUpdate9 = this.menuTitle;
        return hashCode12 + (stackHeaderToolbarUpdate9 != null ? stackHeaderToolbarUpdate9.hashCode() : 0);
    }

    public String toString() {
        return "StackHeaderToolbarMenuElementOptions(title=" + this.title + ", titleCondensed=" + this.titleCondensed + ", tooltipText=" + this.tooltipText + ", hidden=" + this.hidden + ", disabled=" + this.disabled + ", showAsAction=" + this.showAsAction + ", icon=" + this.icon + ", iconTintColorNormal=" + this.iconTintColorNormal + ", iconTintColorPressed=" + this.iconTintColorPressed + ", iconTintColorFocused=" + this.iconTintColorFocused + ", iconTintColorDisabled=" + this.iconTintColorDisabled + ", checked=" + this.checked + ", menuTitle=" + this.menuTitle + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StackHeaderToolbarMenuElementOptions(StackHeaderToolbarUpdate<String> stackHeaderToolbarUpdate, StackHeaderToolbarUpdate<String> stackHeaderToolbarUpdate2, StackHeaderToolbarUpdate<String> stackHeaderToolbarUpdate3, Boolean bool, Boolean bool2, StackHeaderToolbarMenuItemShowAsAction stackHeaderToolbarMenuItemShowAsAction, StackHeaderToolbarUpdate<? extends Drawable> stackHeaderToolbarUpdate4, StackHeaderToolbarUpdate<Integer> stackHeaderToolbarUpdate5, StackHeaderToolbarUpdate<Integer> stackHeaderToolbarUpdate6, StackHeaderToolbarUpdate<Integer> stackHeaderToolbarUpdate7, StackHeaderToolbarUpdate<Integer> stackHeaderToolbarUpdate8, Boolean bool3, StackHeaderToolbarUpdate<String> stackHeaderToolbarUpdate9) {
        this.title = stackHeaderToolbarUpdate;
        this.titleCondensed = stackHeaderToolbarUpdate2;
        this.tooltipText = stackHeaderToolbarUpdate3;
        this.hidden = bool;
        this.disabled = bool2;
        this.showAsAction = stackHeaderToolbarMenuItemShowAsAction;
        this.icon = stackHeaderToolbarUpdate4;
        this.iconTintColorNormal = stackHeaderToolbarUpdate5;
        this.iconTintColorPressed = stackHeaderToolbarUpdate6;
        this.iconTintColorFocused = stackHeaderToolbarUpdate7;
        this.iconTintColorDisabled = stackHeaderToolbarUpdate8;
        this.checked = bool3;
        this.menuTitle = stackHeaderToolbarUpdate9;
    }

    public /* synthetic */ StackHeaderToolbarMenuElementOptions(StackHeaderToolbarUpdate stackHeaderToolbarUpdate, StackHeaderToolbarUpdate stackHeaderToolbarUpdate2, StackHeaderToolbarUpdate stackHeaderToolbarUpdate3, Boolean bool, Boolean bool2, StackHeaderToolbarMenuItemShowAsAction stackHeaderToolbarMenuItemShowAsAction, StackHeaderToolbarUpdate stackHeaderToolbarUpdate4, StackHeaderToolbarUpdate stackHeaderToolbarUpdate5, StackHeaderToolbarUpdate stackHeaderToolbarUpdate6, StackHeaderToolbarUpdate stackHeaderToolbarUpdate7, StackHeaderToolbarUpdate stackHeaderToolbarUpdate8, Boolean bool3, StackHeaderToolbarUpdate stackHeaderToolbarUpdate9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : stackHeaderToolbarUpdate, (i & 2) != 0 ? null : stackHeaderToolbarUpdate2, (i & 4) != 0 ? null : stackHeaderToolbarUpdate3, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : bool2, (i & 32) != 0 ? null : stackHeaderToolbarMenuItemShowAsAction, stackHeaderToolbarUpdate4, stackHeaderToolbarUpdate5, stackHeaderToolbarUpdate6, stackHeaderToolbarUpdate7, stackHeaderToolbarUpdate8, (i & 2048) != 0 ? null : bool3, (i & 4096) != 0 ? null : stackHeaderToolbarUpdate9);
    }

    public final StackHeaderToolbarUpdate<String> getTitle() {
        return this.title;
    }

    public final StackHeaderToolbarUpdate<String> getTitleCondensed() {
        return this.titleCondensed;
    }

    public final StackHeaderToolbarUpdate<String> getTooltipText() {
        return this.tooltipText;
    }

    public final Boolean getHidden() {
        return this.hidden;
    }

    public final Boolean getDisabled() {
        return this.disabled;
    }

    public final StackHeaderToolbarMenuItemShowAsAction getShowAsAction() {
        return this.showAsAction;
    }

    public final StackHeaderToolbarUpdate<Drawable> getIcon() {
        return this.icon;
    }

    public final StackHeaderToolbarUpdate<Integer> getIconTintColorNormal() {
        return this.iconTintColorNormal;
    }

    public final StackHeaderToolbarUpdate<Integer> getIconTintColorPressed() {
        return this.iconTintColorPressed;
    }

    public final StackHeaderToolbarUpdate<Integer> getIconTintColorFocused() {
        return this.iconTintColorFocused;
    }

    public final StackHeaderToolbarUpdate<Integer> getIconTintColorDisabled() {
        return this.iconTintColorDisabled;
    }

    public final Boolean getChecked() {
        return this.checked;
    }

    public final StackHeaderToolbarUpdate<String> getMenuTitle() {
        return this.menuTitle;
    }

    public final boolean getRequiresIconTintColorUpdate() {
        return (this.iconTintColorNormal == null && this.iconTintColorPressed == null && this.iconTintColorFocused == null && this.iconTintColorDisabled == null) ? false : true;
    }
}
