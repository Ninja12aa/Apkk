package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class O1 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O1 f18700a = new O1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G7.c f18701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G7.c f18702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G7.c f18703d;

    static {
        G7.c.b bVar = new G7.c.b("modelType");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        f18701b = androidx.camera.camera2.pipe.internal.j.h(c2203x, bVar);
        G7.c.b bVar2 = new G7.c.b("isSuccessful");
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        f18702c = androidx.camera.camera2.pipe.internal.j.h(c2203x2, bVar2);
        G7.c.b bVar3 = new G7.c.b("modelName");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 3;
        f18703d = androidx.camera.camera2.pipe.internal.j.h(c2203x3, bVar3);
    }

    private O1() {
    }

    @Override // G7.a
    public final void encode(Object obj, G7.e eVar) {
        X4 x10 = (X4) obj;
        G7.e eVar2 = eVar;
        eVar2.add(f18701b, x10.f18745a);
        eVar2.add(f18702c, x10.f18746b);
        eVar2.add(f18703d, (Object) null);
    }
}
