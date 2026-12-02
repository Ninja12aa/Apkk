package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzyy implements zzabk {
    private final zzyx zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzyy(zzyx zzyxVar) {
        zzaac.zzf(zzyxVar, "input");
        this.zza = zzyxVar;
        zzyxVar.zzb = this;
    }

    private final <T> T zzP(zzabl<T> zzablVar, zzzj zzzjVar) throws IOException {
        int i = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        try {
            T zze = zzablVar.zze();
            zzablVar.zzh(zze, this, zzzjVar);
            zzablVar.zzf(zze);
            if (this.zzb == this.zzc) {
                return zze;
            }
            throw zzaae.zzg();
        } finally {
            this.zzc = i;
        }
    }

    private final <T> T zzQ(zzabl<T> zzablVar, zzzj zzzjVar) throws IOException {
        int zze = ((zzyw) this.zza).zze();
        zzyx zzyxVar = this.zza;
        if (zzyxVar.zza >= 100) {
            throw new zzaae("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int zzc = zzyxVar.zzc(zze);
        T zze2 = zzablVar.zze();
        this.zza.zza++;
        zzablVar.zzh(zze2, this, zzzjVar);
        zzablVar.zzf(zze2);
        this.zza.zzm(0);
        r5.zza--;
        this.zza.zzn(zzc);
        return zze2;
    }

    private final void zzR(int i) throws IOException {
        if (this.zza.zzb() != i) {
            throw zzaae.zzi();
        }
    }

    private final void zzS(int i) throws IOException {
        if ((this.zzb & 7) != i) {
            throw zzaae.zza();
        }
    }

    private static final void zzT(int i) throws IOException {
        if ((i & 3) != 0) {
            throw zzaae.zzg();
        }
    }

    private static final void zzU(int i) throws IOException {
        if ((i & 7) != 0) {
            throw zzaae.zzg();
        }
    }

    public static zzyy zzq(zzyx zzyxVar) {
        zzyy zzyyVar = zzyxVar.zzb;
        return zzyyVar != null ? zzyyVar : new zzyy(zzyxVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzA(List<Long> list) throws IOException {
        int zzf;
        int zzf2;
        if (list instanceof zzaao) {
            zzaao zzaaoVar = (zzaao) list;
            int i = this.zzb & 7;
            if (i != 1) {
                if (i == 2) {
                    int zze = ((zzyw) this.zza).zze();
                    zzU(zze);
                    int zzb = this.zza.zzb() + zze;
                    do {
                        zzaaoVar.zzf(((zzyw) this.zza).zzg());
                    } while (this.zza.zzb() < zzb);
                    return;
                }
                throw zzaae.zza();
            }
            do {
                zzaaoVar.zzf(((zzyw) this.zza).zzg());
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf2 = this.zza.zzf();
                }
            } while (zzf2 == this.zzb);
            this.zzd = zzf2;
            return;
        }
        int i2 = this.zzb & 7;
        if (i2 != 1) {
            if (i2 == 2) {
                int zze2 = ((zzyw) this.zza).zze();
                zzU(zze2);
                int zzb2 = this.zza.zzb() + zze2;
                do {
                    list.add(Long.valueOf(((zzyw) this.zza).zzg()));
                } while (this.zza.zzb() < zzb2);
                return;
            }
            throw zzaae.zza();
        }
        do {
            list.add(Long.valueOf(((zzyw) this.zza).zzg()));
            if (this.zza.zzp()) {
                return;
            } else {
                zzf = this.zza.zzf();
            }
        } while (zzf == this.zzb);
        this.zzd = zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzB(List<Float> list) throws IOException {
        int zzf;
        int zzf2;
        if (!(list instanceof zzzq)) {
            int i = this.zzb & 7;
            if (i == 2) {
                int zze = ((zzyw) this.zza).zze();
                zzT(zze);
                int zzb = this.zza.zzb() + zze;
                do {
                    list.add(Float.valueOf(Float.intBitsToFloat(((zzyw) this.zza).zzd())));
                } while (this.zza.zzb() < zzb);
                return;
            }
            if (i != 5) {
                throw zzaae.zza();
            }
            do {
                list.add(Float.valueOf(Float.intBitsToFloat(((zzyw) this.zza).zzd())));
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf = this.zza.zzf();
                }
            } while (zzf == this.zzb);
            this.zzd = zzf;
            return;
        }
        zzzq zzzqVar = (zzzq) list;
        int i2 = this.zzb & 7;
        if (i2 == 2) {
            int zze2 = ((zzyw) this.zza).zze();
            zzT(zze2);
            int zzb2 = this.zza.zzb() + zze2;
            do {
                zzzqVar.zze(Float.intBitsToFloat(((zzyw) this.zza).zzd()));
            } while (this.zza.zzb() < zzb2);
            return;
        }
        if (i2 != 5) {
            throw zzaae.zza();
        }
        do {
            zzzqVar.zze(Float.intBitsToFloat(((zzyw) this.zza).zzd()));
            if (this.zza.zzp()) {
                return;
            } else {
                zzf2 = this.zza.zzf();
            }
        } while (zzf2 == this.zzb);
        this.zzd = zzf2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final <T> void zzC(List<T> list, zzabl<T> zzablVar, zzzj zzzjVar) throws IOException {
        int zzf;
        int i = this.zzb;
        if ((i & 7) != 3) {
            throw zzaae.zza();
        }
        do {
            list.add(zzP(zzablVar, zzzjVar));
            if (this.zza.zzp() || this.zzd != 0) {
                return;
            } else {
                zzf = this.zza.zzf();
            }
        } while (zzf == i);
        this.zzd = zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzD(List<Integer> list) throws IOException {
        int zzf;
        int zzf2;
        if (list instanceof zzzx) {
            zzzx zzzxVar = (zzzx) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i == 2) {
                    int zzb = this.zza.zzb() + ((zzyw) this.zza).zze();
                    do {
                        zzzxVar.zzf(((zzyw) this.zza).zze());
                    } while (this.zza.zzb() < zzb);
                    zzR(zzb);
                    return;
                }
                throw zzaae.zza();
            }
            do {
                zzzxVar.zzf(((zzyw) this.zza).zze());
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf2 = this.zza.zzf();
                }
            } while (zzf2 == this.zzb);
            this.zzd = zzf2;
            return;
        }
        int i2 = this.zzb & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int zzb2 = this.zza.zzb() + ((zzyw) this.zza).zze();
                do {
                    list.add(Integer.valueOf(((zzyw) this.zza).zze()));
                } while (this.zza.zzb() < zzb2);
                zzR(zzb2);
                return;
            }
            throw zzaae.zza();
        }
        do {
            list.add(Integer.valueOf(((zzyw) this.zza).zze()));
            if (this.zza.zzp()) {
                return;
            } else {
                zzf = this.zza.zzf();
            }
        } while (zzf == this.zzb);
        this.zzd = zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzE(List<Long> list) throws IOException {
        int zzf;
        int zzf2;
        if (list instanceof zzaao) {
            zzaao zzaaoVar = (zzaao) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i == 2) {
                    int zzb = this.zza.zzb() + ((zzyw) this.zza).zze();
                    do {
                        zzaaoVar.zzf(((zzyw) this.zza).zzh());
                    } while (this.zza.zzb() < zzb);
                    zzR(zzb);
                    return;
                }
                throw zzaae.zza();
            }
            do {
                zzaaoVar.zzf(((zzyw) this.zza).zzh());
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf2 = this.zza.zzf();
                }
            } while (zzf2 == this.zzb);
            this.zzd = zzf2;
            return;
        }
        int i2 = this.zzb & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int zzb2 = this.zza.zzb() + ((zzyw) this.zza).zze();
                do {
                    list.add(Long.valueOf(((zzyw) this.zza).zzh()));
                } while (this.zza.zzb() < zzb2);
                zzR(zzb2);
                return;
            }
            throw zzaae.zza();
        }
        do {
            list.add(Long.valueOf(((zzyw) this.zza).zzh()));
            if (this.zza.zzp()) {
                return;
            } else {
                zzf = this.zza.zzf();
            }
        } while (zzf == this.zzb);
        this.zzd = zzf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final <T> void zzF(List<T> list, zzabl<T> zzablVar, zzzj zzzjVar) throws IOException {
        int zzf;
        int i = this.zzb;
        if ((i & 7) != 2) {
            throw zzaae.zza();
        }
        do {
            list.add(zzQ(zzablVar, zzzjVar));
            if (this.zza.zzp() || this.zzd != 0) {
                return;
            } else {
                zzf = this.zza.zzf();
            }
        } while (zzf == i);
        this.zzd = zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzG(List<Integer> list) throws IOException {
        int zzf;
        int zzf2;
        if (!(list instanceof zzzx)) {
            int i = this.zzb & 7;
            if (i == 2) {
                int zze = ((zzyw) this.zza).zze();
                zzT(zze);
                int zzb = this.zza.zzb() + zze;
                do {
                    list.add(Integer.valueOf(((zzyw) this.zza).zzd()));
                } while (this.zza.zzb() < zzb);
                return;
            }
            if (i != 5) {
                throw zzaae.zza();
            }
            do {
                list.add(Integer.valueOf(((zzyw) this.zza).zzd()));
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf = this.zza.zzf();
                }
            } while (zzf == this.zzb);
            this.zzd = zzf;
            return;
        }
        zzzx zzzxVar = (zzzx) list;
        int i2 = this.zzb & 7;
        if (i2 == 2) {
            int zze2 = ((zzyw) this.zza).zze();
            zzT(zze2);
            int zzb2 = this.zza.zzb() + zze2;
            do {
                zzzxVar.zzf(((zzyw) this.zza).zzd());
            } while (this.zza.zzb() < zzb2);
            return;
        }
        if (i2 != 5) {
            throw zzaae.zza();
        }
        do {
            zzzxVar.zzf(((zzyw) this.zza).zzd());
            if (this.zza.zzp()) {
                return;
            } else {
                zzf2 = this.zza.zzf();
            }
        } while (zzf2 == this.zzb);
        this.zzd = zzf2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzH(List<Long> list) throws IOException {
        int zzf;
        int zzf2;
        if (list instanceof zzaao) {
            zzaao zzaaoVar = (zzaao) list;
            int i = this.zzb & 7;
            if (i != 1) {
                if (i == 2) {
                    int zze = ((zzyw) this.zza).zze();
                    zzU(zze);
                    int zzb = this.zza.zzb() + zze;
                    do {
                        zzaaoVar.zzf(((zzyw) this.zza).zzg());
                    } while (this.zza.zzb() < zzb);
                    return;
                }
                throw zzaae.zza();
            }
            do {
                zzaaoVar.zzf(((zzyw) this.zza).zzg());
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf2 = this.zza.zzf();
                }
            } while (zzf2 == this.zzb);
            this.zzd = zzf2;
            return;
        }
        int i2 = this.zzb & 7;
        if (i2 != 1) {
            if (i2 == 2) {
                int zze2 = ((zzyw) this.zza).zze();
                zzU(zze2);
                int zzb2 = this.zza.zzb() + zze2;
                do {
                    list.add(Long.valueOf(((zzyw) this.zza).zzg()));
                } while (this.zza.zzb() < zzb2);
                return;
            }
            throw zzaae.zza();
        }
        do {
            list.add(Long.valueOf(((zzyw) this.zza).zzg()));
            if (this.zza.zzp()) {
                return;
            } else {
                zzf = this.zza.zzf();
            }
        } while (zzf == this.zzb);
        this.zzd = zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzI(List<Integer> list) throws IOException {
        int zzf;
        int zzf2;
        if (list instanceof zzzx) {
            zzzx zzzxVar = (zzzx) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i == 2) {
                    int zzb = this.zza.zzb() + ((zzyw) this.zza).zze();
                    do {
                        zzzxVar.zzf(zzyw.zzs(((zzyw) this.zza).zze()));
                    } while (this.zza.zzb() < zzb);
                    zzR(zzb);
                    return;
                }
                throw zzaae.zza();
            }
            do {
                zzzxVar.zzf(zzyw.zzs(((zzyw) this.zza).zze()));
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf2 = this.zza.zzf();
                }
            } while (zzf2 == this.zzb);
            this.zzd = zzf2;
            return;
        }
        int i2 = this.zzb & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int zzb2 = this.zza.zzb() + ((zzyw) this.zza).zze();
                do {
                    list.add(Integer.valueOf(zzyw.zzs(((zzyw) this.zza).zze())));
                } while (this.zza.zzb() < zzb2);
                zzR(zzb2);
                return;
            }
            throw zzaae.zza();
        }
        do {
            list.add(Integer.valueOf(zzyw.zzs(((zzyw) this.zza).zze())));
            if (this.zza.zzp()) {
                return;
            } else {
                zzf = this.zza.zzf();
            }
        } while (zzf == this.zzb);
        this.zzd = zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzJ(List<Long> list) throws IOException {
        int zzf;
        int zzf2;
        if (list instanceof zzaao) {
            zzaao zzaaoVar = (zzaao) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i == 2) {
                    int zzb = this.zza.zzb() + ((zzyw) this.zza).zze();
                    do {
                        zzaaoVar.zzf(zzyw.zzt(((zzyw) this.zza).zzh()));
                    } while (this.zza.zzb() < zzb);
                    zzR(zzb);
                    return;
                }
                throw zzaae.zza();
            }
            do {
                zzaaoVar.zzf(zzyw.zzt(((zzyw) this.zza).zzh()));
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf2 = this.zza.zzf();
                }
            } while (zzf2 == this.zzb);
            this.zzd = zzf2;
            return;
        }
        int i2 = this.zzb & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int zzb2 = this.zza.zzb() + ((zzyw) this.zza).zze();
                do {
                    list.add(Long.valueOf(zzyw.zzt(((zzyw) this.zza).zzh())));
                } while (this.zza.zzb() < zzb2);
                zzR(zzb2);
                return;
            }
            throw zzaae.zza();
        }
        do {
            list.add(Long.valueOf(zzyw.zzt(((zzyw) this.zza).zzh())));
            if (this.zza.zzp()) {
                return;
            } else {
                zzf = this.zza.zzf();
            }
        } while (zzf == this.zzb);
        this.zzd = zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzL(List<Integer> list) throws IOException {
        int zzf;
        int zzf2;
        if (list instanceof zzzx) {
            zzzx zzzxVar = (zzzx) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i == 2) {
                    int zzb = this.zza.zzb() + ((zzyw) this.zza).zze();
                    do {
                        zzzxVar.zzf(((zzyw) this.zza).zze());
                    } while (this.zza.zzb() < zzb);
                    zzR(zzb);
                    return;
                }
                throw zzaae.zza();
            }
            do {
                zzzxVar.zzf(((zzyw) this.zza).zze());
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf2 = this.zza.zzf();
                }
            } while (zzf2 == this.zzb);
            this.zzd = zzf2;
            return;
        }
        int i2 = this.zzb & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int zzb2 = this.zza.zzb() + ((zzyw) this.zza).zze();
                do {
                    list.add(Integer.valueOf(((zzyw) this.zza).zze()));
                } while (this.zza.zzb() < zzb2);
                zzR(zzb2);
                return;
            }
            throw zzaae.zza();
        }
        do {
            list.add(Integer.valueOf(((zzyw) this.zza).zze()));
            if (this.zza.zzp()) {
                return;
            } else {
                zzf = this.zza.zzf();
            }
        } while (zzf == this.zzb);
        this.zzd = zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzM(List<Long> list) throws IOException {
        int zzf;
        int zzf2;
        if (list instanceof zzaao) {
            zzaao zzaaoVar = (zzaao) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i == 2) {
                    int zzb = this.zza.zzb() + ((zzyw) this.zza).zze();
                    do {
                        zzaaoVar.zzf(((zzyw) this.zza).zzh());
                    } while (this.zza.zzb() < zzb);
                    zzR(zzb);
                    return;
                }
                throw zzaae.zza();
            }
            do {
                zzaaoVar.zzf(((zzyw) this.zza).zzh());
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf2 = this.zza.zzf();
                }
            } while (zzf2 == this.zzb);
            this.zzd = zzf2;
            return;
        }
        int i2 = this.zzb & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int zzb2 = this.zza.zzb() + ((zzyw) this.zza).zze();
                do {
                    list.add(Long.valueOf(((zzyw) this.zza).zzh()));
                } while (this.zza.zzb() < zzb2);
                zzR(zzb2);
                return;
            }
            throw zzaae.zza();
        }
        do {
            list.add(Long.valueOf(((zzyw) this.zza).zzh()));
            if (this.zza.zzp()) {
                return;
            } else {
                zzf = this.zza.zzf();
            }
        } while (zzf == this.zzb);
        this.zzd = zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final boolean zzN() throws IOException {
        zzS(0);
        return this.zza.zzq();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final boolean zzO() throws IOException {
        int i;
        if (this.zza.zzp() || (i = this.zzb) == this.zzc) {
            return false;
        }
        return this.zza.zzr(i);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final double zza() throws IOException {
        zzS(1);
        return Double.longBitsToDouble(((zzyw) this.zza).zzg());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final float zzb() throws IOException {
        zzS(5);
        return Float.intBitsToFloat(((zzyw) this.zza).zzd());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final int zzc() throws IOException {
        int i = this.zzd;
        if (i != 0) {
            this.zzb = i;
            this.zzd = 0;
        } else {
            i = this.zza.zzf();
            this.zzb = i;
        }
        if (i == 0 || i == this.zzc) {
            return Integer.MAX_VALUE;
        }
        return i >>> 3;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final int zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final int zze() throws IOException {
        zzS(0);
        return ((zzyw) this.zza).zze();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final int zzf() throws IOException {
        zzS(5);
        return ((zzyw) this.zza).zzd();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final int zzg() throws IOException {
        zzS(0);
        return ((zzyw) this.zza).zze();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final int zzh() throws IOException {
        zzS(5);
        return ((zzyw) this.zza).zzd();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final int zzi() throws IOException {
        zzS(0);
        return zzyw.zzs(((zzyw) this.zza).zze());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final int zzj() throws IOException {
        zzS(0);
        return ((zzyw) this.zza).zze();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final long zzk() throws IOException {
        zzS(1);
        return ((zzyw) this.zza).zzg();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final long zzl() throws IOException {
        zzS(0);
        return ((zzyw) this.zza).zzh();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final long zzm() throws IOException {
        zzS(1);
        return ((zzyw) this.zza).zzg();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final long zzn() throws IOException {
        zzS(0);
        return zzyw.zzt(((zzyw) this.zza).zzh());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final long zzo() throws IOException {
        zzS(0);
        return ((zzyw) this.zza).zzh();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final zzyu zzp() throws IOException {
        zzS(2);
        return this.zza.zzj();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final <T> T zzr(zzabl<T> zzablVar, zzzj zzzjVar) throws IOException {
        zzS(3);
        return (T) zzP(zzablVar, zzzjVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final <T> T zzs(zzabl<T> zzablVar, zzzj zzzjVar) throws IOException {
        zzS(2);
        return (T) zzQ(zzablVar, zzzjVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final String zzt() throws IOException {
        zzS(2);
        return this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final String zzu() throws IOException {
        zzS(2);
        return this.zza.zzl();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzv(List<Boolean> list) throws IOException {
        int zzf;
        int zzf2;
        if (list instanceof zzyj) {
            zzyj zzyjVar = (zzyj) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i == 2) {
                    int zzb = this.zza.zzb() + ((zzyw) this.zza).zze();
                    do {
                        zzyjVar.zze(this.zza.zzq());
                    } while (this.zza.zzb() < zzb);
                    zzR(zzb);
                    return;
                }
                throw zzaae.zza();
            }
            do {
                zzyjVar.zze(this.zza.zzq());
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf2 = this.zza.zzf();
                }
            } while (zzf2 == this.zzb);
            this.zzd = zzf2;
            return;
        }
        int i2 = this.zzb & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int zzb2 = this.zza.zzb() + ((zzyw) this.zza).zze();
                do {
                    list.add(Boolean.valueOf(this.zza.zzq()));
                } while (this.zza.zzb() < zzb2);
                zzR(zzb2);
                return;
            }
            throw zzaae.zza();
        }
        do {
            list.add(Boolean.valueOf(this.zza.zzq()));
            if (this.zza.zzp()) {
                return;
            } else {
                zzf = this.zza.zzf();
            }
        } while (zzf == this.zzb);
        this.zzd = zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzw(List<zzyu> list) throws IOException {
        int zzf;
        if ((this.zzb & 7) != 2) {
            throw zzaae.zza();
        }
        do {
            list.add(zzp());
            if (this.zza.zzp()) {
                return;
            } else {
                zzf = this.zza.zzf();
            }
        } while (zzf == this.zzb);
        this.zzd = zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzx(List<Double> list) throws IOException {
        int zzf;
        int zzf2;
        if (list instanceof zzzg) {
            zzzg zzzgVar = (zzzg) list;
            int i = this.zzb & 7;
            if (i != 1) {
                if (i == 2) {
                    int zze = ((zzyw) this.zza).zze();
                    zzU(zze);
                    int zzb = this.zza.zzb() + zze;
                    do {
                        zzzgVar.zze(Double.longBitsToDouble(((zzyw) this.zza).zzg()));
                    } while (this.zza.zzb() < zzb);
                    return;
                }
                throw zzaae.zza();
            }
            do {
                zzzgVar.zze(Double.longBitsToDouble(((zzyw) this.zza).zzg()));
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf2 = this.zza.zzf();
                }
            } while (zzf2 == this.zzb);
            this.zzd = zzf2;
            return;
        }
        int i2 = this.zzb & 7;
        if (i2 != 1) {
            if (i2 == 2) {
                int zze2 = ((zzyw) this.zza).zze();
                zzU(zze2);
                int zzb2 = this.zza.zzb() + zze2;
                do {
                    list.add(Double.valueOf(Double.longBitsToDouble(((zzyw) this.zza).zzg())));
                } while (this.zza.zzb() < zzb2);
                return;
            }
            throw zzaae.zza();
        }
        do {
            list.add(Double.valueOf(Double.longBitsToDouble(((zzyw) this.zza).zzg())));
            if (this.zza.zzp()) {
                return;
            } else {
                zzf = this.zza.zzf();
            }
        } while (zzf == this.zzb);
        this.zzd = zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzy(List<Integer> list) throws IOException {
        int zzf;
        int zzf2;
        if (list instanceof zzzx) {
            zzzx zzzxVar = (zzzx) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i == 2) {
                    int zzb = this.zza.zzb() + ((zzyw) this.zza).zze();
                    do {
                        zzzxVar.zzf(((zzyw) this.zza).zze());
                    } while (this.zza.zzb() < zzb);
                    zzR(zzb);
                    return;
                }
                throw zzaae.zza();
            }
            do {
                zzzxVar.zzf(((zzyw) this.zza).zze());
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf2 = this.zza.zzf();
                }
            } while (zzf2 == this.zzb);
            this.zzd = zzf2;
            return;
        }
        int i2 = this.zzb & 7;
        if (i2 != 0) {
            if (i2 == 2) {
                int zzb2 = this.zza.zzb() + ((zzyw) this.zza).zze();
                do {
                    list.add(Integer.valueOf(((zzyw) this.zza).zze()));
                } while (this.zza.zzb() < zzb2);
                zzR(zzb2);
                return;
            }
            throw zzaae.zza();
        }
        do {
            list.add(Integer.valueOf(((zzyw) this.zza).zze()));
            if (this.zza.zzp()) {
                return;
            } else {
                zzf = this.zza.zzf();
            }
        } while (zzf == this.zzb);
        this.zzd = zzf;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzabk
    public final void zzz(List<Integer> list) throws IOException {
        int zzf;
        int zzf2;
        if (!(list instanceof zzzx)) {
            int i = this.zzb & 7;
            if (i == 2) {
                int zze = ((zzyw) this.zza).zze();
                zzT(zze);
                int zzb = this.zza.zzb() + zze;
                do {
                    list.add(Integer.valueOf(((zzyw) this.zza).zzd()));
                } while (this.zza.zzb() < zzb);
                return;
            }
            if (i != 5) {
                throw zzaae.zza();
            }
            do {
                list.add(Integer.valueOf(((zzyw) this.zza).zzd()));
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf = this.zza.zzf();
                }
            } while (zzf == this.zzb);
            this.zzd = zzf;
            return;
        }
        zzzx zzzxVar = (zzzx) list;
        int i2 = this.zzb & 7;
        if (i2 == 2) {
            int zze2 = ((zzyw) this.zza).zze();
            zzT(zze2);
            int zzb2 = this.zza.zzb() + zze2;
            do {
                zzzxVar.zzf(((zzyw) this.zza).zzd());
            } while (this.zza.zzb() < zzb2);
            return;
        }
        if (i2 != 5) {
            throw zzaae.zza();
        }
        do {
            zzzxVar.zzf(((zzyw) this.zza).zzd());
            if (this.zza.zzp()) {
                return;
            } else {
                zzf2 = this.zza.zzf();
            }
        } while (zzf2 == this.zzb);
        this.zzd = zzf2;
    }

    public final void zzK(List<String> list, boolean z) throws IOException {
        int zzf;
        int zzf2;
        if ((this.zzb & 7) != 2) {
            throw zzaae.zza();
        }
        if (!(list instanceof zzaaj) || z) {
            do {
                list.add(z ? zzu() : zzt());
                if (this.zza.zzp()) {
                    return;
                } else {
                    zzf = this.zza.zzf();
                }
            } while (zzf == this.zzb);
            this.zzd = zzf;
            return;
        }
        zzaaj zzaajVar = (zzaaj) list;
        do {
            zzaajVar.zzi(zzp());
            if (this.zza.zzp()) {
                return;
            } else {
                zzf2 = this.zza.zzf();
            }
        } while (zzf2 == this.zzb);
        this.zzd = zzf2;
    }
}
