package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.0.2 */
/* loaded from: classes3.dex */
final class zzis implements zzli {
    private final zzio zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    @Override // com.google.android.gms.internal.measurement.zzli
    public final double zza() throws IOException {
        zzb(1);
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final int zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final float zzb() throws IOException {
        zzb(5);
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final int zzc() throws IOException {
        int i = this.zzd;
        if (i != 0) {
            this.zzb = i;
            this.zzd = 0;
        } else {
            this.zzb = this.zza.zzi();
        }
        int i2 = this.zzb;
        if (i2 == 0 || i2 == this.zzc) {
            return Integer.MAX_VALUE;
        }
        return i2 >>> 3;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final int zze() throws IOException {
        zzb(0);
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final int zzf() throws IOException {
        zzb(5);
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final int zzg() throws IOException {
        zzb(0);
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final int zzh() throws IOException {
        zzb(5);
        return this.zza.zzg();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final int zzi() throws IOException {
        zzb(0);
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final int zzj() throws IOException {
        zzb(0);
        return this.zza.zzj();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final long zzk() throws IOException {
        zzb(1);
        return this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final long zzl() throws IOException {
        zzb(0);
        return this.zza.zzl();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final long zzm() throws IOException {
        zzb(1);
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final long zzn() throws IOException {
        zzb(0);
        return this.zza.zzo();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final long zzo() throws IOException {
        zzb(0);
        return this.zza.zzp();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final zzia zzp() throws IOException {
        zzb(2);
        return this.zza.zzq();
    }

    public static zzis zza(zzio zzioVar) {
        if (zzioVar.zzc != null) {
            return zzioVar.zzc;
        }
        return new zzis(zzioVar);
    }

    private final Object zza(zzmn zzmnVar, Class<?> cls, zzix zzixVar) throws IOException {
        switch (zzir.zza[zzmnVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(zzs());
            case 2:
                return zzp();
            case 3:
                return Double.valueOf(zza());
            case 4:
                return Integer.valueOf(zze());
            case 5:
                return Integer.valueOf(zzf());
            case 6:
                return Long.valueOf(zzk());
            case 7:
                return Float.valueOf(zzb());
            case 8:
                return Integer.valueOf(zzg());
            case 9:
                return Long.valueOf(zzl());
            case 10:
                zzb(2);
                return zzb(zzlh.zza().zza((Class) cls), zzixVar);
            case 11:
                return Integer.valueOf(zzh());
            case 12:
                return Long.valueOf(zzm());
            case 13:
                return Integer.valueOf(zzi());
            case 14:
                return Long.valueOf(zzn());
            case 15:
                return zzr();
            case 16:
                return Integer.valueOf(zzj());
            case 17:
                return Long.valueOf(zzo());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private final <T> T zza(zzll<T> zzllVar, zzix zzixVar) throws IOException {
        T zza = zzllVar.zza();
        zzc(zza, zzllVar, zzixVar);
        zzllVar.zzc(zza);
        return zza;
    }

    private final <T> T zzb(zzll<T> zzllVar, zzix zzixVar) throws IOException {
        T zza = zzllVar.zza();
        zzd(zza, zzllVar, zzixVar);
        zzllVar.zzc(zza);
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final String zzq() throws IOException {
        zzb(2);
        return this.zza.zzr();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final String zzr() throws IOException {
        zzb(2);
        return this.zza.zzs();
    }

    private zzis(zzio zzioVar) {
        zzio zzioVar2 = (zzio) zzjm.zza(zzioVar, "input");
        this.zza = zzioVar2;
        zzioVar2.zzc = this;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final <T> void zza(T t, zzll<T> zzllVar, zzix zzixVar) throws IOException {
        zzb(3);
        zzc(t, zzllVar, zzixVar);
    }

    private final <T> void zzc(T t, zzll<T> zzllVar, zzix zzixVar) throws IOException {
        int i = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        try {
            zzllVar.zza(t, this, zzixVar);
            if (this.zzb == this.zzc) {
            } else {
                throw zzjs.zzg();
            }
        } finally {
            this.zzc = i;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final <T> void zzb(T t, zzll<T> zzllVar, zzix zzixVar) throws IOException {
        zzb(2);
        zzd(t, zzllVar, zzixVar);
    }

    private final <T> void zzd(T t, zzll<T> zzllVar, zzix zzixVar) throws IOException {
        int zzj = this.zza.zzj();
        if (this.zza.zza >= this.zza.zzb) {
            throw new zzjs("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int zza = this.zza.zza(zzj);
        this.zza.zza++;
        zzllVar.zza(t, this, zzixVar);
        this.zza.zzb(0);
        zzio zzioVar = this.zza;
        zzioVar.zza--;
        this.zza.zzc(zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zza(List<Boolean> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzhy)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Boolean.valueOf(this.zza.zzu()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        zzi = this.zza.zzi();
                    }
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            }
            if (i == 2) {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Boolean.valueOf(this.zza.zzu()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
            throw zzjs.zza();
        }
        zzhy zzhyVar = (zzhy) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzhyVar.zza(this.zza.zzu());
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi2 = this.zza.zzi();
                }
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
            return;
        }
        if (i2 == 2) {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzhyVar.zza(this.zza.zzu());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
            return;
        }
        throw zzjs.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzb(List<zzia> list) throws IOException {
        int zzi;
        if ((this.zzb & 7) != 2) {
            throw zzjs.zza();
        }
        do {
            list.add(zzp());
            if (this.zza.zzt()) {
                return;
            } else {
                zzi = this.zza.zzi();
            }
        } while (zzi == this.zzb);
        this.zzd = zzi;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzc(List<Double> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zziv)) {
            int i = this.zzb & 7;
            if (i == 1) {
                do {
                    list.add(Double.valueOf(this.zza.zza()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        zzi = this.zza.zzi();
                    }
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            }
            if (i == 2) {
                int zzj = this.zza.zzj();
                zzd(zzj);
                int zzc = this.zza.zzc() + zzj;
                do {
                    list.add(Double.valueOf(this.zza.zza()));
                } while (this.zza.zzc() < zzc);
                return;
            }
            throw zzjs.zza();
        }
        zziv zzivVar = (zziv) list;
        int i2 = this.zzb & 7;
        if (i2 == 1) {
            do {
                zzivVar.zza(this.zza.zza());
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi2 = this.zza.zzi();
                }
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
            return;
        }
        if (i2 == 2) {
            int zzj2 = this.zza.zzj();
            zzd(zzj2);
            int zzc2 = this.zza.zzc() + zzj2;
            do {
                zzivVar.zza(this.zza.zza());
            } while (this.zza.zzc() < zzc2);
            return;
        }
        throw zzjs.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzd(List<Integer> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzjn)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzd()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        zzi = this.zza.zzi();
                    }
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            }
            if (i == 2) {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Integer.valueOf(this.zza.zzd()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
            throw zzjs.zza();
        }
        zzjn zzjnVar = (zzjn) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzjnVar.zzd(this.zza.zzd());
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi2 = this.zza.zzi();
                }
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
            return;
        }
        if (i2 == 2) {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzjnVar.zzd(this.zza.zzd());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
            return;
        }
        throw zzjs.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zze(List<Integer> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzjn)) {
            int i = this.zzb & 7;
            if (i == 2) {
                int zzj = this.zza.zzj();
                zzc(zzj);
                int zzc = this.zza.zzc() + zzj;
                do {
                    list.add(Integer.valueOf(this.zza.zze()));
                } while (this.zza.zzc() < zzc);
                return;
            }
            if (i != 5) {
                throw zzjs.zza();
            }
            do {
                list.add(Integer.valueOf(this.zza.zze()));
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi = this.zza.zzi();
                }
            } while (zzi == this.zzb);
            this.zzd = zzi;
            return;
        }
        zzjn zzjnVar = (zzjn) list;
        int i2 = this.zzb & 7;
        if (i2 == 2) {
            int zzj2 = this.zza.zzj();
            zzc(zzj2);
            int zzc2 = this.zza.zzc() + zzj2;
            do {
                zzjnVar.zzd(this.zza.zze());
            } while (this.zza.zzc() < zzc2);
            return;
        }
        if (i2 != 5) {
            throw zzjs.zza();
        }
        do {
            zzjnVar.zzd(this.zza.zze());
            if (this.zza.zzt()) {
                return;
            } else {
                zzi2 = this.zza.zzi();
            }
        } while (zzi2 == this.zzb);
        this.zzd = zzi2;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzf(List<Long> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzke)) {
            int i = this.zzb & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(this.zza.zzk()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        zzi = this.zza.zzi();
                    }
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            }
            if (i == 2) {
                int zzj = this.zza.zzj();
                zzd(zzj);
                int zzc = this.zza.zzc() + zzj;
                do {
                    list.add(Long.valueOf(this.zza.zzk()));
                } while (this.zza.zzc() < zzc);
                return;
            }
            throw zzjs.zza();
        }
        zzke zzkeVar = (zzke) list;
        int i2 = this.zzb & 7;
        if (i2 == 1) {
            do {
                zzkeVar.zza(this.zza.zzk());
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi2 = this.zza.zzi();
                }
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
            return;
        }
        if (i2 == 2) {
            int zzj2 = this.zza.zzj();
            zzd(zzj2);
            int zzc2 = this.zza.zzc() + zzj2;
            do {
                zzkeVar.zza(this.zza.zzk());
            } while (this.zza.zzc() < zzc2);
            return;
        }
        throw zzjs.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzg(List<Float> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzjj)) {
            int i = this.zzb & 7;
            if (i == 2) {
                int zzj = this.zza.zzj();
                zzc(zzj);
                int zzc = this.zza.zzc() + zzj;
                do {
                    list.add(Float.valueOf(this.zza.zzb()));
                } while (this.zza.zzc() < zzc);
                return;
            }
            if (i != 5) {
                throw zzjs.zza();
            }
            do {
                list.add(Float.valueOf(this.zza.zzb()));
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi = this.zza.zzi();
                }
            } while (zzi == this.zzb);
            this.zzd = zzi;
            return;
        }
        zzjj zzjjVar = (zzjj) list;
        int i2 = this.zzb & 7;
        if (i2 == 2) {
            int zzj2 = this.zza.zzj();
            zzc(zzj2);
            int zzc2 = this.zza.zzc() + zzj2;
            do {
                zzjjVar.zza(this.zza.zzb());
            } while (this.zza.zzc() < zzc2);
            return;
        }
        if (i2 != 5) {
            throw zzjs.zza();
        }
        do {
            zzjjVar.zza(this.zza.zzb());
            if (this.zza.zzt()) {
                return;
            } else {
                zzi2 = this.zza.zzi();
            }
        } while (zzi2 == this.zzb);
        this.zzd = zzi2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzli
    @Deprecated
    public final <T> void zza(List<T> list, zzll<T> zzllVar, zzix zzixVar) throws IOException {
        int zzi;
        int i = this.zzb;
        if ((i & 7) != 3) {
            throw zzjs.zza();
        }
        do {
            list.add(zza(zzllVar, zzixVar));
            if (this.zza.zzt() || this.zzd != 0) {
                return;
            } else {
                zzi = this.zza.zzi();
            }
        } while (zzi == i);
        this.zzd = zzi;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzh(List<Integer> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzjn)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzf()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        zzi = this.zza.zzi();
                    }
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            }
            if (i == 2) {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Integer.valueOf(this.zza.zzf()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
            throw zzjs.zza();
        }
        zzjn zzjnVar = (zzjn) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzjnVar.zzd(this.zza.zzf());
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi2 = this.zza.zzi();
                }
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
            return;
        }
        if (i2 == 2) {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzjnVar.zzd(this.zza.zzf());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
            return;
        }
        throw zzjs.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzi(List<Long> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzke)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.zza.zzl()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        zzi = this.zza.zzi();
                    }
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            }
            if (i == 2) {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Long.valueOf(this.zza.zzl()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
            throw zzjs.zza();
        }
        zzke zzkeVar = (zzke) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzkeVar.zza(this.zza.zzl());
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi2 = this.zza.zzi();
                }
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
            return;
        }
        if (i2 == 2) {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzkeVar.zza(this.zza.zzl());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
            return;
        }
        throw zzjs.zza();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x005b, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0063, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzli
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <K, V> void zza(Map<K, V> map, zzkk<K, V> zzkkVar, zzix zzixVar) throws IOException {
        zzb(2);
        int zza = this.zza.zza(this.zza.zzj());
        Object obj = zzkkVar.zzb;
        Object obj2 = zzkkVar.zzd;
        while (true) {
            try {
                int zzc = zzc();
                if (zzc == Integer.MAX_VALUE || this.zza.zzt()) {
                    break;
                }
                if (zzc == 1) {
                    obj = zza(zzkkVar.zza, (Class<?>) null, (zzix) null);
                } else if (zzc == 2) {
                    obj2 = zza(zzkkVar.zzc, zzkkVar.zzd.getClass(), zzixVar);
                } else {
                    try {
                        if (!zzt()) {
                            throw new zzjs("Unable to parse map entry.");
                        }
                    } catch (zzjv unused) {
                        if (!zzt()) {
                            throw new zzjs("Unable to parse map entry.");
                        }
                    }
                }
            } finally {
                this.zza.zzc(zza);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzli
    public final <T> void zzb(List<T> list, zzll<T> zzllVar, zzix zzixVar) throws IOException {
        int zzi;
        int i = this.zzb;
        if ((i & 7) != 2) {
            throw zzjs.zza();
        }
        do {
            list.add(zzb(zzllVar, zzixVar));
            if (this.zza.zzt() || this.zzd != 0) {
                return;
            } else {
                zzi = this.zza.zzi();
            }
        } while (zzi == i);
        this.zzd = zzi;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzj(List<Integer> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzjn)) {
            int i = this.zzb & 7;
            if (i == 2) {
                int zzj = this.zza.zzj();
                zzc(zzj);
                int zzc = this.zza.zzc() + zzj;
                do {
                    list.add(Integer.valueOf(this.zza.zzg()));
                } while (this.zza.zzc() < zzc);
                return;
            }
            if (i != 5) {
                throw zzjs.zza();
            }
            do {
                list.add(Integer.valueOf(this.zza.zzg()));
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi = this.zza.zzi();
                }
            } while (zzi == this.zzb);
            this.zzd = zzi;
            return;
        }
        zzjn zzjnVar = (zzjn) list;
        int i2 = this.zzb & 7;
        if (i2 == 2) {
            int zzj2 = this.zza.zzj();
            zzc(zzj2);
            int zzc2 = this.zza.zzc() + zzj2;
            do {
                zzjnVar.zzd(this.zza.zzg());
            } while (this.zza.zzc() < zzc2);
            return;
        }
        if (i2 != 5) {
            throw zzjs.zza();
        }
        do {
            zzjnVar.zzd(this.zza.zzg());
            if (this.zza.zzt()) {
                return;
            } else {
                zzi2 = this.zza.zzi();
            }
        } while (zzi2 == this.zzb);
        this.zzd = zzi2;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzk(List<Long> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzke)) {
            int i = this.zzb & 7;
            if (i == 1) {
                do {
                    list.add(Long.valueOf(this.zza.zzn()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        zzi = this.zza.zzi();
                    }
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            }
            if (i == 2) {
                int zzj = this.zza.zzj();
                zzd(zzj);
                int zzc = this.zza.zzc() + zzj;
                do {
                    list.add(Long.valueOf(this.zza.zzn()));
                } while (this.zza.zzc() < zzc);
                return;
            }
            throw zzjs.zza();
        }
        zzke zzkeVar = (zzke) list;
        int i2 = this.zzb & 7;
        if (i2 == 1) {
            do {
                zzkeVar.zza(this.zza.zzn());
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi2 = this.zza.zzi();
                }
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
            return;
        }
        if (i2 == 2) {
            int zzj2 = this.zza.zzj();
            zzd(zzj2);
            int zzc2 = this.zza.zzc() + zzj2;
            do {
                zzkeVar.zza(this.zza.zzn());
            } while (this.zza.zzc() < zzc2);
            return;
        }
        throw zzjs.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzl(List<Integer> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzjn)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzh()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        zzi = this.zza.zzi();
                    }
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            }
            if (i == 2) {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Integer.valueOf(this.zza.zzh()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
            throw zzjs.zza();
        }
        zzjn zzjnVar = (zzjn) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzjnVar.zzd(this.zza.zzh());
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi2 = this.zza.zzi();
                }
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
            return;
        }
        if (i2 == 2) {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzjnVar.zzd(this.zza.zzh());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
            return;
        }
        throw zzjs.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzm(List<Long> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzke)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.zza.zzo()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        zzi = this.zza.zzi();
                    }
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            }
            if (i == 2) {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Long.valueOf(this.zza.zzo()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
            throw zzjs.zza();
        }
        zzke zzkeVar = (zzke) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzkeVar.zza(this.zza.zzo());
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi2 = this.zza.zzi();
                }
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
            return;
        }
        if (i2 == 2) {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzkeVar.zza(this.zza.zzo());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
            return;
        }
        throw zzjs.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzn(List<String> list) throws IOException {
        zza(list, false);
    }

    private final void zza(List<String> list, boolean z) throws IOException {
        int zzi;
        int zzi2;
        if ((this.zzb & 7) != 2) {
            throw zzjs.zza();
        }
        if (!(list instanceof zzka) || z) {
            do {
                list.add(z ? zzr() : zzq());
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi = this.zza.zzi();
                }
            } while (zzi == this.zzb);
            this.zzd = zzi;
            return;
        }
        zzka zzkaVar = (zzka) list;
        do {
            zzkaVar.zza(zzp());
            if (this.zza.zzt()) {
                return;
            } else {
                zzi2 = this.zza.zzi();
            }
        } while (zzi2 == this.zzb);
        this.zzd = zzi2;
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzo(List<String> list) throws IOException {
        zza(list, true);
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzp(List<Integer> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzjn)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzj()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        zzi = this.zza.zzi();
                    }
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            }
            if (i == 2) {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Integer.valueOf(this.zza.zzj()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
            throw zzjs.zza();
        }
        zzjn zzjnVar = (zzjn) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzjnVar.zzd(this.zza.zzj());
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi2 = this.zza.zzi();
                }
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
            return;
        }
        if (i2 == 2) {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzjnVar.zzd(this.zza.zzj());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
            return;
        }
        throw zzjs.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final void zzq(List<Long> list) throws IOException {
        int zzi;
        int zzi2;
        if (!(list instanceof zzke)) {
            int i = this.zzb & 7;
            if (i == 0) {
                do {
                    list.add(Long.valueOf(this.zza.zzp()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        zzi = this.zza.zzi();
                    }
                } while (zzi == this.zzb);
                this.zzd = zzi;
                return;
            }
            if (i == 2) {
                int zzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Long.valueOf(this.zza.zzp()));
                } while (this.zza.zzc() < zzc);
                zza(zzc);
                return;
            }
            throw zzjs.zza();
        }
        zzke zzkeVar = (zzke) list;
        int i2 = this.zzb & 7;
        if (i2 == 0) {
            do {
                zzkeVar.zza(this.zza.zzp());
                if (this.zza.zzt()) {
                    return;
                } else {
                    zzi2 = this.zza.zzi();
                }
            } while (zzi2 == this.zzb);
            this.zzd = zzi2;
            return;
        }
        if (i2 == 2) {
            int zzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zzkeVar.zza(this.zza.zzp());
            } while (this.zza.zzc() < zzc2);
            zza(zzc2);
            return;
        }
        throw zzjs.zza();
    }

    private final void zza(int i) throws IOException {
        if (this.zza.zzc() != i) {
            throw zzjs.zzh();
        }
    }

    private final void zzb(int i) throws IOException {
        if ((this.zzb & 7) != i) {
            throw zzjs.zza();
        }
    }

    private static void zzc(int i) throws IOException {
        if ((i & 3) != 0) {
            throw zzjs.zzg();
        }
    }

    private static void zzd(int i) throws IOException {
        if ((i & 7) != 0) {
            throw zzjs.zzg();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final boolean zzs() throws IOException {
        zzb(0);
        return this.zza.zzu();
    }

    @Override // com.google.android.gms.internal.measurement.zzli
    public final boolean zzt() throws IOException {
        int i;
        if (this.zza.zzt() || (i = this.zzb) == this.zzc) {
            return false;
        }
        return this.zza.zzd(i);
    }
}
