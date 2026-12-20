package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2206x2 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2206x2 f19107a = new C2206x2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G7.c f19108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G7.c f19109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G7.c f19110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final G7.c f19111e;

    static {
        G7.c.b bVar = new G7.c.b("modelInfo");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        f19108b = androidx.camera.camera2.pipe.internal.j.h(c2203x, bVar);
        G7.c.b bVar2 = new G7.c.b("initialDownloadConditions");
        C2203x c2203x2 = new C2203x();
        c2203x2.f19104a = 2;
        f19109c = androidx.camera.camera2.pipe.internal.j.h(c2203x2, bVar2);
        G7.c.b bVar3 = new G7.c.b("updateDownloadConditions");
        C2203x c2203x3 = new C2203x();
        c2203x3.f19104a = 3;
        f19110d = androidx.camera.camera2.pipe.internal.j.h(c2203x3, bVar3);
        G7.c.b bVar4 = new G7.c.b("isModelUpdateEnabled");
        C2203x c2203x4 = new C2203x();
        c2203x4.f19104a = 4;
        f19111e = androidx.camera.camera2.pipe.internal.j.h(c2203x4, bVar4);
    }

    private C2206x2() {
    }

    @Override // G7.a
    public final void encode(Object obj, G7.e eVar) {
        G7.e eVar2 = eVar;
        eVar2.add(f19108b, ((Q5) obj).f18714a);
        eVar2.add(f19109c, (Object) null);
        eVar2.add(f19110d, (Object) null);
        eVar2.add(f19111e, (Object) null);
    }
}
