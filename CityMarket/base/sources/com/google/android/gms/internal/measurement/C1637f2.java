package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1637f2 {
    public static final Y1 a(long j10, Object obj) {
        Y1 y10 = (Y1) T2.l(j10, obj);
        if (y10.zza()) {
            return y10;
        }
        int size = y10.size();
        Y1 y1U0 = y10.U0(size == 0 ? 10 : size + size);
        T2.m(j10, obj, y1U0);
        return y1U0;
    }
}
