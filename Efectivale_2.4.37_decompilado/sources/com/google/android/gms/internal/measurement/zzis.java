package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class zzis extends zzio implements RandomAccess, zzkl, zzls {
    private static final zzis zza;
    private boolean[] zzb;
    private int zzc;

    static {
        zzis zzisVar = new zzis(new boolean[0], 0);
        zza = zzisVar;
        zzisVar.zzb();
    }

    zzis() {
        this(new boolean[10], 0);
    }

    private final String zzf(int i6) {
        return "Index:" + i6 + ", Size:" + this.zzc;
    }

    private final void zzg(int i6) {
        if (i6 >= 0 && i6 < this.zzc) {
        } else {
            throw new IndexOutOfBoundsException(zzf(i6));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i6, Object obj) {
        int i7;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        zzbP();
        if (i6 >= 0 && i6 <= (i7 = this.zzc)) {
            boolean[] zArr = this.zzb;
            if (i7 < zArr.length) {
                System.arraycopy(zArr, i6, zArr, i6 + 1, i7 - i6);
            } else {
                boolean[] zArr2 = new boolean[((i7 * 3) / 2) + 1];
                System.arraycopy(zArr, 0, zArr2, 0, i6);
                System.arraycopy(this.zzb, i6, zArr2, i6 + 1, this.zzc - i6);
                this.zzb = zArr2;
            }
            this.zzb[i6] = booleanValue;
            this.zzc++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(zzf(i6));
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zzbP();
        zzkm.zze(collection);
        if (!(collection instanceof zzis)) {
            return super.addAll(collection);
        }
        zzis zzisVar = (zzis) collection;
        int i6 = zzisVar.zzc;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.zzc;
        if (Integer.MAX_VALUE - i7 >= i6) {
            int i8 = i7 + i6;
            boolean[] zArr = this.zzb;
            if (i8 > zArr.length) {
                this.zzb = Arrays.copyOf(zArr, i8);
            }
            System.arraycopy(zzisVar.zzb, 0, this.zzb, this.zzc, zzisVar.zzc);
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
        if (!(obj instanceof zzis)) {
            return super.equals(obj);
        }
        zzis zzisVar = (zzis) obj;
        if (this.zzc != zzisVar.zzc) {
            return false;
        }
        boolean[] zArr = zzisVar.zzb;
        for (int i6 = 0; i6 < this.zzc; i6++) {
            if (this.zzb[i6] != zArr[i6]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i6) {
        zzg(i6);
        return Boolean.valueOf(this.zzb[i6]);
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i6 = 1;
        for (int i7 = 0; i7 < this.zzc; i7++) {
            i6 = (i6 * 31) + zzkm.zza(this.zzb[i7]);
        }
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i6 = this.zzc;
        for (int i7 = 0; i7 < i6; i7++) {
            if (this.zzb[i7] == booleanValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i6) {
        zzbP();
        zzg(i6);
        boolean[] zArr = this.zzb;
        boolean z6 = zArr[i6];
        if (i6 < this.zzc - 1) {
            System.arraycopy(zArr, i6 + 1, zArr, i6, (r2 - i6) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z6);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i6, int i7) {
        zzbP();
        if (i7 >= i6) {
            boolean[] zArr = this.zzb;
            System.arraycopy(zArr, i7, zArr, i6, this.zzc - i7);
            this.zzc -= i7 - i6;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i6, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        zzbP();
        zzg(i6);
        boolean[] zArr = this.zzb;
        boolean z6 = zArr[i6];
        zArr[i6] = booleanValue;
        return Boolean.valueOf(z6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzkl
    public final /* bridge */ /* synthetic */ zzkl zzd(int i6) {
        if (i6 >= this.zzc) {
            return new zzis(Arrays.copyOf(this.zzb, i6), this.zzc);
        }
        throw new IllegalArgumentException();
    }

    public final void zze(boolean z6) {
        zzbP();
        int i6 = this.zzc;
        boolean[] zArr = this.zzb;
        if (i6 == zArr.length) {
            boolean[] zArr2 = new boolean[((i6 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i6);
            this.zzb = zArr2;
        }
        boolean[] zArr3 = this.zzb;
        int i7 = this.zzc;
        this.zzc = i7 + 1;
        zArr3[i7] = z6;
    }

    private zzis(boolean[] zArr, int i6) {
        this.zzb = zArr;
        this.zzc = i6;
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zze(((Boolean) obj).booleanValue());
        return true;
    }
}
