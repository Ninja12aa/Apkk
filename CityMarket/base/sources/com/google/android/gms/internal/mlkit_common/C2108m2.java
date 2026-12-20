package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2108m2 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2108m2 f18858a = new C2108m2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G7.c f18859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G7.c f18860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G7.c f18861d;

    static {
        G7.c.b bVar = new G7.c.b("modelType");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        f18859b = androidx.camera.camera2.pipe.internal.j.h(c2203x, bVar);
        G7.c.b bVar2 = new G7.c.b("isDownloaded");
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        f18860c = androidx.camera.camera2.pipe.internal.j.h(c2203x2, bVar2);
        G7.c.b bVar3 = new G7.c.b("modelName");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 3;
        f18861d = androidx.camera.camera2.pipe.internal.j.h(c2203x3, bVar3);
    }

    private C2108m2() {
    }

    @Override // G7.a
    public final void encode(Object obj, G7.e eVar) {
        C2173t5 c2173t5 = (C2173t5) obj;
        G7.e eVar2 = eVar;
        eVar2.add(f18859b, c2173t5.f18939a);
        eVar2.add(f18860c, c2173t5.f18940b);
        eVar2.add(f18861d, (Object) null);
    }
}
