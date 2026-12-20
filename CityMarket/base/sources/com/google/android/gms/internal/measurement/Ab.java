package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Ab extends O1 implements InterfaceC1823q2 {
    private static final Ab zzf;
    private int zzb;
    private Y1 zzd = A2.f17269e;
    private String zze = "";

    static {
        Ab ab2 = new Ab();
        zzf = ab2;
        O1.t(Ab.class, ab2);
    }

    private Ab() {
    }

    public static Ab z() {
        return zzf;
    }

    public final void A(String str) {
        Y1 y10 = this.zzd;
        if (!y10.zza()) {
            this.zzd = androidx.camera.camera2.pipe.internal.j.i(y10);
        }
        this.zzd.add("");
    }

    public final /* synthetic */ void B(String str) {
        this.zzb |= 1;
        this.zze = "";
    }

    @Override // com.google.android.gms.internal.measurement.O1
    public final Object x(int i10) {
        int i11 = i10 - 1;
        if (i11 == 2) {
            return new B2(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i11 == 3) {
            return new Ab();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1984zb(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            return null;
        }
        return O1.r(Ab.class);
    }

    public final List y() {
        return this.zzd;
    }
}
