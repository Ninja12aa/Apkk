package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1912v7 extends O1 implements InterfaceC1823q2 {
    private static final C1912v7 zzi;
    private int zzb;
    private boolean zze;
    private long zzg;
    private long zzh;
    private String zzd = "";
    private String zzf = "";

    static {
        C1912v7 c1912v7 = new C1912v7();
        zzi = c1912v7;
        O1.t(C1912v7.class, c1912v7);
    }

    private C1912v7() {
    }

    public static C1895u7 y() {
        return (C1895u7) zzi.o();
    }

    public final /* synthetic */ void A() {
        this.zzb |= 2;
        this.zze = true;
    }

    public final /* synthetic */ void B(String str) {
        this.zzb |= 4;
        this.zzf = str;
    }

    public final /* synthetic */ void C(long j10) {
        this.zzb |= 8;
        this.zzg = j10;
    }

    public final /* synthetic */ void D(long j10) {
        this.zzb |= 16;
        this.zzh = j10;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဂ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new C1912v7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1895u7(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1912v7.class);
    }

    public final /* synthetic */ void z(String str) {
        this.zzb |= 1;
        this.zzd = str;
    }
}
