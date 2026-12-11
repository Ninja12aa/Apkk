package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.viewmanagers.RNSStackHeaderConfigAndroidManagerInterface;

/* loaded from: classes2.dex */
public class RNSStackHeaderConfigAndroidManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSStackHeaderConfigAndroidManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSStackHeaderConfigAndroidManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* renamed from: setProperty */
    public void kotlinCompat$setProperty(T t, String str, Object obj) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1726194350:
                if (str.equals("transparent")) {
                    c = 0;
                    break;
                }
                break;
            case -1635632637:
                if (str.equals("backButtonHidden")) {
                    c = 1;
                    break;
                }
                break;
            case -1351025853:
                if (str.equals("scrollFlagSnap")) {
                    c = 2;
                    break;
                }
                break;
            case -1265371130:
                if (str.equals("scrollFlagScroll")) {
                    c = 3;
                    break;
                }
                break;
            case -1217487446:
                if (str.equals(ViewProps.HIDDEN)) {
                    c = 4;
                    break;
                }
                break;
            case -1149435991:
                if (str.equals("backButtonDrawableIconResourceName")) {
                    c = 5;
                    break;
                }
                break;
            case -1116497648:
                if (str.equals("scrollFlagExitUntilCollapsed")) {
                    c = 6;
                    break;
                }
                break;
            case -638202514:
                if (str.equals("scrollFlagEnterAlways")) {
                    c = 7;
                    break;
                }
                break;
            case -166071306:
                if (str.equals("backButtonTintColorNormal")) {
                    c = '\b';
                    break;
                }
                break;
            case 3575610:
                if (str.equals("type")) {
                    c = '\t';
                    break;
                }
                break;
            case 110371416:
                if (str.equals("title")) {
                    c = '\n';
                    break;
                }
                break;
            case 358792301:
                if (str.equals("toolbarMenuGroupDividerEnabled")) {
                    c = 11;
                    break;
                }
                break;
            case 623064648:
                if (str.equals("backButtonTintColorFocused")) {
                    c = '\f';
                    break;
                }
                break;
            case 944955529:
                if (str.equals("scrollFlagEnterAlwaysCollapsed")) {
                    c = '\r';
                    break;
                }
                break;
            case 995841779:
                if (str.equals("backButtonTintColorPressed")) {
                    c = 14;
                    break;
                }
                break;
            case 1783433897:
                if (str.equals("backButtonImageIconResource")) {
                    c = 15;
                    break;
                }
                break;
            case 1815601018:
                if (str.equals("toolbarMenu")) {
                    c = 16;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setTransparent(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 1:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setBackButtonHidden(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 2:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setScrollFlagSnap(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 3:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setScrollFlagScroll(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 4:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setHidden(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 5:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setBackButtonDrawableIconResourceName(t, obj != null ? (String) obj : null);
                break;
            case 6:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setScrollFlagExitUntilCollapsed(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 7:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setScrollFlagEnterAlways(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '\b':
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setBackButtonTintColorNormal(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case '\t':
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setType(t, (String) obj);
                break;
            case '\n':
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setTitle(t, obj != null ? (String) obj : null);
                break;
            case 11:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setToolbarMenuGroupDividerEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '\f':
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setBackButtonTintColorFocused(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case '\r':
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setScrollFlagEnterAlwaysCollapsed(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 14:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setBackButtonTintColorPressed(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case 15:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setBackButtonImageIconResource(t, (ReadableMap) obj);
                break;
            case 16:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setToolbarMenu(t, new DynamicFromObject(obj));
                break;
            default:
                super.kotlinCompat$setProperty(t, str, obj);
                break;
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* renamed from: receiveCommand */
    public void kotlinCompat$receiveCommand(T t, String str, ReadableArray readableArray) {
        str.hashCode();
        if (str.equals("setToolbarMenuElementOptions")) {
            ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setToolbarMenuElementOptions(t, readableArray.getString(0), readableArray.getArray(1));
        }
    }
}
