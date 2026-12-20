package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2135p2 implements G7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2135p2 f18894a = new C2135p2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G7.c f18895b;

    static {
        G7.c.b bVar = new G7.c.b("api");
        C2203x c2203x = new C2203x();
        c2203x.f19104a = 1;
        f18895b = androidx.camera.camera2.pipe.internal.j.h(c2203x, bVar);
    }

    private C2135p2() {
    }

    @Override // G7.a
    public final void encode(Object obj, G7.e eVar) {
        eVar.add(f18895b, ((C2218y5) obj).f19119a);
    }
}
