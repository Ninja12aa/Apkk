package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class zzns implements Iterable<Byte>, Serializable {
    private static final zznm zza;
    public static final zzns zzb = new zznq(zzou.zzc);
    private static final Comparator<zzns> zzd;
    private int zzc = 0;

    static {
        zznh zznhVar = null;
        zza = zznf.zza() ? new zznr(zznhVar) : new zznk(zznhVar);
        zzd = new zzni();
    }

    zzns() {
    }

    public static zzns zzj(String str) {
        return new zznq(str.getBytes(zzou.zza));
    }

    static zzno zzl(int i10) {
        return new zzno(i10, null);
    }

    static int zzn(int i10, int i11, int i12) {
        if (((i12 - i11) | i11) >= 0) {
            return i11;
        }
        StringBuilder sb2 = new StringBuilder(37);
        sb2.append("End index: ");
        sb2.append(i11);
        sb2.append(" >= ");
        sb2.append(i12);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i10 = this.zzc;
        if (i10 == 0) {
            int zzc = zzc();
            i10 = zzi(zzc, 0, zzc);
            if (i10 == 0) {
                i10 = 1;
            }
            this.zzc = i10;
        }
        return i10;
    }

    @Override // java.lang.Iterable
    public final /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
        return new zznh(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(zzc());
        objArr[2] = zzc() <= 50 ? zzqo.zza(this) : String.valueOf(zzqo.zza(zze(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public abstract byte zza(int i10);

    abstract byte zzb(int i10);

    public abstract int zzc();

    public abstract zzns zze(int i10, int i11);

    abstract void zzf(zzng zzngVar);

    protected abstract String zzg(Charset charset);

    public abstract boolean zzh();

    protected abstract int zzi(int i10, int i11, int i12);

    public final String zzk(Charset charset) {
        return zzc() == 0 ? "" : zzg(charset);
    }

    protected final int zzm() {
        return this.zzc;
    }
}
