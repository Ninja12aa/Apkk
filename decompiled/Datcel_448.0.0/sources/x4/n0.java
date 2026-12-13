package x4;

import java.util.Arrays;
import java.util.Objects;
import org.apache.tika.fork.ForkServer;

/* loaded from: classes.dex */
public final class n0 extends AbstractC1456Q {
    private static final long serialVersionUID = 0;

    /* renamed from: t, reason: collision with root package name */
    public static final n0 f17576t = new n0(null, new Object[0], 0);

    /* renamed from: d, reason: collision with root package name */
    public final transient Object f17577d;

    /* renamed from: e, reason: collision with root package name */
    public final transient Object[] f17578e;

    /* renamed from: f, reason: collision with root package name */
    public final transient int f17579f;

    public n0(Object obj, Object[] objArr, int i9) {
        this.f17577d = obj;
        this.f17578e = objArr;
        this.f17579f = i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0199  */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static n0 e(int i9, Object[] objArr, D0.k kVar) {
        int i10;
        boolean z8;
        char c3;
        Object obj;
        char c9;
        short[] sArr;
        int i11;
        boolean z9;
        ?? r17;
        boolean z10;
        boolean z11;
        int i12 = i9;
        Object[] objArr2 = objArr;
        if (i12 == 0) {
            return f17576t;
        }
        int i13 = 1;
        Object obj2 = null;
        boolean z12 = false;
        if (i12 == 1) {
            Objects.requireNonNull(objArr2[0]);
            Objects.requireNonNull(objArr2[1]);
            return new n0(null, objArr2, 1);
        }
        u2.i.k(i12, objArr2.length >> 1);
        int B8 = AbstractC1461W.B(i12);
        char c10 = 2;
        if (i12 == 1) {
            Objects.requireNonNull(objArr2[0]);
            Objects.requireNonNull(objArr2[1]);
            i10 = 1;
            z11 = false;
        } else {
            int i14 = B8 - 1;
            if (B8 <= 128) {
                byte[] bArr = new byte[B8];
                Arrays.fill(bArr, (byte) -1);
                int i15 = 0;
                int i16 = 0;
                while (i15 < i12) {
                    int i17 = i15 * 2;
                    int i18 = i16 * 2;
                    Object obj3 = objArr2[i17];
                    Objects.requireNonNull(obj3);
                    Object obj4 = objArr2[i17 ^ i13];
                    Objects.requireNonNull(obj4);
                    int q4 = AbstractC1484t.q(obj3.hashCode());
                    while (true) {
                        int i19 = q4 & i14;
                        i11 = i13;
                        z9 = z12;
                        int i20 = bArr[i19] & ForkServer.ERROR;
                        if (i20 == 255) {
                            bArr[i19] = (byte) i18;
                            if (i16 < i15) {
                                objArr2[i18] = obj3;
                                objArr2[i18 ^ 1] = obj4;
                            }
                            i16++;
                        } else {
                            if (obj3.equals(objArr2[i20])) {
                                int i21 = i20 ^ 1;
                                Object obj5 = objArr2[i21];
                                Objects.requireNonNull(obj5);
                                obj2 = new C1454O(obj3, obj4, obj5);
                                objArr2[i21] = obj4;
                                break;
                            }
                            q4 = i19 + 1;
                            i13 = i11;
                            z12 = z9;
                        }
                    }
                    i15++;
                    i13 = i11;
                    z12 = z9;
                }
                i10 = i13;
                z8 = z12;
                if (i16 == i12) {
                    obj2 = bArr;
                    z11 = z8;
                } else {
                    sArr = new Object[3];
                    sArr[z8 ? 1 : 0] = bArr;
                    sArr[i10] = Integer.valueOf(i16);
                    sArr[2] = obj2;
                    obj2 = sArr;
                    z11 = z8;
                }
            } else {
                i10 = 1;
                z8 = false;
                if (B8 > 32768) {
                    int[] iArr = new int[B8];
                    Arrays.fill(iArr, -1);
                    int i22 = 0;
                    int i23 = 0;
                    while (i22 < i12) {
                        int i24 = i22 * 2;
                        int i25 = i23 * 2;
                        Object obj6 = objArr2[i24];
                        Objects.requireNonNull(obj6);
                        Object obj7 = objArr2[i24 ^ 1];
                        Objects.requireNonNull(obj7);
                        int q5 = AbstractC1484t.q(obj6.hashCode());
                        while (true) {
                            int i26 = q5 & i14;
                            int i27 = iArr[i26];
                            if (i27 == -1) {
                                iArr[i26] = i25;
                                if (i23 < i22) {
                                    objArr2[i25] = obj6;
                                    objArr2[i25 ^ 1] = obj7;
                                }
                                i23++;
                                c9 = c10;
                            } else {
                                c9 = c10;
                                if (obj6.equals(objArr2[i27])) {
                                    int i28 = i27 ^ 1;
                                    Object obj8 = objArr2[i28];
                                    Objects.requireNonNull(obj8);
                                    obj2 = new C1454O(obj6, obj7, obj8);
                                    objArr2[i28] = obj7;
                                    break;
                                }
                                q5 = i26 + 1;
                                c10 = c9;
                            }
                        }
                        i22++;
                        c10 = c9;
                    }
                    c3 = c10;
                    if (i23 == i12) {
                        obj = iArr;
                        r17 = z8;
                    } else {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = iArr;
                        objArr3[1] = Integer.valueOf(i23);
                        objArr3[c3] = obj2;
                        obj = objArr3;
                        r17 = z8;
                    }
                    z10 = obj instanceof Object[];
                    Object obj9 = obj;
                    if (z10) {
                        Object[] objArr4 = (Object[]) obj;
                        C1454O c1454o = (C1454O) objArr4[c3];
                        if (kVar == null) {
                            throw c1454o.a();
                        }
                        kVar.f1286c = c1454o;
                        Object obj10 = objArr4[r17];
                        int intValue = ((Integer) objArr4[i10]).intValue();
                        objArr2 = Arrays.copyOf(objArr2, intValue * 2);
                        obj9 = obj10;
                        i12 = intValue;
                    }
                    return new n0(obj9, objArr2, i12);
                }
                sArr = new short[B8];
                Arrays.fill(sArr, (short) -1);
                int i29 = 0;
                for (int i30 = 0; i30 < i12; i30++) {
                    int i31 = i30 * 2;
                    int i32 = i29 * 2;
                    Object obj11 = objArr2[i31];
                    Objects.requireNonNull(obj11);
                    Object obj12 = objArr2[i31 ^ 1];
                    Objects.requireNonNull(obj12);
                    int q9 = AbstractC1484t.q(obj11.hashCode());
                    while (true) {
                        int i33 = q9 & i14;
                        int i34 = sArr[i33] & 65535;
                        if (i34 == 65535) {
                            sArr[i33] = (short) i32;
                            if (i29 < i30) {
                                objArr2[i32] = obj11;
                                objArr2[i32 ^ 1] = obj12;
                            }
                            i29++;
                        } else {
                            if (obj11.equals(objArr2[i34])) {
                                int i35 = i34 ^ 1;
                                Object obj13 = objArr2[i35];
                                Objects.requireNonNull(obj13);
                                obj2 = new C1454O(obj11, obj12, obj13);
                                objArr2[i35] = obj12;
                                break;
                            }
                            q9 = i33 + 1;
                        }
                    }
                }
                if (i29 != i12) {
                    obj2 = new Object[]{sArr, Integer.valueOf(i29), obj2};
                    z11 = z8;
                }
                obj2 = sArr;
                z11 = z8;
            }
        }
        c3 = 2;
        obj = obj2;
        r17 = z11;
        z10 = obj instanceof Object[];
        Object obj92 = obj;
        if (z10) {
        }
        return new n0(obj92, objArr2, i12);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x009f A[RETURN] */
    @Override // x4.AbstractC1456Q, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        Object obj2;
        if (obj != null) {
            Object[] objArr = this.f17578e;
            if (this.f17579f == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                }
            } else {
                Object obj4 = this.f17577d;
                if (obj4 != null) {
                    if (obj4 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj4;
                        int length = bArr.length - 1;
                        int q4 = AbstractC1484t.q(obj.hashCode());
                        while (true) {
                            int i9 = q4 & length;
                            int i10 = bArr[i9] & ForkServer.ERROR;
                            if (i10 == 255) {
                                break;
                            }
                            if (obj.equals(objArr[i10])) {
                                obj2 = objArr[i10 ^ 1];
                                break;
                            }
                            q4 = i9 + 1;
                        }
                    } else if (obj4 instanceof short[]) {
                        short[] sArr = (short[]) obj4;
                        int length2 = sArr.length - 1;
                        int q5 = AbstractC1484t.q(obj.hashCode());
                        while (true) {
                            int i11 = q5 & length2;
                            int i12 = sArr[i11] & 65535;
                            if (i12 == 65535) {
                                break;
                            }
                            if (obj.equals(objArr[i12])) {
                                obj2 = objArr[i12 ^ 1];
                                break;
                            }
                            q5 = i11 + 1;
                        }
                    } else {
                        int[] iArr = (int[]) obj4;
                        int length3 = iArr.length - 1;
                        int q9 = AbstractC1484t.q(obj.hashCode());
                        while (true) {
                            int i13 = q9 & length3;
                            int i14 = iArr[i13];
                            if (i14 == -1) {
                                break;
                            }
                            if (obj.equals(objArr[i14])) {
                                obj2 = objArr[i14 ^ 1];
                                break;
                            }
                            q9 = i13 + 1;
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
    public final int size() {
        return this.f17579f;
    }

    @Override // x4.AbstractC1456Q
    public Object writeReplace() {
        return super.writeReplace();
    }
}
