package com.facebook.react.uimanager;

import android.view.View;
import com.facebook.infer.annotation.Assertions;

/* loaded from: classes.dex */
public class RootViewUtil {
    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
    
        r1 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static RootView getRootView(View view) {
        View view2;
        while (!(view2 instanceof RootView)) {
            Object parent = view2.getParent();
            if (parent == null) {
                return null;
            }
            Assertions.assertCondition(parent instanceof View);
            view2 = (View) parent;
        }
        return (RootView) view2;
    }
}
