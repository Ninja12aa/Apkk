package androidx.lifecycle;

import android.os.Bundle;

/* loaded from: classes.dex */
public final /* synthetic */ class O implements b1.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6135a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6136b;

    public /* synthetic */ O(int i5, Object obj) {
        this.f6135a = i5;
        this.f6136b = obj;
    }

    @Override // b1.d
    public final Bundle a() {
        switch (this.f6135a) {
            case 0:
                return P.a((P) this.f6136b);
            default:
                return e.m.a((androidx.fragment.app.M) this.f6136b);
        }
    }
}
