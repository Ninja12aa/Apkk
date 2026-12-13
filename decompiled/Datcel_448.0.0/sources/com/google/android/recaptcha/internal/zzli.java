package com.google.android.recaptcha.internal;

/* loaded from: classes.dex */
public abstract class zzli {
    public static final /* synthetic */ int zzd = 0;
    private static volatile int zze = 100;
    int zza;
    final int zzb = zze;
    zzlj zzc;

    private zzli() {
    }

    public static int zzF(int i9) {
        return (i9 >>> 1) ^ (-(i9 & 1));
    }

    public static long zzG(long j9) {
        return (j9 >>> 1) ^ (-(1 & j9));
    }

    public static zzli zzH(byte[] bArr, int i9, int i10, boolean z8) {
        zzlf zzlfVar = new zzlf(bArr, 0, 0, false, null);
        try {
            zzlfVar.zze(0);
            return zzlfVar;
        } catch (zznn e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public abstract void zzA(int i9);

    public abstract boolean zzC();

    public abstract boolean zzD();

    public abstract boolean zzE(int i9);

    public final void zzI() {
        int zzm;
        do {
            zzm = zzm();
            if (zzm == 0) {
                return;
            }
            int i9 = this.zza;
            if (i9 >= this.zzb) {
                throw new zznn("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.zza = i9 + 1;
            this.zza--;
        } while (zzE(zzm));
    }

    public abstract double zzb();

    public abstract float zzc();

    public abstract int zzd();

    public abstract int zze(int i9);

    public abstract int zzf();

    public abstract int zzg();

    public abstract int zzh();

    public abstract int zzk();

    public abstract int zzl();

    public abstract int zzm();

    public abstract int zzn();

    public abstract long zzo();

    public abstract long zzp();

    public abstract long zzt();

    public abstract long zzu();

    public abstract long zzv();

    public abstract zzle zzw();

    public abstract String zzx();

    public abstract String zzy();

    public abstract void zzz(int i9);

    public /* synthetic */ zzli(zzlh zzlhVar) {
    }
}
