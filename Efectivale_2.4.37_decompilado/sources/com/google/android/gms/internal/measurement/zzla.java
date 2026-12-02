package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class zzla extends zzio implements RandomAccess, zzkk, zzls {
    private static final zzla zza;
    private long[] zzb;
    private int zzc;

    static {
        zzla zzlaVar = new zzla(new long[0], 0);
        zza = zzlaVar;
        zzlaVar.zzb();
    }

    zzla() {
        this(new long[10], 0);
    }

    public static zzla zzf() {
        return zza;
    }

    private final String zzh(int i6) {
        return "Index:" + i6 + ", Size:" + this.zzc;
    }

    private final void zzi(int i6) {
        if (i6 >= 0 && i6 < this.zzc) {
        } else {
            throw new IndexOutOfBoundsException(zzh(i6));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i6, Object obj) {
        int i7;
        long longValue = ((Long) obj).longValue();
        zzbP();
        if (i6 >= 0 && i6 <= (i7 = this.zzc)) {
            long[] jArr = this.zzb;
            if (i7 < jArr.length) {
                System.arraycopy(jArr, i6, jArr, i6 + 1, i7 - i6);
            } else {
                long[] jArr2 = new long[((i7 * 3) / 2) + 1];
                System.arraycopy(jArr, 0, jArr2, 0, i6);
                System.arraycopy(this.zzb, i6, jArr2, i6 + 1, this.zzc - i6);
                this.zzb = jArr2;
            }
            this.zzb[i6] = longValue;
            this.zzc++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(zzh(i6));
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zzbP();
        zzkm.zze(collection);
        if (!(collection instanceof zzla)) {
            return super.addAll(collection);
        }
        zzla zzlaVar = (zzla) collection;
        int i6 = zzlaVar.zzc;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.zzc;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            long[] jArr = this.zzb;
            if (i8 > jArr.length) {
                this.zzb = Arrays.copyOf(jArr, i8);
            }
            System.arraycopy(zzlaVar.zzb, 0, this.zzb, this.zzc, zzlaVar.zzc);
            this.zzc = i8;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzla)) {
            return super.equals(obj);
        }
        zzla zzlaVar = (zzla) obj;
        if (this.zzc != zzlaVar.zzc) {
            return false;
        }
        long[] jArr = zzlaVar.zzb;
        for (int i6 = 0; i6 < this.zzc; i6++) {
            if (this.zzb[i6] != jArr[i6]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i6) {
        zzi(i6);
        return Long.valueOf(this.zzb[i6]);
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.zzc; i7++) {
            i6 = (i6 * 31) + zzkm.zzc(this.zzb[i7]);
        }
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i6 = this.zzc;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.zzb[i7] == longValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        zzbP();
        zzi(i6);
        long[] jArr = this.zzb;
        long j6 = jArr[i6];
        if (i6 < this.zzc - 1) {
            System.arraycopy(jArr, i6 + 1, jArr, i6, (r3 - i6) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j6);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i6, int i7) {
        zzbP();
        if (i7 >= i6) {
            long[] jArr = this.zzb;
            System.arraycopy(jArr, i7, jArr, i6, this.zzc - i7);
            this.zzc -= i7 - i6;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i6, Object obj) {
        long longValue = ((Long) obj).longValue();
        zzbP();
        zzi(i6);
        long[] jArr = this.zzb;
        long j6 = jArr[i6];
        jArr[i6] = longValue;
        return Long.valueOf(j6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzkk
    public final long zza(int i6) {
        zzi(i6);
        return this.zzb[i6];
    }

    @Override // com.google.android.gms.internal.measurement.zzkl
    /* renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final zzkk zzd(int i6) {
        if (i6 >= this.zzc) {
            return new zzla(Arrays.copyOf(this.zzb, i6), this.zzc);
        }
        throw new IllegalArgumentException();
    }

    public final void zzg(long j6) {
        zzbP();
        int i6 = this.zzc;
        long[] jArr = this.zzb;
        if (i6 == jArr.length) {
            long[] jArr2 = new long[((i6 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i6);
            this.zzb = jArr2;
        }
        long[] jArr3 = this.zzb;
        int i7 = this.zzc;
        this.zzc = i7 + 1;
        jArr3[i7] = j6;
    }

    private zzla(long[] jArr, int i6) {
        this.zzb = jArr;
        this.zzc = i6;
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzg(((Long) obj).longValue());
        return true;
    }
}
