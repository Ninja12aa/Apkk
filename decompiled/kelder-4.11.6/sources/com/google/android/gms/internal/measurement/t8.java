package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public final class t8 extends v8 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v8 f7583c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v8 f7584d;

    public t8(v8 v8Var, v8 v8Var2) {
        this.f7583c = v8Var;
        this.f7584d = v8Var2;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    public final void a() {
        v8 v8Var = this.f7584d;
        try {
            this.f7583c.a();
        } finally {
            v8Var.a();
        }
    }
}
