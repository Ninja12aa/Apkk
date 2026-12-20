package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: RegularImmutableMap.java */
/* JADX INFO: loaded from: classes.dex */
public final class W<K, V> extends AbstractC2396u<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final W f20806g = new W(null, new Object[0], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object f20807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f20808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f20809f;

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    public static class a<K, V> extends AbstractC2397v<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient AbstractC2396u<K, V> f20810d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final transient Object[] f20811e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final transient int f20812f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final transient int f20813g;

        /* JADX INFO: renamed from: com.google.common.collect.W$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RegularImmutableMap.java */
        public class C0234a extends AbstractC2395t<Map.Entry<K, V>> {
            public C0234a() {
            }

            @Override // com.google.common.collect.AbstractC2394s
            public final boolean g() {
                return true;
            }

            @Override // java.util.List
            public final Object get(int i10) {
                a aVar = a.this;
                com.google.common.base.o.g(i10, aVar.f20813g);
                int i11 = i10 * 2;
                int i12 = aVar.f20812f;
                Object[] objArr = aVar.f20811e;
                Object obj = objArr[i11 + i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i11 + (i12 ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final int size() {
                return a.this.f20813g;
            }
        }

        public a(AbstractC2396u<K, V> abstractC2396u, Object[] objArr, int i10, int i11) {
            this.f20810d = abstractC2396u;
            this.f20811e = objArr;
            this.f20812f = i10;
            this.f20813g = i11;
        }

        @Override // com.google.common.collect.AbstractC2394s
        public final int c(Object[] objArr) {
            return b().c(objArr);
        }

        @Override // com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.f20810d.get(key));
        }

        @Override // com.google.common.collect.AbstractC2394s
        public final boolean g() {
            return true;
        }

        @Override // com.google.common.collect.AbstractC2397v, com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: h */
        public final l0<Map.Entry<K, V>> iterator() {
            return b().listIterator(0);
        }

        @Override // com.google.common.collect.AbstractC2397v
        public final AbstractC2395t<Map.Entry<K, V>> q() {
            return new C0234a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f20813g;
        }
    }

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    public static final class b<K> extends AbstractC2397v<K> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient AbstractC2396u<K, ?> f20815d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final transient AbstractC2395t<K> f20816e;

        public b(AbstractC2396u<K, ?> abstractC2396u, AbstractC2395t<K> abstractC2395t) {
            this.f20815d = abstractC2396u;
            this.f20816e = abstractC2395t;
        }

        @Override // com.google.common.collect.AbstractC2397v, com.google.common.collect.AbstractC2394s
        public final AbstractC2395t<K> b() {
            return this.f20816e;
        }

        @Override // com.google.common.collect.AbstractC2394s
        public final int c(Object[] objArr) {
            return this.f20816e.c(objArr);
        }

        @Override // com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return this.f20815d.get(obj) != null;
        }

        @Override // com.google.common.collect.AbstractC2394s
        public final boolean g() {
            return true;
        }

        @Override // com.google.common.collect.AbstractC2397v, com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: h */
        public final l0<K> iterator() {
            return this.f20816e.listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f20815d.size();
        }
    }

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    public static final class c extends AbstractC2395t<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final transient Object[] f20817c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient int f20818d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final transient int f20819e;

        public c(Object[] objArr, int i10, int i11) {
            this.f20817c = objArr;
            this.f20818d = i10;
            this.f20819e = i11;
        }

        @Override // com.google.common.collect.AbstractC2394s
        public final boolean g() {
            return true;
        }

        @Override // java.util.List
        public final Object get(int i10) {
            com.google.common.base.o.g(i10, this.f20819e);
            Object obj = this.f20817c[(i10 * 2) + this.f20818d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f20819e;
        }
    }

    private W(Object obj, Object[] objArr, int i10) {
        this.f20807d = obj;
        this.f20808e = objArr;
        this.f20809f = i10;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x017e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0186  */
    /* JADX WARN: Code duplicated, block: B:74:0x019c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object[]] */
    public static <K, V> W<K, V> d(int i10, Object[] objArr, AbstractC2396u.a<K, V> aVar) {
        short[] sArr;
        char c10;
        ?? r10;
        byte[] bArr;
        boolean z10;
        ?? r11;
        Object[] objArr2;
        AbstractC2396u.a.C0236a c0236a;
        int i11 = i10;
        Object[] objArrCopyOf = objArr;
        if (i11 == 0) {
            return f20806g;
        }
        int i12 = 1;
        AbstractC2396u.a.C0236a c0236a2 = null;
        ?? r12 = 0;
        AbstractC2396u.a.C0236a c0236a3 = null;
        AbstractC2396u.a.C0236a c0236a4 = null;
        if (i11 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new W<>(null, objArrCopyOf, 1);
        }
        com.google.common.base.o.j(i11, objArrCopyOf.length >> 1);
        int i13 = AbstractC2397v.i(i10);
        if (i11 != 1) {
            int i14 = i13 - 1;
            byte b10 = -1;
            if (i13 <= 128) {
                bArr = new byte[i13];
                Arrays.fill(bArr, (byte) -1);
                int i15 = 0;
                int i16 = 0;
                while (i15 < i11) {
                    int i17 = i15 * 2;
                    int i18 = i16 * 2;
                    Object obj = objArrCopyOf[i17];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i17 ^ i12];
                    Objects.requireNonNull(obj2);
                    int iA = r.a(obj.hashCode());
                    while (true) {
                        int i19 = iA & i14;
                        int i20 = bArr[i19] & 255;
                        if (i20 == 255) {
                            bArr[i19] = (byte) i18;
                            if (i16 < i15) {
                                objArrCopyOf[i18] = obj;
                                objArrCopyOf[i18 ^ 1] = obj2;
                            }
                            i16++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i20 == true ? 1 : 0])) {
                            int i21 = ~i20;
                            Object obj3 = objArrCopyOf[i21 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            AbstractC2396u.a.C0236a c0236a5 = new AbstractC2396u.a.C0236a(obj, obj2, obj3);
                            objArrCopyOf[i21 == true ? 1 : 0] = obj2;
                            c0236a3 = c0236a5;
                            break;
                        }
                        iA = i19 + 1;
                    }
                    i15++;
                    i12 = 1;
                }
                if (i16 == i11) {
                    r12 = bArr;
                } else {
                    sArr = new Object[]{bArr, Integer.valueOf(i16), c0236a3};
                    r12 = sArr;
                }
            } else {
                if (i13 <= 32768) {
                    sArr = new short[i13];
                    Arrays.fill(sArr, (short) -1);
                    int i22 = 0;
                    for (int i23 = 0; i23 < i11; i23++) {
                        int i24 = i23 * 2;
                        int i25 = i22 * 2;
                        Object obj4 = objArrCopyOf[i24];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i24 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iA2 = r.a(obj4.hashCode());
                        while (true) {
                            int i26 = iA2 & i14;
                            int i27 = sArr[i26] & 65535;
                            if (i27 == 65535) {
                                sArr[i26] = (short) i25;
                                if (i22 < i23) {
                                    objArrCopyOf[i25] = obj4;
                                    objArrCopyOf[i25 ^ 1] = obj5;
                                }
                                i22++;
                                break;
                            }
                            if (obj4.equals(objArrCopyOf[i27 == true ? 1 : 0])) {
                                int i28 = ~i27;
                                Object obj6 = objArrCopyOf[i28 == true ? 1 : 0];
                                Objects.requireNonNull(obj6);
                                c0236a4 = new AbstractC2396u.a.C0236a(obj4, obj5, obj6);
                                objArrCopyOf[i28 == true ? 1 : 0] = obj5;
                                break;
                            }
                            iA2 = i26 + 1;
                        }
                    }
                    if (i22 != i11) {
                        bArr = new Object[]{sArr, Integer.valueOf(i22), c0236a4};
                        r12 = bArr;
                    }
                } else {
                    sArr = new int[i13];
                    Arrays.fill((int[]) sArr, -1);
                    int i29 = 0;
                    int i30 = 0;
                    while (i29 < i11) {
                        int i31 = i29 * 2;
                        int i32 = i30 * 2;
                        Object obj7 = objArrCopyOf[i31];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i31 ^ 1];
                        Objects.requireNonNull(obj8);
                        int iA3 = r.a(obj7.hashCode());
                        while (true) {
                            int i33 = iA3 & i14;
                            ?? r15 = sArr[i33];
                            if (r15 == b10) {
                                sArr[i33] = i32;
                                if (i30 < i29) {
                                    objArrCopyOf[i32] = obj7;
                                    objArrCopyOf[i32 ^ 1] = obj8;
                                }
                                i30++;
                                break;
                            }
                            if (obj7.equals(objArrCopyOf[r15])) {
                                int i34 = r15 ^ 1;
                                Object obj9 = objArrCopyOf[i34 == true ? 1 : 0];
                                Objects.requireNonNull(obj9);
                                c0236a2 = new AbstractC2396u.a.C0236a(obj7, obj8, obj9);
                                objArrCopyOf[i34 == true ? 1 : 0] = obj8;
                                break;
                            }
                            iA3 = i33 + 1;
                            b10 = -1;
                        }
                        i29++;
                        b10 = -1;
                    }
                    if (i30 != i11) {
                        c10 = 2;
                        r10 = new Object[]{sArr, Integer.valueOf(i30), c0236a2};
                    }
                }
                r12 = sArr;
            }
            z10 = r10 instanceof Object[];
            r11 = r10;
            if (z10) {
                objArr2 = (Object[]) r10;
                c0236a = (AbstractC2396u.a.C0236a) objArr2[c10];
                if (aVar != null) {
                    throw c0236a.a();
                }
                aVar.f20887c = c0236a;
                Object obj10 = objArr2[0];
                int iIntValue = ((Integer) objArr2[1]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue * 2);
                r11 = obj10;
                i11 = iIntValue;
            }
            return new W<>(r11, objArrCopyOf, i11);
        }
        Objects.requireNonNull(objArrCopyOf[0]);
        Objects.requireNonNull(objArrCopyOf[1]);
        c10 = 2;
        r10 = r12;
        z10 = r10 instanceof Object[];
        r11 = r10;
        if (z10) {
            objArr2 = (Object[]) r10;
            c0236a = (AbstractC2396u.a.C0236a) objArr2[c10];
            if (aVar != null) {
                throw c0236a.a();
            }
            aVar.f20887c = c0236a;
            Object obj11 = objArr2[0];
            int iIntValue2 = ((Integer) objArr2[1]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 * 2);
            r11 = obj11;
            i11 = iIntValue2;
        }
        return new W<>(r11, objArrCopyOf, i11);
    }

    @Override // com.google.common.collect.AbstractC2396u
    public final a a() {
        return new a(this, this.f20808e, 0, this.f20809f);
    }

    @Override // com.google.common.collect.AbstractC2396u
    public final b b() {
        return new b(this, new c(this.f20808e, 0, this.f20809f));
    }

    @Override // com.google.common.collect.AbstractC2396u
    public final c c() {
        return new c(this.f20808e, 1, this.f20809f);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // com.google.common.collect.AbstractC2396u, java.util.Map
    public final V get(Object obj) {
        V v10;
        if (obj == null) {
            v10 = null;
        } else {
            Object[] objArr = this.f20808e;
            if (this.f20809f == 1) {
                Object obj2 = objArr[0];
                Objects.requireNonNull(obj2);
                if (obj2.equals(obj)) {
                    v10 = (V) objArr[1];
                    Objects.requireNonNull(v10);
                } else {
                    v10 = null;
                }
            } else {
                Object obj3 = this.f20807d;
                if (obj3 == null) {
                    v10 = null;
                } else if (obj3 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj3;
                    int length = bArr.length - 1;
                    int iA = r.a(obj.hashCode());
                    while (true) {
                        int i10 = iA & length;
                        int i11 = bArr[i10] & 255;
                        if (i11 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i11])) {
                            v10 = (V) objArr[i11 ^ 1];
                        } else {
                            iA = i10 + 1;
                        }
                    }
                    v10 = null;
                } else if (obj3 instanceof short[]) {
                    short[] sArr = (short[]) obj3;
                    int length2 = sArr.length - 1;
                    int iA2 = r.a(obj.hashCode());
                    while (true) {
                        int i12 = iA2 & length2;
                        int i13 = sArr[i12] & 65535;
                        if (i13 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[i13])) {
                            v10 = (V) objArr[i13 ^ 1];
                        } else {
                            iA2 = i12 + 1;
                        }
                    }
                    v10 = null;
                } else {
                    int[] iArr = (int[]) obj3;
                    int length3 = iArr.length - 1;
                    int iA3 = r.a(obj.hashCode());
                    while (true) {
                        int i14 = iA3 & length3;
                        int i15 = iArr[i14];
                        if (i15 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i15])) {
                            v10 = (V) objArr[i15 ^ 1];
                        } else {
                            iA3 = i14 + 1;
                        }
                    }
                    v10 = null;
                }
            }
        }
        if (v10 == null) {
            return null;
        }
        return v10;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f20809f;
    }
}
