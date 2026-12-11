package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSFormSheetHostManagerInterface;

/* loaded from: classes2.dex */
public class RNSFormSheetHostManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSFormSheetHostManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSFormSheetHostManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* renamed from: setProperty */
    public void kotlinCompat$setProperty(T t, String str, Object obj) {
        char c;
        str.hashCode();
        switch (str.hashCode()) {
            case -1887691039:
                if (str.equals("largestUndimmedDetentIndex")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1180237164:
                if (str.equals("isOpen")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -582508952:
                if (str.equals("preferredCornerRadius")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -166356101:
                if (str.equals("preventNativeDismiss")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 490025029:
                if (str.equals("prefersScrollingExpandsWhenScrolledToEdge")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 595595083:
                if (str.equals("nativeContainerBackgroundColor")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1275407218:
                if (str.equals("prefersGrabberVisible")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 1557845883:
                if (str.equals("detents")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 1699490262:
                if (str.equals("initialDetentIndex")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                ((RNSFormSheetHostManagerInterface) this.mViewManager).setLargestUndimmedDetentIndex(t, obj != null ? ((Double) obj).intValue() : -1);
                break;
            case 1:
                ((RNSFormSheetHostManagerInterface) this.mViewManager).setIsOpen(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 2:
                ((RNSFormSheetHostManagerInterface) this.mViewManager).setPreferredCornerRadius(t, obj == null ? -1.0f : ((Double) obj).floatValue());
                break;
            case 3:
                ((RNSFormSheetHostManagerInterface) this.mViewManager).setPreventNativeDismiss(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 4:
                ((RNSFormSheetHostManagerInterface) this.mViewManager).setPrefersScrollingExpandsWhenScrolledToEdge(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 5:
                ((RNSFormSheetHostManagerInterface) this.mViewManager).setNativeContainerBackgroundColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case 6:
                ((RNSFormSheetHostManagerInterface) this.mViewManager).setPrefersGrabberVisible(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 7:
                ((RNSFormSheetHostManagerInterface) this.mViewManager).setDetents(t, (ReadableArray) obj);
                break;
            case '\b':
                ((RNSFormSheetHostManagerInterface) this.mViewManager).setInitialDetentIndex(t, obj != null ? ((Double) obj).intValue() : 0);
                break;
            default:
                super.kotlinCompat$setProperty(t, str, obj);
                break;
        }
    }
}
