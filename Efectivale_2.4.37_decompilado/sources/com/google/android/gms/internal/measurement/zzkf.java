package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class zzkf extends zzio implements RandomAccess, zzkj, zzls {
    private static final zzkf zza;
    private int[] zzb;
    private int zzc;

    static {
        zzkf zzkfVar = new zzkf(new int[0], 0);
        zza = zzkfVar;
        zzkfVar.zzb();
    }

    zzkf() {
        this(new int[10], 0);
    }

    public static zzkf zzf() {
        return zza;
    }

    private final String zzi(int i6) {
        return "Index:" + i6 + ", Size:" + this.zzc;
    }

    private final void zzj(int i6) {
        if (i6 >= 0 && i6 < this.zzc) {
        } else {
            throw new IndexOutOfBoundsException(zzi(i6));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i6, Object obj) {
        int i7;
        int intValue = ((Integer) obj).intValue();
        zzbP();
        if (i6 >= 0 && i6 <= (i7 = this.zzc)) {
            int[] iArr = this.zzb;
            if (i7 < iArr.length) {
                System.arraycopy(iArr, i6, iArr, i6 + 1, i7 - i6);
            } else {
                int[] iArr2 = new int[((i7 * 3) / 2) + 1];
                System.arraycopy(iArr, 0, iArr2, 0, i6);
                System.arraycopy(this.zzb, i6, iArr2, i6 + 1, this.zzc - i6);
                this.zzb = iArr2;
            }
            this.zzb[i6] = intValue;
            this.zzc++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(zzi(i6));
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zzbP();
        zzkm.zze(collection);
        if (!(collection instanceof zzkf)) {
            return super.addAll(collection);
        }
        zzkf zzkfVar = (zzkf) collection;
        int i6 = zzkfVar.zzc;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.zzc;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            int[] iArr = this.zzb;
            if (i8 > iArr.length) {
                this.zzb = Arrays.copyOf(iArr, i8);
            }
            System.arraycopy(zzkfVar.zzb, 0, this.zzb, this.zzc, zzkfVar.zzc);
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
        if (!(obj instanceof zzkf)) {
            return super.equals(obj);
        }
        zzkf zzkfVar = (zzkf) obj;
        if (this.zzc != zzkfVar.zzc) {
            return false;
        }
        int[] iArr = zzkfVar.zzb;
        for (int i6 = 0; i6 < this.zzc; i6++) {
            if (this.zzb[i6] != iArr[i6]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i6) {
        zzj(i6);
        return Integer.valueOf(this.zzb[i6]);
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.zzc; i7++) {
            i6 = (i6 * 31) + this.zzb[i7];
        }
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i6 = this.zzc;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.zzb[i7] == intValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        zzbP();
        zzj(i6);
        int[] iArr = this.zzb;
        int i7 = iArr[i6];
        if (i6 < this.zzc - 1) {
            System.arraycopy(iArr, i6 + 1, iArr, i6, (r2 - i6) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i7);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i6, int i7) {
        zzbP();
        if (i7 >= i6) {
            int[] iArr = this.zzb;
            System.arraycopy(iArr, i7, iArr, i6, this.zzc - i7);
            this.zzc -= i7 - i6;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i6, Object obj) {
        int intValue = ((Integer) obj).intValue();
        zzbP();
        zzj(i6);
        int[] iArr = this.zzb;
        int i7 = iArr[i6];
        iArr[i6] = intValue;
        return Integer.valueOf(i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    public final int zze(int i6) {
        zzj(i6);
        return this.zzb[i6];
    }

    @Override // com.google.android.gms.internal.measurement.zzkl
    /* renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final zzkj zzd(int i6) {
        if (i6 >= this.zzc) {
            return new zzkf(Arrays.copyOf(this.zzb, i6), this.zzc);
        }
        throw new IllegalArgumentException();
    }

    public final void zzh(int i6) {
        zzbP();
        int i7 = this.zzc;
        int[] iArr = this.zzb;
        if (i7 == iArr.length) {
            int[] iArr2 = new int[((i7 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i7);
            this.zzb = iArr2;
        }
        int[] iArr3 = this.zzb;
        int i8 = this.zzc;
        this.zzc = i8 + 1;
        iArr3[i8] = i6;
    }

    private zzkf(int[] iArr, int i6) {
        this.zzb = iArr;
        this.zzc = i6;
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzh(((Integer) obj).intValue());
        return true;
    }
}
