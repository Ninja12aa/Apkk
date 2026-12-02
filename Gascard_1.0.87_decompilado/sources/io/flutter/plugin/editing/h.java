package io.flutter.plugin.editing;

import android.os.Build;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import f5.C0966G;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final InputMethodManager f7851a;

    /* renamed from: b, reason: collision with root package name */
    public final View f7852b;

    public h(View view, InputMethodManager inputMethodManager, C0966G c0966g) {
        if (Build.VERSION.SDK_INT >= 33) {
            view.setAutoHandwritingEnabled(false);
        }
        this.f7852b = view;
        this.f7851a = inputMethodManager;
        c0966g.f7508a = this;
    }

    public final boolean a() {
        if (Build.VERSION.SDK_INT >= 34 && this.f7851a.isStylusHandwritingAvailable()) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        return this.f7851a.isStylusHandwritingAvailable();
    }

    public final void c() {
        this.f7851a.startStylusHandwriting(this.f7852b);
    }
}
