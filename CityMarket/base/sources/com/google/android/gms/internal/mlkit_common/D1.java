package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2019d f18593a = new C2019d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f18594b;

    private D1() {
    }

    public /* synthetic */ D1(C2011c1 c2011c1) {
    }

    public final F2 a() {
        if (this.f18594b == null) {
            throw new NullPointerException("Must call internal() or external() when building a SourcePolicy.");
        }
        boolean zBooleanValue = this.f18594b.booleanValue();
        C2019d c2019d = this.f18593a;
        c2019d.f18659c = true;
        Object[] objArr = c2019d.f18657a;
        int i10 = c2019d.f18658b;
        C2029e c2029e = AbstractC2049g.f18809b;
        return new F2(zBooleanValue, false, i10 == 0 ? C2105m.f18854e : new C2105m(objArr, i10), null);
    }
}
