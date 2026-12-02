package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.2.0 */
/* loaded from: classes.dex */
public final class zzbr<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Object zzd = new Object();

    @NullableDecl
    transient int[] zza;

    @NullableDecl
    transient Object[] zzb;

    @NullableDecl
    transient Object[] zzc;

    @NullableDecl
    private transient Object zze;
    private transient int zzf;
    private transient int zzg;

    @NullableDecl
    private transient Set<K> zzh;

    @NullableDecl
    private transient Set<Map.Entry<K, V>> zzi;

    @NullableDecl
    private transient Collection<V> zzj;

    zzbr() {
        zzl(3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int zzd(zzbr zzbrVar) {
        int i = zzbrVar.zzg;
        zzbrVar.zzg = i - 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzo() {
        return (1 << (this.zzf & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzp(@NullableDecl Object obj) {
        if (zzn()) {
            return -1;
        }
        int zza = zzbt.zza(obj);
        int zzo = zzo();
        int zzc = zzbs.zzc(this.zze, zza & zzo);
        if (zzc != 0) {
            int i = ~zzo;
            int i2 = zza & i;
            do {
                int i3 = zzc - 1;
                int i4 = this.zza[i3];
                if ((i4 & i) == i2 && zzam.zza(obj, this.zzb[i3])) {
                    return i3;
                }
                zzc = i4 & zzo;
            } while (zzc != 0);
        }
        return -1;
    }

    private final int zzq(int i, int i2, int i3, int i4) {
        Object zzd2 = zzbs.zzd(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            zzbs.zze(zzd2, i3 & i5, i4 + 1);
        }
        Object obj = this.zze;
        int[] iArr = this.zza;
        for (int i6 = 0; i6 <= i; i6++) {
            int zzc = zzbs.zzc(obj, i6);
            while (zzc != 0) {
                int i7 = zzc - 1;
                int i8 = iArr[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int zzc2 = zzbs.zzc(zzd2, i10);
                zzbs.zze(zzd2, i10, zzc);
                iArr[i7] = ((~i5) & i9) | (zzc2 & i5);
                zzc = i8 & i;
            }
        }
        this.zze = zzd2;
        zzs(i5);
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NullableDecl
    public final Object zzr(@NullableDecl Object obj) {
        if (zzn()) {
            return zzd;
        }
        int zzo = zzo();
        int zzb = zzbs.zzb(obj, null, zzo, this.zze, this.zza, this.zzb, null);
        if (zzb == -1) {
            return zzd;
        }
        Object obj2 = this.zzc[zzb];
        zzm(zzb, zzo);
        this.zzg--;
        zzk();
        return obj2;
    }

    private final void zzs(int i) {
        this.zzf = ((32 - Integer.numberOfLeadingZeros(i)) & 31) | (this.zzf & (-32));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (zzn()) {
            return;
        }
        zzk();
        Map<K, V> zzj = zzj();
        if (zzj != null) {
            this.zzf = zzct.zza(size(), 3, 1073741823);
            zzj.clear();
            this.zze = null;
            this.zzg = 0;
            return;
        }
        Arrays.fill(this.zzb, 0, this.zzg, (Object) null);
        Arrays.fill(this.zzc, 0, this.zzg, (Object) null);
        Object obj = this.zze;
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(this.zza, 0, this.zzg, 0);
        this.zzg = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(@NullableDecl Object obj) {
        Map<K, V> zzj = zzj();
        if (zzj != null) {
            return zzj.containsKey(obj);
        }
        return zzp(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(@NullableDecl Object obj) {
        Map<K, V> zzj = zzj();
        if (zzj != null) {
            return zzj.containsValue(obj);
        }
        for (int i = 0; i < this.zzg; i++) {
            if (zzam.zza(obj, this.zzc[i])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.zzi;
        if (set != null) {
            return set;
        }
        zzbm zzbmVar = new zzbm(this);
        this.zzi = zzbmVar;
        return zzbmVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(@NullableDecl Object obj) {
        Map<K, V> zzj = zzj();
        if (zzj != null) {
            return zzj.get(obj);
        }
        int zzp = zzp(obj);
        if (zzp == -1) {
            return null;
        }
        return (V) this.zzc[zzp];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        Set<K> set = this.zzh;
        if (set != null) {
            return set;
        }
        zzbo zzboVar = new zzbo(this);
        this.zzh = zzboVar;
        return zzboVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    @NullableDecl
    public final V put(@NullableDecl K k, @NullableDecl V v) {
        int min;
        if (zzn()) {
            zzaq.zzd(zzn(), "Arrays already allocated");
            int i = this.zzf;
            int max = Math.max(i + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.zze = zzbs.zzd(max2);
            zzs(max2 - 1);
            this.zza = new int[i];
            this.zzb = new Object[i];
            this.zzc = new Object[i];
        }
        Map<K, V> zzj = zzj();
        if (zzj != null) {
            return zzj.put(k, v);
        }
        int[] iArr = this.zza;
        Object[] objArr = this.zzb;
        Object[] objArr2 = this.zzc;
        int i2 = this.zzg;
        int i3 = i2 + 1;
        int zza = zzbt.zza(k);
        int zzo = zzo();
        int i4 = zza & zzo;
        int zzc = zzbs.zzc(this.zze, i4);
        if (zzc != 0) {
            int i5 = ~zzo;
            int i6 = zza & i5;
            int i7 = 0;
            while (true) {
                int i8 = zzc - 1;
                int i9 = iArr[i8];
                int i10 = i9 & i5;
                if (i10 == i6 && zzam.zza(k, objArr[i8])) {
                    V v2 = (V) objArr2[i8];
                    objArr2[i8] = v;
                    return v2;
                }
                int i11 = i9 & zzo;
                i7++;
                if (i11 != 0) {
                    zzc = i11;
                } else {
                    if (i7 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(zzo() + 1, 1.0f);
                        int zze = zze();
                        while (zze >= 0) {
                            linkedHashMap.put(this.zzb[zze], this.zzc[zze]);
                            zze = zzf(zze);
                        }
                        this.zze = linkedHashMap;
                        this.zza = null;
                        this.zzb = null;
                        this.zzc = null;
                        zzk();
                        return (V) linkedHashMap.put(k, v);
                    }
                    if (i3 > zzo) {
                        zzo = zzq(zzo, zzbs.zza(zzo), zza, i2);
                    } else {
                        iArr[i8] = (i3 & zzo) | i10;
                    }
                }
            }
        } else if (i3 > zzo) {
            zzo = zzq(zzo, zzbs.zza(zzo), zza, i2);
        } else {
            zzbs.zze(this.zze, i4, i3);
        }
        int length = this.zza.length;
        if (i3 > length && (min = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.zza = Arrays.copyOf(this.zza, min);
            this.zzb = Arrays.copyOf(this.zzb, min);
            this.zzc = Arrays.copyOf(this.zzc, min);
        }
        this.zza[i2] = (~zzo) & zza;
        this.zzb[i2] = k;
        this.zzc[i2] = v;
        this.zzg = i3;
        zzk();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @NullableDecl
    public final V remove(@NullableDecl Object obj) {
        Map<K, V> zzj = zzj();
        if (zzj != null) {
            return zzj.remove(obj);
        }
        V v = (V) zzr(obj);
        if (v == zzd) {
            return null;
        }
        return v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map<K, V> zzj = zzj();
        return zzj != null ? zzj.size() : this.zzg;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        Collection<V> collection = this.zzj;
        if (collection != null) {
            return collection;
        }
        zzbq zzbqVar = new zzbq(this);
        this.zzj = zzbqVar;
        return zzbqVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zze() {
        return isEmpty() ? -1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzf(int i) {
        int i2 = i + 1;
        if (i2 < this.zzg) {
            return i2;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NullableDecl
    public final Map<K, V> zzj() {
        Object obj = this.zze;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzk() {
        this.zzf += 32;
    }

    final void zzl(int i) {
        this.zzf = zzct.zza(12, 1, 1073741823);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzm(int i, int i2) {
        int size = size() - 1;
        if (i < size) {
            Object[] objArr = this.zzb;
            Object obj = objArr[size];
            objArr[i] = obj;
            Object[] objArr2 = this.zzc;
            objArr2[i] = objArr2[size];
            objArr[size] = null;
            objArr2[size] = null;
            int[] iArr = this.zza;
            iArr[i] = iArr[size];
            iArr[size] = 0;
            int zza = zzbt.zza(obj) & i2;
            int zzc = zzbs.zzc(this.zze, zza);
            int i3 = size + 1;
            if (zzc == i3) {
                zzbs.zze(this.zze, zza, i + 1);
                return;
            }
            while (true) {
                int i4 = zzc - 1;
                int[] iArr2 = this.zza;
                int i5 = iArr2[i4];
                int i6 = i5 & i2;
                if (i6 == i3) {
                    iArr2[i4] = ((i + 1) & i2) | ((~i2) & i5);
                    return;
                }
                zzc = i6;
            }
        } else {
            this.zzb[i] = null;
            this.zzc[i] = null;
            this.zza[i] = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzn() {
        return this.zze == null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbr(int i) {
        zzl(12);
    }
}
