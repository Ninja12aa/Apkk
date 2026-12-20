package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class R6 implements Q6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S5.p6 f17668b;

    public R6(S5.p6 p6Var) {
        this.f17668b = p6Var;
    }

    @Override // com.google.android.gms.internal.measurement.Q6
    public final void a(String str, String str2) {
        b(1, str, "param_dropped_count", str2);
    }

    public final void b(int i10, String str, String str2, String str3) {
        String str4 = str == null ? "" : str;
        G6 g10 = this.f17668b.f7507c;
        S5.p6.V(g10);
        g10.R(str4, str2, str3 == null ? "" : str3, i10, 0L);
    }
}
