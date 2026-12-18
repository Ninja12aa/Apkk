package androidx.activity;

import android.view.View;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class o {
    public static final void a(View view, OnBackPressedDispatcherOwner onBackPressedDispatcherOwner) {
        s5.h.f(view, "<this>");
        s5.h.f(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(m.f544b, onBackPressedDispatcherOwner);
    }
}
