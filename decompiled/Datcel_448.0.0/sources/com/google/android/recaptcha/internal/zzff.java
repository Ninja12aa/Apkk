package com.google.android.recaptcha.internal;

import P7.p;
import Q7.E;
import o4.AbstractC1032b;
import x7.InterfaceC1495d;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class zzff {
    private final InterfaceC1495d zza;
    private final InterfaceC1495d zzb;
    private final InterfaceC1495d zzc;

    public zzff() {
        int i9 = zzav.zza;
        this.zza = AbstractC1032b.D(zzfc.zza);
        this.zzb = AbstractC1032b.D(zzfd.zza);
        this.zzc = AbstractC1032b.D(zzfe.zza);
    }

    public static final /* synthetic */ zzfk zzb(zzff zzffVar) {
        return (zzfk) zzffVar.zza.getValue();
    }

    public static /* synthetic */ Object zze(zzff zzffVar, zzsc zzscVar, zzek zzekVar, InterfaceC1572f interfaceC1572f) {
        try {
            String zzl = zzscVar.zzl();
            String zzM = zzscVar.zzM();
            zzaq zzf = zzffVar.zzf();
            String str = null;
            if (zzf != null && zzf.zzd(zzM)) {
                zzen zzf2 = zzekVar.zzf(25);
                try {
                    String zza = zzffVar.zzf().zza(zzM);
                    if (zza != null) {
                        zzf2.zza();
                        str = zza;
                    }
                } catch (Exception e9) {
                    zzf2.zzb(new zzbd(zzbb.zzk, zzba.zzR, e9.getMessage()));
                }
                zzf2.zzb(new zzbd(zzbb.zzk, zzba.zzS, null));
            }
            if (str == null) {
                zzaq zzf3 = zzffVar.zzf();
                if (zzf3 != null) {
                    zzf3.zzb();
                }
                zzen zzf4 = zzekVar.zzf(23);
                try {
                    str = zzffVar.zzg().zzb(zzl);
                    zzf4.zza();
                    zzen zzf5 = zzekVar.zzf(24);
                    try {
                        zzaq zzf6 = zzffVar.zzf();
                        if (zzf6 != null) {
                            zzf6.zzc(zzM, str);
                        }
                        zzf5.zza();
                    } catch (Exception e10) {
                        zzf5.zzb(new zzbd(zzbb.zzk, zzba.zzT, e10.getMessage()));
                    }
                } catch (zzbd e11) {
                    zzf4.zzb(e11);
                    throw e11;
                }
            }
            return p.C(zzscVar.zzk(), "JAVASCRIPT_TAG", str);
        } catch (Exception e12) {
            if (e12 instanceof zzbd) {
                throw e12;
            }
            throw new zzbd(zzbb.zzb, zzba.zzL, e12.getMessage());
        }
    }

    private final zzaq zzf() {
        return (zzaq) this.zzb.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzey zzg() {
        return (zzey) this.zzc.getValue();
    }

    public final Object zzc(String str, zzto zztoVar, InterfaceC1572f interfaceC1572f) {
        return E.e(new zzfb(this, str, zztoVar, null), interfaceC1572f);
    }

    public final Object zzd(zzsc zzscVar, zzek zzekVar, InterfaceC1572f interfaceC1572f) {
        return zze(this, zzscVar, zzekVar, interfaceC1572f);
    }
}
