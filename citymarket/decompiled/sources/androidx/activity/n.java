package androidx.activity;

import android.view.View;

/* loaded from: classes.dex */
public abstract class n {
    public static final void a(View view, l lVar) {
        aa.k.f(view, "<this>");
        aa.k.f(lVar, "onBackPressedDispatcherOwner");
        view.setTag(m.f916a, lVar);
    }
}
