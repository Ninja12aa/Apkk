package androidx.activity;

import android.view.View;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class o {
    public static final void a(View view, OnBackPressedDispatcherOwner onBackPressedDispatcherOwner) {
        s5.h.f(view, "<this>");
        s5.h.f(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(m.f544b, onBackPressedDispatcherOwner);
    }
}
