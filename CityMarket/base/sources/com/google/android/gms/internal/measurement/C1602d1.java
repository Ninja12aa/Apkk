package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1602d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f17951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f17952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A1 f17953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17954e;

    public C1602d1() {
        A1 a10 = A1.f17265b;
        int i10 = C1585c1.f17929a;
        this.f17953d = A1.f17266c;
    }

    public C1602d1(A1 a10) {
        a10.getClass();
        this.f17953d = a10;
    }

    public static /* synthetic */ String a(int i10, int i11, byte b10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + b10 + String.valueOf(i10).length());
        sb2.append(str);
        sb2.append(i11);
        sb2.append(str2);
        sb2.append(i10);
        return sb2.toString();
    }
}
