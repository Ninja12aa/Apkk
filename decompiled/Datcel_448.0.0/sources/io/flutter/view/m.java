package io.flutter.view;

import android.view.View;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final View f13000a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13001b;

    public m(View view, int i9) {
        this.f13000a = view;
        this.f13001b = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f13001b == mVar.f13001b && this.f13000a.equals(mVar.f13000a);
    }

    public final int hashCode() {
        return ((this.f13000a.hashCode() + 31) * 31) + this.f13001b;
    }
}
