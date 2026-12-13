package io.flutter.plugin.platform;

import C0.M;
import H1.E;
import android.view.View;

/* loaded from: classes.dex */
public final class e implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f12782a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f12783b;

    public e(E e9, View view) {
        this.f12783b = e9;
        this.f12782a = view;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i9) {
        this.f12782a.post(new M(this, i9, 3));
    }
}
