package io.flutter.view;

import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final View f8461a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8462b;

    public q(View view, int i6) {
        this.f8461a = view;
        this.f8462b = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (this.f8462b == qVar.f8462b && this.f8461a.equals(qVar.f8461a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f8461a.hashCode() + 31) * 31) + this.f8462b;
    }
}
