package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import org.apache.tika.fork.ForkServer;

/* loaded from: classes.dex */
final class zzau<K, V> extends zzan<K, V> {
    private static final zzan<Object, Object> zza = new zzau(null, new Object[0], 0);
    private final transient Object zzb;
    private final transient Object[] zzc;
    private final transient int zzd;

    private zzau(Object obj, Object[] objArr, int i9) {
        this.zzb = obj;
        this.zzc = objArr;
        this.zzd = i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x009f A[RETURN] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzan, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final V get(Object obj) {
        V v9;
        Object obj2 = this.zzb;
        Object[] objArr = this.zzc;
        int i9 = this.zzd;
        if (obj != null) {
            if (i9 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    v9 = (V) objArr[1];
                    Objects.requireNonNull(v9);
                }
            } else if (obj2 != null) {
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    int length = bArr.length - 1;
                    int zza2 = zzaf.zza(obj.hashCode());
                    while (true) {
                        int i10 = zza2 & length;
                        int i11 = bArr[i10] & ForkServer.ERROR;
                        if (i11 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i11])) {
                            v9 = (V) objArr[i11 ^ 1];
                            break;
                        }
                        zza2 = i10 + 1;
                    }
                } else if (obj2 instanceof short[]) {
                    short[] sArr = (short[]) obj2;
                    int length2 = sArr.length - 1;
                    int zza3 = zzaf.zza(obj.hashCode());
                    while (true) {
                        int i12 = zza3 & length2;
                        int i13 = sArr[i12] & 65535;
                        if (i13 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[i13])) {
                            v9 = (V) objArr[i13 ^ 1];
                            break;
                        }
                        zza3 = i12 + 1;
                    }
                } else {
                    int[] iArr = (int[]) obj2;
                    int length3 = iArr.length - 1;
                    int zza4 = zzaf.zza(obj.hashCode());
                    while (true) {
                        int i14 = zza4 & length3;
                        int i15 = iArr[i14];
                        if (i15 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i15])) {
                            v9 = (V) objArr[i15 ^ 1];
                            break;
                        }
                        zza4 = i14 + 1;
                    }
                }
            }
            if (v9 != null) {
                return null;
            }
            return v9;
        }
        v9 = null;
        if (v9 != null) {
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzan
    public final zzai<V> zza() {
        return new zzay(this.zzc, 1, this.zzd);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzan
    public final zzas<Map.Entry<K, V>> zzb() {
        return new zzat(this, this.zzc, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzan
    public final zzas<K> zzc() {
        return new zzav(this, new zzay(this.zzc, 0, this.zzd));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzan
    public final boolean zzd() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01d5  */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <K, V> zzau<K, V> zza(int i9, Object[] objArr, zzaq<K, V> zzaqVar) {
        int i10;
        boolean z8;
        int i11;
        char c3;
        Object obj;
        char c9;
        short[] sArr;
        boolean z9;
        int i12;
        ?? r16;
        boolean z10;
        boolean z11;
        int i13 = i9;
        Object[] objArr2 = objArr;
        if (i13 == 0) {
            return (zzau) zza;
        }
        Object obj2 = null;
        boolean z12 = false;
        int i14 = 1;
        if (i13 == 1) {
            Object obj3 = objArr2[0];
            Objects.requireNonNull(obj3);
            Object obj4 = objArr2[1];
            Objects.requireNonNull(obj4);
            zzag.zza(obj3, obj4);
            return new zzau<>(null, objArr2, 1);
        }
        zzw.zzb(i13, objArr2.length >> 1);
        char c10 = 2;
        int max = Math.max(i13, 2);
        if (max < 751619276) {
            i10 = Integer.highestOneBit(max - 1) << 1;
            while (i10 * 0.7d < max) {
                i10 <<= 1;
            }
        } else {
            i10 = 1073741824;
            zzw.zza(max < 1073741824, "collection too large");
        }
        if (i13 == 1) {
            Object obj5 = objArr2[0];
            Objects.requireNonNull(obj5);
            Object obj6 = objArr2[1];
            Objects.requireNonNull(obj6);
            zzag.zza(obj5, obj6);
            z11 = false;
            i11 = 1;
        } else {
            int i15 = i10 - 1;
            if (i10 <= 128) {
                byte[] bArr = new byte[i10];
                Arrays.fill(bArr, (byte) -1);
                int i16 = 0;
                int i17 = 0;
                while (i16 < i13) {
                    int i18 = i16 * 2;
                    int i19 = i17 * 2;
                    Object obj7 = objArr2[i18];
                    Objects.requireNonNull(obj7);
                    Object obj8 = objArr2[i18 ^ i14];
                    Objects.requireNonNull(obj8);
                    zzag.zza(obj7, obj8);
                    int zza2 = zzaf.zza(obj7.hashCode());
                    while (true) {
                        int i20 = zza2 & i15;
                        z9 = z12;
                        i12 = i14;
                        int i21 = bArr[i20] & ForkServer.ERROR;
                        if (i21 == 255) {
                            bArr[i20] = (byte) i19;
                            if (i17 < i16) {
                                objArr2[i19] = obj7;
                                objArr2[i19 ^ 1] = obj8;
                            }
                            i17++;
                        } else {
                            if (obj7.equals(objArr2[i21])) {
                                int i22 = i21 ^ 1;
                                Object obj9 = objArr2[i22];
                                Objects.requireNonNull(obj9);
                                obj2 = new zzap(obj7, obj8, obj9);
                                objArr2[i22] = obj8;
                                break;
                            }
                            zza2 = i20 + 1;
                            z12 = z9;
                            i14 = i12;
                        }
                    }
                    i16++;
                    z12 = z9;
                    i14 = i12;
                }
                z8 = z12;
                i11 = i14;
                if (i17 == i13) {
                    c3 = 2;
                    obj = bArr;
                    r16 = z8;
                    z10 = obj instanceof Object[];
                    Object obj10 = obj;
                    if (z10) {
                        Object[] objArr3 = (Object[]) obj;
                        zzap zzapVar = (zzap) objArr3[c3];
                        if (zzaqVar == null) {
                            throw zzapVar.zza();
                        }
                        zzaqVar.zza = zzapVar;
                        Object obj11 = objArr3[r16];
                        int intValue = ((Integer) objArr3[i11]).intValue();
                        objArr2 = Arrays.copyOf(objArr2, intValue << 1);
                        obj10 = obj11;
                        i13 = intValue;
                    }
                    return new zzau<>(obj10, objArr2, i13);
                }
                sArr = new Object[3];
                sArr[z8 ? 1 : 0] = bArr;
                sArr[i11] = Integer.valueOf(i17);
                sArr[2] = obj2;
                obj2 = sArr;
                z11 = z8;
            } else {
                z8 = false;
                i11 = 1;
                if (i10 > 32768) {
                    int[] iArr = new int[i10];
                    Arrays.fill(iArr, -1);
                    int i23 = 0;
                    int i24 = 0;
                    while (i23 < i13) {
                        int i25 = i23 * 2;
                        int i26 = i24 * 2;
                        Object obj12 = objArr2[i25];
                        Objects.requireNonNull(obj12);
                        Object obj13 = objArr2[i25 ^ 1];
                        Objects.requireNonNull(obj13);
                        zzag.zza(obj12, obj13);
                        int zza3 = zzaf.zza(obj12.hashCode());
                        while (true) {
                            int i27 = zza3 & i15;
                            int i28 = iArr[i27];
                            if (i28 == -1) {
                                iArr[i27] = i26;
                                if (i24 < i23) {
                                    objArr2[i26] = obj12;
                                    objArr2[i26 ^ 1] = obj13;
                                }
                                i24++;
                                c9 = c10;
                            } else {
                                c9 = c10;
                                if (obj12.equals(objArr2[i28])) {
                                    int i29 = i28 ^ 1;
                                    Object obj14 = objArr2[i29];
                                    Objects.requireNonNull(obj14);
                                    obj2 = new zzap(obj12, obj13, obj14);
                                    objArr2[i29] = obj13;
                                    break;
                                }
                                zza3 = i27 + 1;
                                c10 = c9;
                            }
                        }
                        i23++;
                        c10 = c9;
                    }
                    c3 = c10;
                    if (i24 == i13) {
                        obj = iArr;
                        r16 = z8;
                    } else {
                        Object[] objArr4 = new Object[3];
                        objArr4[0] = iArr;
                        objArr4[1] = Integer.valueOf(i24);
                        objArr4[c3] = obj2;
                        obj = objArr4;
                        r16 = z8;
                    }
                    z10 = obj instanceof Object[];
                    Object obj102 = obj;
                    if (z10) {
                    }
                    return new zzau<>(obj102, objArr2, i13);
                }
                sArr = new short[i10];
                Arrays.fill(sArr, (short) -1);
                int i30 = 0;
                for (int i31 = 0; i31 < i13; i31++) {
                    int i32 = i31 * 2;
                    int i33 = i30 * 2;
                    Object obj15 = objArr2[i32];
                    Objects.requireNonNull(obj15);
                    Object obj16 = objArr2[i32 ^ 1];
                    Objects.requireNonNull(obj16);
                    zzag.zza(obj15, obj16);
                    int zza4 = zzaf.zza(obj15.hashCode());
                    while (true) {
                        int i34 = zza4 & i15;
                        int i35 = sArr[i34] & 65535;
                        if (i35 == 65535) {
                            sArr[i34] = (short) i33;
                            if (i30 < i31) {
                                objArr2[i33] = obj15;
                                objArr2[i33 ^ 1] = obj16;
                            }
                            i30++;
                        } else {
                            if (obj15.equals(objArr2[i35])) {
                                int i36 = i35 ^ 1;
                                Object obj17 = objArr2[i36];
                                Objects.requireNonNull(obj17);
                                obj2 = new zzap(obj15, obj16, obj17);
                                objArr2[i36] = obj16;
                                break;
                            }
                            zza4 = i34 + 1;
                        }
                    }
                }
                if (i30 != i13) {
                    obj2 = new Object[]{sArr, Integer.valueOf(i30), obj2};
                    z11 = z8;
                }
                obj2 = sArr;
                z11 = z8;
            }
        }
        c3 = 2;
        obj = obj2;
        r16 = z11;
        z10 = obj instanceof Object[];
        Object obj1022 = obj;
        if (z10) {
        }
        return new zzau<>(obj1022, objArr2, i13);
    }
}
