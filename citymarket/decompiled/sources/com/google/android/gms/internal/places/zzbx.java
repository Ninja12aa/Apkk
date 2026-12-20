package com.google.android.gms.internal.places;

import com.google.android.gms.internal.places.zzbc;

/* loaded from: classes.dex */
final class zzbx implements zzcz {
    private static final zzch zzkf = new zzca();
    private final zzch zzke;

    public zzbx() {
        this(new zzbz(zzba.zzbb(), zzcc()));
    }

    private static boolean zzb(zzci zzciVar) {
        return zzciVar.zzcj() == zzbc.zze.zzit;
    }

    private static zzch zzcc() {
        try {
            return (zzch) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return zzkf;
        }
    }

    @Override // com.google.android.gms.internal.places.zzcz
    public final <T> zzda<T> zze(Class<T> cls) {
        zzdc.zzg((Class<?>) cls);
        zzci zzc = this.zzke.zzc(cls);
        if (zzc.zzck()) {
            return zzbc.class.isAssignableFrom(cls) ? zzcq.zzb(zzdc.zzdb(), zzas.zzas(), zzc.zzcl()) : zzcq.zzb(zzdc.zzcz(), zzas.zzat(), zzc.zzcl());
        }
        if (!zzbc.class.isAssignableFrom(cls)) {
            boolean zzb = zzb(zzc);
            zzcs zzcn = zzcu.zzcn();
            zzbu zzca = zzbu.zzca();
            return zzb ? zzco.zzb(cls, zzc, zzcn, zzca, zzdc.zzcz(), zzas.zzat(), zzcf.zzcg()) : zzco.zzb(cls, zzc, zzcn, zzca, zzdc.zzda(), (zzar<?>) null, zzcf.zzcg());
        }
        boolean zzb2 = zzb(zzc);
        zzcs zzco = zzcu.zzco();
        zzbu zzcb = zzbu.zzcb();
        zzds<?, ?> zzdb = zzdc.zzdb();
        return zzb2 ? zzco.zzb(cls, zzc, zzco, zzcb, zzdb, zzas.zzas(), zzcf.zzch()) : zzco.zzb(cls, zzc, zzco, zzcb, zzdb, (zzar<?>) null, zzcf.zzch());
    }

    private zzbx(zzch zzchVar) {
        this.zzke = (zzch) zzbd.zzb(zzchVar, "messageInfoFactory");
    }
}
