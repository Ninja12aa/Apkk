package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1610d9 extends O1 implements InterfaceC1823q2 {
    private static final C1610d9 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C1610d9 c1610d9 = new C1610d9();
        zzg = c1610d9;
        O1.t(C1610d9.class, c1610d9);
    }

    private C1610d9() {
    }

    public static C1610d9 A() {
        return zzg;
    }

    public static Z8 z() {
        return (Z8) zzg.o();
    }

    public final /* synthetic */ void B(zzkp zzkpVar) {
        this.zze = zzkpVar.zza();
        this.zzb |= 2;
    }

    public final int D() {
        int i10;
        int i11 = this.zzd;
        if (i11 != 0) {
            i10 = 2;
            if (i11 != 1) {
                if (i11 != 2) {
                    i10 = 4;
                    if (i11 != 3) {
                        i10 = i11 != 4 ? 0 : 5;
                    }
                } else {
                    i10 = 3;
                }
            }
        } else {
            i10 = 1;
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0017 A[PHI: r3
      0x0017: PHI (r3v1 int) = (r3v0 int), (r3v2 int) binds: [B:7:0x0009, B:11:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    public final int E() {
        int i10;
        int i11 = this.zzf;
        if (i11 != 0) {
            i10 = 2;
            if (i11 != 1) {
                int i12 = 3;
                if (i11 != 2) {
                    i10 = 4;
                    if (i11 != 3) {
                        i12 = 5;
                        if (i11 != 4) {
                            i10 = i11 != 5 ? 0 : 6;
                        } else {
                            i10 = i12;
                        }
                    }
                } else {
                    i10 = i12;
                }
            }
        } else {
            i10 = 1;
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    public final /* synthetic */ void F(int i10) {
        this.zzd = i10 - 1;
        this.zzb |= 1;
    }

    public final /* synthetic */ void G(int i10) {
        this.zzf = i10 - 1;
        this.zzb |= 4;
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C1593c9.f17941a, "zze", C1559a9.f17879a, "zzf", C1576b9.f17908a});
        }
        if (i11 == 3) {
            return new C1610d9();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new Z8(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(C1610d9.class);
    }

    public final zzkp y() {
        zzkp zzkpVarZzb = zzkp.zzb(this.zze);
        return zzkpVarZzb == null ? zzkp.CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN : zzkpVarZzb;
    }
}
