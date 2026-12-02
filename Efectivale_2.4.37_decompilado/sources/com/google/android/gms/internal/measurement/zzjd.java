package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class zzjd implements Iterable, Serializable {
    private static final Comparator zza;
    public static final zzjd zzb = new zzja(zzkm.zzd);
    private static final zzjc zzd;
    private int zzc = 0;

    static {
        int i6 = zzip.zza;
        zzd = new zzjc(null);
        zza = new zziv();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzj(int i6, int i7, int i8) {
        int i9 = i7 - i6;
        if ((i6 | i7 | i9 | (i8 - i7)) < 0) {
            if (i6 >= 0) {
                if (i7 < i6) {
                    throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i6 + ", " + i7);
                }
                throw new IndexOutOfBoundsException("End index: " + i7 + " >= " + i8);
            }
            throw new IndexOutOfBoundsException("Beginning index: " + i6 + " < 0");
        }
        return i9;
    }

    public static zzjd zzl(byte[] bArr, int i6, int i7) {
        zzj(i6, i6 + i7, bArr.length);
        byte[] bArr2 = new byte[i7];
        System.arraycopy(bArr, i6, bArr2, 0, i7);
        return new zzja(bArr2);
    }

    public static zzjd zzm(String str) {
        return new zzja(str.getBytes(zzkm.zzb));
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i6 = this.zzc;
        if (i6 == 0) {
            int zzd2 = zzd();
            i6 = zze(zzd2, 0, zzd2);
            if (i6 == 0) {
                i6 = 1;
            }
            this.zzc = i6;
        }
        return i6;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zziu(this);
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        Integer valueOf = Integer.valueOf(zzd());
        if (zzd() <= 50) {
            concat = zzml.zza(this);
        } else {
            concat = zzml.zza(zzf(0, 47)).concat("...");
        }
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", hexString, valueOf, concat);
    }

    public abstract byte zza(int i6);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract byte zzb(int i6);

    public abstract int zzd();

    protected abstract int zze(int i6, int i7, int i8);

    public abstract zzjd zzf(int i6, int i7);

    protected abstract String zzg(Charset charset);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void zzh(zzit zzitVar);

    public abstract boolean zzi();

    /* JADX INFO: Access modifiers changed from: protected */
    public final int zzk() {
        return this.zzc;
    }

    public final String zzn(Charset charset) {
        if (zzd() == 0) {
            return "";
        }
        return zzg(charset);
    }
}
