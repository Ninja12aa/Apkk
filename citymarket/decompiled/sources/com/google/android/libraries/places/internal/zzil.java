package com.google.android.libraries.places.internal;

import com.google.common.primitives.Ints;
import com.google.common.primitives.UnsignedBytes;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;

/* loaded from: classes2.dex */
final class zzil extends zzhv {
    static final zzhv zza = new zzil(null, new Object[0], 0);
    final transient Object[] zzb;
    private final transient Object zzc;
    private final transient int zzd;

    private zzil(Object obj, Object[] objArr, int i10) {
        this.zzc = obj;
        this.zzb = objArr;
        this.zzd = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v4, types: [int[]] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object[]] */
    static zzil zzf(int i10, Object[] objArr, zzhu zzhuVar) {
        int i11;
        short[] sArr;
        Object[] objArr2;
        int i12 = i10;
        Object[] objArr3 = objArr;
        if (i12 == 0) {
            return (zzil) zza;
        }
        Object obj = null;
        if (i12 == 1) {
            Object obj2 = objArr3[0];
            obj2.getClass();
            Object obj3 = objArr3[1];
            obj3.getClass();
            zzhh.zza(obj2, obj3);
            return new zzil(null, objArr3, 1);
        }
        zzha.zzb(i12, objArr3.length >> 1, FirebaseAnalytics.Param.INDEX);
        char c10 = 2;
        int max = Math.max(i12, 2);
        if (max < 751619276) {
            i11 = Integer.highestOneBit(max - 1);
            do {
                i11 += i11;
            } while (i11 * 0.7d < max);
        } else {
            i11 = Ints.MAX_POWER_OF_TWO;
            zzha.zze(max < 1073741824, "collection too large");
        }
        if (i12 == 1) {
            Object obj4 = objArr3[0];
            obj4.getClass();
            Object obj5 = objArr3[1];
            obj5.getClass();
            zzhh.zza(obj4, obj5);
        } else {
            int i13 = i11 - 1;
            char c11 = 65535;
            if (i11 <= 128) {
                byte[] bArr = new byte[i11];
                Arrays.fill(bArr, (byte) -1);
                int i14 = 0;
                for (int i15 = 0; i15 < i12; i15++) {
                    int i16 = i15 + i15;
                    int i17 = i14 + i14;
                    Object obj6 = objArr3[i16];
                    obj6.getClass();
                    Object obj7 = objArr3[i16 ^ 1];
                    obj7.getClass();
                    zzhh.zza(obj6, obj7);
                    int zza2 = zzho.zza(obj6.hashCode());
                    while (true) {
                        int i18 = zza2 & i13;
                        int i19 = bArr[i18] & UnsignedBytes.MAX_VALUE;
                        if (i19 == 255) {
                            bArr[i18] = (byte) i17;
                            if (i14 < i15) {
                                objArr3[i17] = obj6;
                                objArr3[i17 ^ 1] = obj7;
                            }
                            i14++;
                        } else {
                            if (obj6.equals(objArr3[i19])) {
                                int i20 = i19 ^ 1;
                                Object obj8 = objArr3[i20];
                                obj8.getClass();
                                zzht zzhtVar = new zzht(obj6, obj7, obj8);
                                objArr3[i20] = obj7;
                                obj = zzhtVar;
                                break;
                            }
                            zza2 = i18 + 1;
                        }
                    }
                }
                if (i14 == i12) {
                    obj = bArr;
                    c10 = 2;
                } else {
                    sArr = new Object[]{bArr, Integer.valueOf(i14), obj};
                }
            } else if (i11 <= 32768) {
                sArr = new short[i11];
                Arrays.fill(sArr, (short) -1);
                int i21 = 0;
                for (int i22 = 0; i22 < i12; i22++) {
                    int i23 = i22 + i22;
                    int i24 = i21 + i21;
                    Object obj9 = objArr3[i23];
                    obj9.getClass();
                    Object obj10 = objArr3[i23 ^ 1];
                    obj10.getClass();
                    zzhh.zza(obj9, obj10);
                    int zza3 = zzho.zza(obj9.hashCode());
                    while (true) {
                        int i25 = zza3 & i13;
                        char c12 = (char) sArr[i25];
                        if (c12 == 65535) {
                            sArr[i25] = (short) i24;
                            if (i21 < i22) {
                                objArr3[i24] = obj9;
                                objArr3[i24 ^ 1] = obj10;
                            }
                            i21++;
                        } else {
                            if (obj9.equals(objArr3[c12])) {
                                int i26 = c12 ^ 1;
                                Object obj11 = objArr3[i26];
                                obj11.getClass();
                                zzht zzhtVar2 = new zzht(obj9, obj10, obj11);
                                objArr3[i26] = obj10;
                                obj = zzhtVar2;
                                break;
                            }
                            zza3 = i25 + 1;
                        }
                    }
                }
                if (i21 != i12) {
                    c10 = 2;
                    objArr2 = new Object[]{sArr, Integer.valueOf(i21), obj};
                    obj = objArr2;
                }
            } else {
                sArr = new int[i11];
                Arrays.fill((int[]) sArr, -1);
                int i27 = 0;
                int i28 = 0;
                while (i27 < i12) {
                    int i29 = i27 + i27;
                    int i30 = i28 + i28;
                    Object obj12 = objArr3[i29];
                    obj12.getClass();
                    Object obj13 = objArr3[i29 ^ 1];
                    obj13.getClass();
                    zzhh.zza(obj12, obj13);
                    int zza4 = zzho.zza(obj12.hashCode());
                    while (true) {
                        int i31 = zza4 & i13;
                        ?? r15 = sArr[i31];
                        if (r15 == c11) {
                            sArr[i31] = i30;
                            if (i28 < i27) {
                                objArr3[i30] = obj12;
                                objArr3[i30 ^ 1] = obj13;
                            }
                            i28++;
                        } else {
                            if (obj12.equals(objArr3[r15])) {
                                int i32 = r15 ^ 1;
                                Object obj14 = objArr3[i32];
                                obj14.getClass();
                                zzht zzhtVar3 = new zzht(obj12, obj13, obj14);
                                objArr3[i32] = obj13;
                                obj = zzhtVar3;
                                break;
                            }
                            zza4 = i31 + 1;
                            c11 = 65535;
                        }
                    }
                    i27++;
                    c11 = 65535;
                }
                if (i28 != i12) {
                    c10 = 2;
                    objArr2 = new Object[]{sArr, Integer.valueOf(i28), obj};
                    obj = objArr2;
                }
            }
            obj = sArr;
            c10 = 2;
        }
        boolean z10 = obj instanceof Object[];
        Object obj15 = obj;
        if (z10) {
            Object[] objArr4 = (Object[]) obj;
            zzhuVar.zzc = (zzht) objArr4[c10];
            Object obj16 = objArr4[0];
            int intValue = ((Integer) objArr4[1]).intValue();
            objArr3 = Arrays.copyOf(objArr3, intValue + intValue);
            obj15 = obj16;
            i12 = intValue;
        }
        return new zzil(obj15, objArr3, i12);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x009f A[RETURN] */
    @Override // com.google.android.libraries.places.internal.zzhv, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        Object obj2;
        Object obj3 = this.zzc;
        Object[] objArr = this.zzb;
        int i10 = this.zzd;
        if (obj != null) {
            if (i10 == 1) {
                Object obj4 = objArr[0];
                obj4.getClass();
                if (obj4.equals(obj)) {
                    obj2 = objArr[1];
                    obj2.getClass();
                }
            } else if (obj3 != null) {
                if (obj3 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj3;
                    int length = bArr.length - 1;
                    int zza2 = zzho.zza(obj.hashCode());
                    while (true) {
                        int i11 = zza2 & length;
                        int i12 = bArr[i11] & UnsignedBytes.MAX_VALUE;
                        if (i12 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i12])) {
                            obj2 = objArr[i12 ^ 1];
                            break;
                        }
                        zza2 = i11 + 1;
                    }
                } else if (obj3 instanceof short[]) {
                    short[] sArr = (short[]) obj3;
                    int length2 = sArr.length - 1;
                    int zza3 = zzho.zza(obj.hashCode());
                    while (true) {
                        int i13 = zza3 & length2;
                        char c10 = (char) sArr[i13];
                        if (c10 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[c10])) {
                            obj2 = objArr[c10 ^ 1];
                            break;
                        }
                        zza3 = i13 + 1;
                    }
                } else {
                    int[] iArr = (int[]) obj3;
                    int length3 = iArr.length - 1;
                    int zza4 = zzho.zza(obj.hashCode());
                    while (true) {
                        int i14 = zza4 & length3;
                        int i15 = iArr[i14];
                        if (i15 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i15])) {
                            obj2 = objArr[i15 ^ 1];
                            break;
                        }
                        zza4 = i14 + 1;
                    }
                }
            }
            if (obj2 != null) {
                return null;
            }
            return obj2;
        }
        obj2 = null;
        if (obj2 != null) {
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzhv
    final zzhp zza() {
        return new zzik(this.zzb, 1, this.zzd);
    }

    @Override // com.google.android.libraries.places.internal.zzhv
    final zzhw zzc() {
        return new zzii(this, this.zzb, 0, this.zzd);
    }

    @Override // com.google.android.libraries.places.internal.zzhv
    final zzhw zzd() {
        return new zzij(this, new zzik(this.zzb, 0, this.zzd));
    }
}
