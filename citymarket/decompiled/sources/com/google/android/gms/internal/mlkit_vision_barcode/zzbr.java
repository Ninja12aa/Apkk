package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
final class zzbr<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Object zzd = new Object();
    transient int[] zza;
    transient Object[] zzb;
    transient Object[] zzc;
    private transient Object zze;
    private transient int zzf;
    private transient int zzg;
    private transient Set<K> zzh;
    private transient Set<Map.Entry<K, V>> zzi;
    private transient Collection<V> zzj;

    zzbr() {
        zza(3);
    }

    static /* synthetic */ int zzn(zzbr zzbrVar) {
        int i10 = zzbrVar.zzg;
        zzbrVar.zzg = i10 - 1;
        return i10;
    }

    private final void zzo(int i10) {
        this.zzf = ((32 - Integer.numberOfLeadingZeros(i10)) & 31) | (this.zzf & (-32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzp() {
        return (1 << (this.zzf & 31)) - 1;
    }

    private final int zzq(int i10, int i11, int i12, int i13) {
        Object zza = zzbs.zza(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            zzbs.zzc(zza, i12 & i14, i13 + 1);
        }
        Object obj = this.zze;
        int[] iArr = this.zza;
        for (int i15 = 0; i15 <= i10; i15++) {
            int zzb = zzbs.zzb(obj, i15);
            while (zzb != 0) {
                int i16 = zzb - 1;
                int i17 = iArr[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int zzb2 = zzbs.zzb(zza, i19);
                zzbs.zzc(zza, i19, zzb);
                iArr[i16] = ((~i14) & i18) | (zzb2 & i14);
                zzb = i17 & i10;
            }
        }
        this.zze = zza;
        zzo(i14);
        return i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzr(Object obj) {
        if (zzb()) {
            return -1;
        }
        int zzb = zzbt.zzb(obj);
        int zzp = zzp();
        int zzb2 = zzbs.zzb(this.zze, zzb & zzp);
        if (zzb2 != 0) {
            int i10 = ~zzp;
            int i11 = zzb & i10;
            do {
                int i12 = zzb2 - 1;
                int i13 = this.zza[i12];
                if ((i13 & i10) == i11 && zzam.zza(obj, this.zzb[i12])) {
                    return i12;
                }
                zzb2 = i13 & zzp;
            } while (zzb2 != 0);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzs(Object obj) {
        if (zzb()) {
            return zzd;
        }
        int zzp = zzp();
        int zze = zzbs.zze(obj, null, zzp, this.zze, this.zza, this.zzb, null);
        if (zze == -1) {
            return zzd;
        }
        Object obj2 = this.zzc[zze];
        zze(zze, zzp);
        this.zzg--;
        zzd();
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (zzb()) {
            return;
        }
        zzd();
        Map<K, V> zzc = zzc();
        if (zzc != null) {
            this.zzf = zzcy.zza(size(), 3, 1073741823);
            zzc.clear();
            this.zze = null;
        } else {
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
        }
        this.zzg = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map<K, V> zzc = zzc();
        return zzc != null ? zzc.containsKey(obj) : zzr(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map<K, V> zzc = zzc();
        if (zzc != null) {
            return zzc.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.zzg; i10++) {
            if (zzam.zza(obj, this.zzc[i10])) {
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
    public final V get(Object obj) {
        Map<K, V> zzc = zzc();
        if (zzc != null) {
            return zzc.get(obj);
        }
        int zzr = zzr(obj);
        if (zzr == -1) {
            return null;
        }
        return (V) this.zzc[zzr];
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
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e6  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final V put(K k10, V v10) {
        int length;
        int min;
        if (zzb()) {
            zzaq.zza(zzb(), "Arrays already allocated");
            int i10 = this.zzf;
            int max = Math.max(i10 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = Ints.MAX_POWER_OF_TWO;
            }
            int max2 = Math.max(4, highestOneBit);
            this.zze = zzbs.zza(max2);
            zzo(max2 - 1);
            this.zza = new int[i10];
            this.zzb = new Object[i10];
            this.zzc = new Object[i10];
        }
        Map<K, V> zzc = zzc();
        if (zzc != null) {
            return zzc.put(k10, v10);
        }
        int[] iArr = this.zza;
        Object[] objArr = this.zzb;
        Object[] objArr2 = this.zzc;
        int i11 = this.zzg;
        int i12 = i11 + 1;
        int zzb = zzbt.zzb(k10);
        int zzp = zzp();
        int i13 = zzb & zzp;
        int zzb2 = zzbs.zzb(this.zze, i13);
        if (zzb2 == 0) {
            if (i12 <= zzp) {
                zzbs.zzc(this.zze, i13, i12);
                length = this.zza.length;
                if (i12 > length && (min = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
                    this.zza = Arrays.copyOf(this.zza, min);
                    this.zzb = Arrays.copyOf(this.zzb, min);
                    this.zzc = Arrays.copyOf(this.zzc, min);
                }
                this.zza[i11] = (~zzp) & zzb;
                this.zzb[i11] = k10;
                this.zzc[i11] = v10;
                this.zzg = i12;
                zzd();
                return null;
            }
            zzp = zzq(zzp, zzbs.zzd(zzp), zzb, i11);
            length = this.zza.length;
            if (i12 > length) {
                this.zza = Arrays.copyOf(this.zza, min);
                this.zzb = Arrays.copyOf(this.zzb, min);
                this.zzc = Arrays.copyOf(this.zzc, min);
            }
            this.zza[i11] = (~zzp) & zzb;
            this.zzb[i11] = k10;
            this.zzc[i11] = v10;
            this.zzg = i12;
            zzd();
            return null;
        }
        int i14 = ~zzp;
        int i15 = zzb & i14;
        int i16 = 0;
        while (true) {
            int i17 = zzb2 - 1;
            int i18 = iArr[i17];
            int i19 = i18 & i14;
            if (i19 == i15 && zzam.zza(k10, objArr[i17])) {
                V v11 = (V) objArr2[i17];
                objArr2[i17] = v10;
                return v11;
            }
            int i20 = i18 & zzp;
            i16++;
            if (i20 != 0) {
                zzb2 = i20;
            } else {
                if (i16 >= 9) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(zzp() + 1, 1.0f);
                    int zzf = zzf();
                    while (zzf >= 0) {
                        linkedHashMap.put(this.zzb[zzf], this.zzc[zzf]);
                        zzf = zzg(zzf);
                    }
                    this.zze = linkedHashMap;
                    this.zza = null;
                    this.zzb = null;
                    this.zzc = null;
                    zzd();
                    return (V) linkedHashMap.put(k10, v10);
                }
                if (i12 <= zzp) {
                    iArr[i17] = (i12 & zzp) | i19;
                }
            }
        }
        length = this.zza.length;
        if (i12 > length) {
        }
        this.zza[i11] = (~zzp) & zzb;
        this.zzb[i11] = k10;
        this.zzc[i11] = v10;
        this.zzg = i12;
        zzd();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        Map<K, V> zzc = zzc();
        if (zzc != null) {
            return zzc.remove(obj);
        }
        V v10 = (V) zzs(obj);
        if (v10 == zzd) {
            return null;
        }
        return v10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map<K, V> zzc = zzc();
        return zzc != null ? zzc.size() : this.zzg;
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

    final void zza(int i10) {
        this.zzf = zzcy.zza(12, 1, 1073741823);
    }

    final boolean zzb() {
        return this.zze == null;
    }

    final Map<K, V> zzc() {
        Object obj = this.zze;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    final void zzd() {
        this.zzf += 32;
    }

    final void zze(int i10, int i11) {
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            this.zzb[i10] = null;
            this.zzc[i10] = null;
            this.zza[i10] = 0;
            return;
        }
        Object[] objArr = this.zzb;
        Object obj = objArr[i12];
        objArr[i10] = obj;
        Object[] objArr2 = this.zzc;
        objArr2[i10] = objArr2[i12];
        objArr[i12] = null;
        objArr2[i12] = null;
        int[] iArr = this.zza;
        iArr[i10] = iArr[i12];
        iArr[i12] = 0;
        int zzb = zzbt.zzb(obj) & i11;
        int zzb2 = zzbs.zzb(this.zze, zzb);
        if (zzb2 == size) {
            zzbs.zzc(this.zze, zzb, i10 + 1);
            return;
        }
        while (true) {
            int i13 = zzb2 - 1;
            int[] iArr2 = this.zza;
            int i14 = iArr2[i13];
            int i15 = i14 & i11;
            if (i15 == size) {
                iArr2[i13] = ((i10 + 1) & i11) | ((~i11) & i14);
                return;
            }
            zzb2 = i15;
        }
    }

    final int zzf() {
        return isEmpty() ? -1 : 0;
    }

    final int zzg(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.zzg) {
            return i11;
        }
        return -1;
    }

    zzbr(int i10) {
        zza(12);
    }
}
