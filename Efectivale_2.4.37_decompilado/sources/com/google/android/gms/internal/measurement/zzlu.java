package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class zzlu extends zzio implements RandomAccess {
    private static final zzlu zza;
    private Object[] zzb;
    private int zzc;

    static {
        zzlu zzluVar = new zzlu(new Object[0], 0);
        zza = zzluVar;
        zzluVar.zzb();
    }

    zzlu() {
        this(new Object[10], 0);
    }

    public static zzlu zze() {
        return zza;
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
    public final void add(int i6, Object obj) {
        int i7;
        zzbP();
        if (i6 >= 0 && i6 <= (i7 = this.zzc)) {
            Object[] objArr = this.zzb;
            if (i7 < objArr.length) {
                System.arraycopy(objArr, i6, objArr, i6 + 1, i7 - i6);
            } else {
                Object[] objArr2 = new Object[((i7 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i6);
                System.arraycopy(this.zzb, i6, objArr2, i6 + 1, this.zzc - i6);
                this.zzb = objArr2;
            }
            this.zzb[i6] = obj;
            this.zzc++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(zzf(i6));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i6) {
        zzg(i6);
        return this.zzb[i6];
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.List
    public final Object remove(int i6) {
        zzbP();
        zzg(i6);
        Object[] objArr = this.zzb;
        Object obj = objArr[i6];
        if (i6 < this.zzc - 1) {
            System.arraycopy(objArr, i6 + 1, objArr, i6, (r2 - i6) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.List
    public final Object set(int i6, Object obj) {
        zzbP();
        zzg(i6);
        Object[] objArr = this.zzb;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzkl
    public final /* bridge */ /* synthetic */ zzkl zzd(int i6) {
        if (i6 >= this.zzc) {
            return new zzlu(Arrays.copyOf(this.zzb, i6), this.zzc);
        }
        throw new IllegalArgumentException();
    }

    private zzlu(Object[] objArr, int i6) {
        this.zzb = objArr;
        this.zzc = i6;
    }

    @Override // com.google.android.gms.internal.measurement.zzio, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        zzbP();
        int i6 = this.zzc;
        Object[] objArr = this.zzb;
        if (i6 == objArr.length) {
            this.zzb = Arrays.copyOf(objArr, ((i6 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.zzb;
        int i7 = this.zzc;
        this.zzc = i7 + 1;
        objArr2[i7] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
