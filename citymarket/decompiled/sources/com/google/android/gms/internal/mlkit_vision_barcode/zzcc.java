package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.common.primitives.Ints;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class zzcc<E> extends zzbw<E> implements Set<E> {
    private transient zzcb<E> zza;

    zzcc() {
    }

    @SafeVarargs
    public static <E> zzcc<E> zzf(E e10, E e11, E e12, E e13, E e14, E e15, E... eArr) {
        Object[] objArr = new Object[8];
        objArr[0] = "common";
        objArr[1] = "vision-common";
        objArr[2] = "play-services-mlkit-barcode-scanning";
        objArr[3] = "barcode-scanning";
        objArr[4] = "play-services-mlkit-face-detection";
        objArr[5] = "face-detection";
        System.arraycopy(eArr, 0, objArr, 6, 2);
        return zzk(8, objArr);
    }

    static int zzg(int i10) {
        int max = Math.max(i10, 2);
        if (max >= 751619276) {
            if (max < 1073741824) {
                return Ints.MAX_POWER_OF_TWO;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int highestOneBit = Integer.highestOneBit(max - 1);
        do {
            highestOneBit += highestOneBit;
        } while (highestOneBit * 0.7d < max);
        return highestOneBit;
    }

    private static <E> zzcc<E> zzk(int i10, Object... objArr) {
        if (i10 == 0) {
            return zzcr.zza;
        }
        if (i10 == 1) {
            return new zzcu(objArr[0]);
        }
        int zzg = zzg(i10);
        Object[] objArr2 = new Object[zzg];
        int i11 = zzg - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj = objArr[i14];
            zzcp.zzb(obj, i14);
            int hashCode = obj.hashCode();
            int zza = zzbt.zza(hashCode);
            while (true) {
                int i15 = zza & i11;
                Object obj2 = objArr2[i15];
                if (obj2 == null) {
                    objArr[i13] = obj;
                    objArr2[i15] = obj;
                    i12 += hashCode;
                    i13++;
                    break;
                }
                if (obj2.equals(obj)) {
                    break;
                }
                zza++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            return new zzcu(objArr[0], i12);
        }
        if (zzg(i13) < zzg / 2) {
            return zzk(i13, objArr);
        }
        if (i13 < 6) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new zzcr(objArr, i12, objArr2, i11, i13);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzcc) && zzh() && ((zzcc) obj).zzh() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator<E> it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            E next = it.next();
            i10 += next != null ? next.hashCode() : 0;
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbw, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: zza */
    public abstract zzcw<E> iterator();

    boolean zzh() {
        throw null;
    }

    public final zzcb<E> zzi() {
        zzcb<E> zzcbVar = this.zza;
        if (zzcbVar != null) {
            return zzcbVar;
        }
        zzcb<E> zzj = zzj();
        this.zza = zzj;
        return zzj;
    }

    zzcb<E> zzj() {
        throw null;
    }
}
