package com.genexus.android.core.activities;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import x2.h1;

/* loaded from: classes.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    private static final ArrayList f6602a = new ArrayList();

    public static void a(c0 c0Var) {
        f6602a.add(c0Var);
    }

    public static boolean b(h1 h1Var, Intent intent, r3.b bVar) {
        Iterator it = f6602a.iterator();
        while (it.hasNext()) {
            if (((c0) it.next()).a(h1Var, intent, bVar)) {
                return true;
            }
        }
        return false;
    }
}
