package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1704j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1688i2 f18085a;

    private C1704j2(zzaig zzaigVar, Object obj, zzaig zzaigVar2, Object obj2) {
        this.f18085a = new C1688i2(zzaigVar, "", zzaigVar2, obj2);
    }

    public static C1704j2 a(zzaig zzaigVar, zzaig zzaigVar2, Object obj) {
        return new C1704j2(zzaigVar, "", zzaigVar2, obj);
    }

    public static void b(AbstractC1923w1 abstractC1923w1, C1688i2 c1688i2, Object obj, Object obj2) {
        F1.d(abstractC1923w1, c1688i2.f18056a, 1, obj);
        F1.d(abstractC1923w1, c1688i2.f18057b, 2, obj2);
    }

    public static int c(C1688i2 c1688i2, Object obj, Object obj2) {
        return F1.e(c1688i2.f18057b, 2, obj2) + F1.e(c1688i2.f18056a, 1, obj);
    }

    public final int d(int i10, Object obj, Object obj2) {
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i10 << 3) * 9;
        int iC = c(this.f18085a, obj, obj2);
        return ((352 - iNumberOfLeadingZeros) >>> 6) + (androidx.camera.camera2.pipe.internal.j.c(iC, 9, 352) >>> 6) + iC;
    }

    public final C1688i2 e() {
        return this.f18085a;
    }
}
