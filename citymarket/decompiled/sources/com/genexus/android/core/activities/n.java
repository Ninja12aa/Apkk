package com.genexus.android.core.activities;

import android.app.Activity;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    private static WeakHashMap f6639a = new WeakHashMap();

    public static Object a(Activity activity, String str) {
        x3.l lVar = (x3.l) f6639a.get(activity);
        if (lVar != null) {
            return lVar.get(str);
        }
        return null;
    }

    public static void b(Activity activity, String str, Object obj) {
        x3.l lVar = (x3.l) f6639a.get(activity);
        if (lVar == null) {
            lVar = new x3.l();
            f6639a.put(activity, lVar);
        }
        lVar.put(str, obj);
    }
}
