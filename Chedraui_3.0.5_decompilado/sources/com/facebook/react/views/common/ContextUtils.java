package com.facebook.react.views.common;

import android.content.Context;
import android.content.ContextWrapper;

/* loaded from: classes.dex */
public class ContextUtils {
    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
    
        r2 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> T findContextOfType(Context context, Class<? extends T> cls) {
        Object obj;
        Context baseContext;
        while (!cls.isInstance(obj)) {
            if (!(obj instanceof ContextWrapper) || obj == (baseContext = obj.getBaseContext())) {
                return null;
            }
            obj = (T) baseContext;
        }
        return (T) obj;
    }
}
