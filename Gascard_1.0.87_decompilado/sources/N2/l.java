package N2;

import B.AbstractC0025m0;
import O2.AbstractC0166b1;
import O2.Z0;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements Map, Serializable {

    /* renamed from: Z, reason: collision with root package name */
    public static final l f2229Z = new l(null, new Object[0], 0);

    /* renamed from: H, reason: collision with root package name */
    public transient i f2230H;

    /* renamed from: L, reason: collision with root package name */
    public transient j f2231L;

    /* renamed from: M, reason: collision with root package name */
    public transient k f2232M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient Object f2233Q;

    /* renamed from: X, reason: collision with root package name */
    public final transient Object[] f2234X;

    /* renamed from: Y, reason: collision with root package name */
    public final transient int f2235Y;

    public l(Object obj, Object[] objArr, int i6) {
        this.f2233Q = obj;
        this.f2234X = objArr;
        this.f2235Y = i6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01be  */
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
    public static l a(int i6, Object[] objArr, M4.j jVar) {
        int i7;
        boolean z3;
        int i8;
        char c6;
        Object obj;
        char c7;
        short[] sArr;
        boolean z4;
        int i9;
        ?? r16;
        boolean z6;
        boolean z7;
        int i10 = i6;
        Object[] objArr2 = objArr;
        if (i10 == 0) {
            return f2229Z;
        }
        Object obj2 = null;
        boolean z8 = false;
        int i11 = 1;
        if (i10 == 1) {
            Objects.requireNonNull(objArr2[0]);
            Objects.requireNonNull(objArr2[1]);
            return new l(null, objArr2, 1);
        }
        Z0.b(i10, objArr2.length >> 1);
        char c8 = 2;
        int max = Math.max(i10, 2);
        if (max < 751619276) {
            i7 = Integer.highestOneBit(max - 1);
            do {
                i7 += i7;
            } while (i7 * 0.7d < max);
        } else {
            i7 = 1073741824;
            if (max >= 1073741824) {
                throw new IllegalArgumentException("collection too large");
            }
        }
        if (i10 == 1) {
            Objects.requireNonNull(objArr2[0]);
            Objects.requireNonNull(objArr2[1]);
            z7 = false;
            i10 = 1;
            i8 = 1;
        } else {
            int i12 = i7 - 1;
            if (i7 <= 128) {
                byte[] bArr = new byte[i7];
                Arrays.fill(bArr, (byte) -1);
                int i13 = 0;
                int i14 = 0;
                while (i13 < i10) {
                    int i15 = i14 + i14;
                    int i16 = i13 + i13;
                    Object obj3 = objArr2[i16];
                    Objects.requireNonNull(obj3);
                    Object obj4 = objArr2[i16 ^ i11];
                    Objects.requireNonNull(obj4);
                    int a6 = AbstractC0166b1.a(obj3.hashCode());
                    while (true) {
                        int i17 = a6 & i12;
                        z4 = z8;
                        i9 = i11;
                        int i18 = bArr[i17] & 255;
                        if (i18 == 255) {
                            bArr[i17] = (byte) i15;
                            if (i14 < i13) {
                                objArr2[i15] = obj3;
                                objArr2[i15 ^ 1] = obj4;
                            }
                            i14++;
                        } else {
                            if (obj3.equals(objArr2[i18])) {
                                int i19 = i18 ^ 1;
                                Object obj5 = objArr2[i19];
                                Objects.requireNonNull(obj5);
                                e eVar = new e(obj3, obj4, obj5);
                                objArr2[i19] = obj4;
                                obj2 = eVar;
                                break;
                            }
                            a6 = i17 + 1;
                            z8 = z4;
                            i11 = i9;
                        }
                    }
                    i13++;
                    z8 = z4;
                    i11 = i9;
                }
                z3 = z8;
                i8 = i11;
                if (i14 == i10) {
                    c6 = 2;
                    obj = bArr;
                    r16 = z3;
                    z6 = obj instanceof Object[];
                    Object obj6 = obj;
                    if (z6) {
                        Object[] objArr3 = (Object[]) obj;
                        e eVar2 = (e) objArr3[c6];
                        if (jVar != null) {
                            jVar.f2153c = eVar2;
                            Object obj7 = objArr3[r16];
                            int intValue = ((Integer) objArr3[i8]).intValue();
                            objArr2 = Arrays.copyOf(objArr2, intValue + intValue);
                            obj6 = obj7;
                            i10 = intValue;
                        } else {
                            throw eVar2.a();
                        }
                    }
                    return new l(obj6, objArr2, i10);
                }
                sArr = new Object[3];
                sArr[z3 ? 1 : 0] = bArr;
                sArr[i8] = Integer.valueOf(i14);
                sArr[2] = obj2;
                obj2 = sArr;
                z7 = z3;
            } else {
                z3 = false;
                i8 = 1;
                if (i7 <= 32768) {
                    sArr = new short[i7];
                    Arrays.fill(sArr, (short) -1);
                    int i20 = 0;
                    for (int i21 = 0; i21 < i10; i21++) {
                        int i22 = i20 + i20;
                        int i23 = i21 + i21;
                        Object obj8 = objArr2[i23];
                        Objects.requireNonNull(obj8);
                        Object obj9 = objArr2[i23 ^ 1];
                        Objects.requireNonNull(obj9);
                        int a7 = AbstractC0166b1.a(obj8.hashCode());
                        while (true) {
                            int i24 = a7 & i12;
                            char c9 = (char) sArr[i24];
                            if (c9 == 65535) {
                                sArr[i24] = (short) i22;
                                if (i20 < i21) {
                                    objArr2[i22] = obj8;
                                    objArr2[i22 ^ 1] = obj9;
                                }
                                i20++;
                            } else {
                                if (obj8.equals(objArr2[c9])) {
                                    int i25 = c9 ^ 1;
                                    Object obj10 = objArr2[i25];
                                    Objects.requireNonNull(obj10);
                                    e eVar3 = new e(obj8, obj9, obj10);
                                    objArr2[i25] = obj9;
                                    obj2 = eVar3;
                                    break;
                                }
                                a7 = i24 + 1;
                            }
                        }
                    }
                    if (i20 != i10) {
                        obj2 = new Object[]{sArr, Integer.valueOf(i20), obj2};
                        z7 = z3;
                    }
                    obj2 = sArr;
                    z7 = z3;
                } else {
                    int[] iArr = new int[i7];
                    Arrays.fill(iArr, -1);
                    int i26 = 0;
                    int i27 = 0;
                    while (i26 < i10) {
                        int i28 = i27 + i27;
                        int i29 = i26 + i26;
                        Object obj11 = objArr2[i29];
                        Objects.requireNonNull(obj11);
                        Object obj12 = objArr2[i29 ^ 1];
                        Objects.requireNonNull(obj12);
                        int a8 = AbstractC0166b1.a(obj11.hashCode());
                        while (true) {
                            int i30 = a8 & i12;
                            int i31 = iArr[i30];
                            if (i31 == -1) {
                                iArr[i30] = i28;
                                if (i27 < i26) {
                                    objArr2[i28] = obj11;
                                    objArr2[i28 ^ 1] = obj12;
                                }
                                i27++;
                                c7 = c8;
                            } else {
                                c7 = c8;
                                if (obj11.equals(objArr2[i31])) {
                                    int i32 = i31 ^ 1;
                                    Object obj13 = objArr2[i32];
                                    Objects.requireNonNull(obj13);
                                    e eVar4 = new e(obj11, obj12, obj13);
                                    objArr2[i32] = obj12;
                                    obj2 = eVar4;
                                    break;
                                }
                                a8 = i30 + 1;
                                c8 = c7;
                            }
                        }
                        i26++;
                        c8 = c7;
                    }
                    c6 = c8;
                    if (i27 == i10) {
                        obj = iArr;
                        r16 = z3;
                    } else {
                        Object[] objArr4 = new Object[3];
                        objArr4[0] = iArr;
                        objArr4[1] = Integer.valueOf(i27);
                        objArr4[c6] = obj2;
                        obj = objArr4;
                        r16 = z3;
                    }
                    z6 = obj instanceof Object[];
                    Object obj62 = obj;
                    if (z6) {
                    }
                    return new l(obj62, objArr2, i10);
                }
            }
        }
        c6 = 2;
        obj = obj2;
        r16 = z7;
        z6 = obj instanceof Object[];
        Object obj622 = obj;
        if (z6) {
        }
        return new l(obj622, objArr2, i10);
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        k kVar = this.f2232M;
        if (kVar == null) {
            kVar = new k(this.f2234X, 1, this.f2235Y);
            this.f2232M = kVar;
        }
        return kVar.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        i iVar = this.f2230H;
        if (iVar == null) {
            i iVar2 = new i(this, this.f2234X, this.f2235Y);
            this.f2230H = iVar2;
            return iVar2;
        }
        return iVar;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        return entrySet().equals(((Map) obj).entrySet());
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x009f A[RETURN] */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        Object obj2;
        if (obj != null) {
            int i6 = this.f2235Y;
            Object[] objArr = this.f2234X;
            if (i6 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                }
            } else {
                Object obj4 = this.f2233Q;
                if (obj4 != null) {
                    if (obj4 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj4;
                        int length = bArr.length - 1;
                        int a6 = AbstractC0166b1.a(obj.hashCode());
                        while (true) {
                            int i7 = a6 & length;
                            int i8 = bArr[i7] & 255;
                            if (i8 == 255) {
                                break;
                            }
                            if (obj.equals(objArr[i8])) {
                                obj2 = objArr[i8 ^ 1];
                                break;
                            }
                            a6 = i7 + 1;
                        }
                    } else if (obj4 instanceof short[]) {
                        short[] sArr = (short[]) obj4;
                        int length2 = sArr.length - 1;
                        int a7 = AbstractC0166b1.a(obj.hashCode());
                        while (true) {
                            int i9 = a7 & length2;
                            char c6 = (char) sArr[i9];
                            if (c6 == 65535) {
                                break;
                            }
                            if (obj.equals(objArr[c6])) {
                                obj2 = objArr[c6 ^ 1];
                                break;
                            }
                            a7 = i9 + 1;
                        }
                    } else {
                        int[] iArr = (int[]) obj4;
                        int length3 = iArr.length - 1;
                        int a8 = AbstractC0166b1.a(obj.hashCode());
                        while (true) {
                            int i10 = a8 & length3;
                            int i11 = iArr[i10];
                            if (i11 == -1) {
                                break;
                            }
                            if (obj.equals(objArr[i11])) {
                                obj2 = objArr[i11 ^ 1];
                                break;
                            }
                            a8 = i10 + 1;
                        }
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
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        if (obj3 != null) {
            return obj3;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        int i6;
        i iVar = this.f2230H;
        if (iVar == null) {
            iVar = new i(this, this.f2234X, this.f2235Y);
            this.f2230H = iVar;
        }
        int i7 = 0;
        for (Object obj : iVar) {
            if (obj != null) {
                i6 = obj.hashCode();
            } else {
                i6 = 0;
            }
            i7 += i6;
        }
        return i7;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        j jVar = this.f2231L;
        if (jVar == null) {
            j jVar2 = new j(this, new k(this.f2234X, 0, this.f2235Y));
            this.f2231L = jVar2;
            return jVar2;
        }
        return jVar;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f2235Y;
    }

    public final String toString() {
        int i6 = this.f2235Y;
        if (i6 >= 0) {
            StringBuilder sb = new StringBuilder((int) Math.min(i6 * 8, 1073741824L));
            sb.append('{');
            Iterator it = ((i) entrySet()).iterator();
            boolean z3 = true;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!z3) {
                    sb.append(", ");
                }
                sb.append(entry.getKey());
                sb.append('=');
                sb.append(entry.getValue());
                z3 = false;
            }
            sb.append('}');
            return sb.toString();
        }
        throw new IllegalArgumentException(AbstractC0025m0.i(i6, "size cannot be negative but was: "));
    }

    @Override // java.util.Map
    public final Collection values() {
        k kVar = this.f2232M;
        if (kVar == null) {
            k kVar2 = new k(this.f2234X, 1, this.f2235Y);
            this.f2232M = kVar2;
            return kVar2;
        }
        return kVar;
    }
}
