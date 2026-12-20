package com.google.common.collect;

import io.flutter.embedding.android.KeyboardMap;
import java.util.Arrays;

/* JADX INFO: compiled from: ObjectCountHashMap.java */
/* JADX INFO: loaded from: classes.dex */
public class T<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object[] f20774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int[] f20775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f20776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient int f20777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int[] f20778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient long[] f20779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient float f20780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f20781h;

    /* JADX INFO: compiled from: ObjectCountHashMap.java */
    public class a extends L<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f20782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20783b;

        public a(int i10) {
            this.f20782a = (K) T.this.f20774a[i10];
            this.f20783b = i10;
        }

        @Override // com.google.common.collect.J.a
        public final K a() {
            return this.f20782a;
        }

        @Override // com.google.common.collect.J.a
        public final int getCount() {
            int i10 = this.f20783b;
            T t10 = T.this;
            K k10 = this.f20782a;
            if (i10 == -1 || i10 >= t10.f20776c || !com.google.common.base.l.a(k10, t10.f20774a[i10])) {
                this.f20783b = t10.a(k10);
            }
            int i11 = this.f20783b;
            if (i11 == -1) {
                return 0;
            }
            return t10.f20775b[i11];
        }
    }

    public T() {
        b(3, 1.0f);
    }

    public T(int i10) {
        this(i10, 1.0f);
    }

    public T(int i10, float f10) {
        b(i10, f10);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x000f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:? A[LOOP:0: B:6:0x0012->B:14:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x002d -> B:4:0x000f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:12:0x000f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public T(com.google.common.collect.T<? extends K> r5) {
        /*
            r4 = this;
            r4.<init>()
            int r0 = r5.f20776c
            r1 = 1065353216(0x3f800000, float:1.0)
            r4.b(r0, r1)
            int r0 = r5.f20776c
            r1 = -1
            if (r0 != 0) goto L11
        Lf:
            r0 = r1
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == r1) goto L30
            int r2 = r5.f20776c
            com.google.common.base.o.g(r0, r2)
            java.lang.Object[] r2 = r5.f20774a
            r2 = r2[r0]
            int r3 = r5.f20776c
            com.google.common.base.o.g(r0, r3)
            int[] r3 = r5.f20775b
            r3 = r3[r0]
            r4.c(r3, r2)
            int r0 = r0 + 1
            int r2 = r5.f20776c
            if (r0 >= r2) goto Lf
            goto L12
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.T.<init>(com.google.common.collect.T):void");
    }

    public final int a(Object obj) {
        int iA = r.a(obj == null ? 0 : obj.hashCode());
        int[] iArr = this.f20778e;
        int i10 = iArr[(iArr.length - 1) & iA];
        while (i10 != -1) {
            long j10 = this.f20779f[i10];
            if (((int) (j10 >>> 32)) == iA && com.google.common.base.l.a(obj, this.f20774a[i10])) {
                return i10;
            }
            i10 = (int) j10;
        }
        return -1;
    }

    public final void b(int i10, float f10) {
        com.google.common.base.o.d("Initial capacity must be non-negative", i10 >= 0);
        com.google.common.base.o.d("Illegal load factor", f10 > 0.0f);
        int iMax = Math.max(i10, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax > ((int) (((double) f10) * ((double) iHighestOneBit)))) {
            int i11 = iHighestOneBit << 1;
            if (i11 <= 0) {
                i11 = 1073741824;
            }
            iHighestOneBit = i11;
        }
        int[] iArr = new int[iHighestOneBit];
        Arrays.fill(iArr, -1);
        this.f20778e = iArr;
        this.f20780g = f10;
        this.f20774a = new Object[i10];
        this.f20775b = new int[i10];
        long[] jArr = new long[i10];
        Arrays.fill(jArr, -1L);
        this.f20779f = jArr;
        this.f20781h = Math.max(1, (int) (iHighestOneBit * f10));
    }

    public final int c(int i10, Object obj) {
        if (i10 <= 0) {
            StringBuilder sb2 = new StringBuilder(43);
            sb2.append("count must be positive but was: ");
            sb2.append(i10);
            throw new IllegalArgumentException(sb2.toString());
        }
        long[] jArr = this.f20779f;
        Object[] objArr = this.f20774a;
        int[] iArr = this.f20775b;
        int iA = r.a(obj == null ? 0 : obj.hashCode());
        int[] iArr2 = this.f20778e;
        int length = (iArr2.length - 1) & iA;
        int i11 = this.f20776c;
        int i12 = iArr2[length];
        if (i12 == -1) {
            iArr2[length] = i11;
        } else {
            while (true) {
                long j10 = jArr[i12];
                if (((int) (j10 >>> 32)) == iA && com.google.common.base.l.a(obj, objArr[i12])) {
                    int i13 = iArr[i12];
                    iArr[i12] = i10;
                    return i13;
                }
                int i14 = (int) j10;
                if (i14 == -1) {
                    jArr[i12] = ((-4294967296L) & j10) | (((long) i11) & KeyboardMap.kValueMask);
                    break;
                }
                i12 = i14;
            }
        }
        if (i11 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i15 = i11 + 1;
        int length2 = this.f20779f.length;
        if (i15 > length2) {
            int iMax = Math.max(1, length2 >>> 1) + length2;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length2) {
                this.f20774a = Arrays.copyOf(this.f20774a, iMax);
                this.f20775b = Arrays.copyOf(this.f20775b, iMax);
                long[] jArr2 = this.f20779f;
                int length3 = jArr2.length;
                long[] jArrCopyOf = Arrays.copyOf(jArr2, iMax);
                if (iMax > length3) {
                    Arrays.fill(jArrCopyOf, length3, iMax, -1L);
                }
                this.f20779f = jArrCopyOf;
            }
        }
        this.f20779f[i11] = (((long) iA) << 32) | KeyboardMap.kValueMask;
        this.f20774a[i11] = obj;
        this.f20775b[i11] = i10;
        this.f20776c = i15;
        if (i11 >= this.f20781h) {
            int[] iArr3 = this.f20778e;
            int length4 = iArr3.length * 2;
            if (iArr3.length >= 1073741824) {
                this.f20781h = Integer.MAX_VALUE;
            } else {
                int i16 = ((int) (length4 * this.f20780g)) + 1;
                int[] iArr4 = new int[length4];
                Arrays.fill(iArr4, -1);
                long[] jArr3 = this.f20779f;
                int i17 = length4 - 1;
                for (int i18 = 0; i18 < this.f20776c; i18++) {
                    int i19 = (int) (jArr3[i18] >>> 32);
                    int i20 = i19 & i17;
                    int i21 = iArr4[i20];
                    iArr4[i20] = i18;
                    jArr3[i18] = (((long) i19) << 32) | (((long) i21) & KeyboardMap.kValueMask);
                }
                this.f20781h = i16;
                this.f20778e = iArr4;
            }
        }
        this.f20777d++;
        return 0;
    }

    public final int d(int i10, Object obj) {
        long[] jArr;
        long j10;
        int[] iArr = this.f20778e;
        int length = (iArr.length - 1) & i10;
        int i11 = iArr[length];
        if (i11 == -1) {
            return 0;
        }
        int i12 = -1;
        while (true) {
            if (((int) (this.f20779f[i11] >>> 32)) == i10 && com.google.common.base.l.a(obj, this.f20774a[i11])) {
                int[] iArr2 = this.f20775b;
                int i13 = iArr2[i11];
                if (i12 == -1) {
                    this.f20778e[length] = (int) this.f20779f[i11];
                } else {
                    long[] jArr2 = this.f20779f;
                    jArr2[i12] = (jArr2[i12] & (-4294967296L)) | (((long) ((int) jArr2[i11])) & KeyboardMap.kValueMask);
                }
                int i14 = this.f20776c - 1;
                if (i11 < i14) {
                    Object[] objArr = this.f20774a;
                    objArr[i11] = objArr[i14];
                    iArr2[i11] = iArr2[i14];
                    objArr[i14] = null;
                    iArr2[i14] = 0;
                    long[] jArr3 = this.f20779f;
                    long j11 = jArr3[i14];
                    jArr3[i11] = j11;
                    jArr3[i14] = -1;
                    int[] iArr3 = this.f20778e;
                    int length2 = ((int) (j11 >>> 32)) & (iArr3.length - 1);
                    int i15 = iArr3[length2];
                    if (i15 == i14) {
                        iArr3[length2] = i11;
                    } else {
                        while (true) {
                            jArr = this.f20779f;
                            j10 = jArr[i15];
                            int i16 = (int) j10;
                            if (i16 == i14) {
                                break;
                            }
                            i15 = i16;
                        }
                        jArr[i15] = (j10 & (-4294967296L)) | (((long) i11) & KeyboardMap.kValueMask);
                    }
                } else {
                    this.f20774a[i11] = null;
                    iArr2[i11] = 0;
                    this.f20779f[i11] = -1;
                }
                this.f20776c--;
                this.f20777d++;
                return i13;
            }
            int i17 = (int) this.f20779f[i11];
            if (i17 == -1) {
                return 0;
            }
            i12 = i11;
            i11 = i17;
        }
    }

    public final int e(int i10) {
        return d((int) (this.f20779f[i10] >>> 32), this.f20774a[i10]);
    }
}
