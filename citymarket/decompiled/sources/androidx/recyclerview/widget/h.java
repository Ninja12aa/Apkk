package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private static final Comparator f4340a = new a();

    static class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(g gVar, g gVar2) {
            int i10 = gVar.f4355a - gVar2.f4355a;
            return i10 == 0 ? gVar.f4356b - gVar2.f4356b : i10;
        }
    }

    public static abstract class b {
        public abstract boolean a(int i10, int i11);

        public abstract boolean b(int i10, int i11);

        public abstract Object c(int i10, int i11);

        public abstract int d();

        public abstract int e();
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private final List f4341a;

        /* renamed from: b, reason: collision with root package name */
        private final int[] f4342b;

        /* renamed from: c, reason: collision with root package name */
        private final int[] f4343c;

        /* renamed from: d, reason: collision with root package name */
        private final b f4344d;

        /* renamed from: e, reason: collision with root package name */
        private final int f4345e;

        /* renamed from: f, reason: collision with root package name */
        private final int f4346f;

        /* renamed from: g, reason: collision with root package name */
        private final boolean f4347g;

        c(b bVar, List list, int[] iArr, int[] iArr2, boolean z10) {
            this.f4341a = list;
            this.f4342b = iArr;
            this.f4343c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f4344d = bVar;
            this.f4345e = bVar.e();
            this.f4346f = bVar.d();
            this.f4347g = z10;
            a();
            g();
        }

        private void a() {
            g gVar = this.f4341a.isEmpty() ? null : (g) this.f4341a.get(0);
            if (gVar != null && gVar.f4355a == 0 && gVar.f4356b == 0) {
                return;
            }
            g gVar2 = new g();
            gVar2.f4355a = 0;
            gVar2.f4356b = 0;
            gVar2.f4358d = false;
            gVar2.f4357c = 0;
            gVar2.f4359e = false;
            this.f4341a.add(0, gVar2);
        }

        private void b(List list, p pVar, int i10, int i11, int i12) {
            if (!this.f4347g) {
                pVar.b(i10, i11);
                return;
            }
            for (int i13 = i11 - 1; i13 >= 0; i13--) {
                int i14 = i12 + i13;
                int i15 = this.f4343c[i14];
                int i16 = i15 & 31;
                if (i16 == 0) {
                    pVar.b(i10, 1);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((e) it.next()).f4349b++;
                    }
                } else if (i16 == 4 || i16 == 8) {
                    int i17 = i15 >> 5;
                    pVar.a(i(list, i17, true).f4349b, i10);
                    if (i16 == 4) {
                        pVar.d(i10, 1, this.f4344d.c(i17, i14));
                    }
                } else {
                    if (i16 != 16) {
                        throw new IllegalStateException("unknown flag for pos " + i14 + " " + Long.toBinaryString(i16));
                    }
                    list.add(new e(i14, i10, false));
                }
            }
        }

        private void c(List list, p pVar, int i10, int i11, int i12) {
            if (!this.f4347g) {
                pVar.c(i10, i11);
                return;
            }
            for (int i13 = i11 - 1; i13 >= 0; i13--) {
                int i14 = i12 + i13;
                int i15 = this.f4342b[i14];
                int i16 = i15 & 31;
                if (i16 == 0) {
                    pVar.c(i10 + i13, 1);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((e) it.next()).f4349b--;
                    }
                } else if (i16 == 4 || i16 == 8) {
                    int i17 = i15 >> 5;
                    e i18 = i(list, i17, false);
                    pVar.a(i10 + i13, i18.f4349b - 1);
                    if (i16 == 4) {
                        pVar.d(i18.f4349b - 1, 1, this.f4344d.c(i14, i17));
                    }
                } else {
                    if (i16 != 16) {
                        throw new IllegalStateException("unknown flag for pos " + i14 + " " + Long.toBinaryString(i16));
                    }
                    list.add(new e(i14, i10 + i13, true));
                }
            }
        }

        private void e(int i10, int i11, int i12) {
            if (this.f4342b[i10 - 1] != 0) {
                return;
            }
            f(i10, i11, i12, false);
        }

        private boolean f(int i10, int i11, int i12, boolean z10) {
            int i13;
            int i14;
            int i15;
            if (z10) {
                i11--;
                i14 = i10;
                i13 = i11;
            } else {
                i13 = i10 - 1;
                i14 = i13;
            }
            while (i12 >= 0) {
                g gVar = (g) this.f4341a.get(i12);
                int i16 = gVar.f4355a;
                int i17 = gVar.f4357c;
                int i18 = i16 + i17;
                int i19 = gVar.f4356b + i17;
                if (z10) {
                    for (int i20 = i14 - 1; i20 >= i18; i20--) {
                        if (this.f4344d.b(i20, i13)) {
                            i15 = this.f4344d.a(i20, i13) ? 8 : 4;
                            this.f4343c[i13] = (i20 << 5) | 16;
                            this.f4342b[i20] = (i13 << 5) | i15;
                            return true;
                        }
                    }
                } else {
                    for (int i21 = i11 - 1; i21 >= i19; i21--) {
                        if (this.f4344d.b(i13, i21)) {
                            i15 = this.f4344d.a(i13, i21) ? 8 : 4;
                            int i22 = i10 - 1;
                            this.f4342b[i22] = (i21 << 5) | 16;
                            this.f4343c[i21] = (i22 << 5) | i15;
                            return true;
                        }
                    }
                }
                i14 = gVar.f4355a;
                i11 = gVar.f4356b;
                i12--;
            }
            return false;
        }

        private void g() {
            int i10 = this.f4345e;
            int i11 = this.f4346f;
            for (int size = this.f4341a.size() - 1; size >= 0; size--) {
                g gVar = (g) this.f4341a.get(size);
                int i12 = gVar.f4355a;
                int i13 = gVar.f4357c;
                int i14 = i12 + i13;
                int i15 = gVar.f4356b + i13;
                if (this.f4347g) {
                    while (i10 > i14) {
                        e(i10, i11, size);
                        i10--;
                    }
                    while (i11 > i15) {
                        h(i10, i11, size);
                        i11--;
                    }
                }
                for (int i16 = 0; i16 < gVar.f4357c; i16++) {
                    int i17 = gVar.f4355a + i16;
                    int i18 = gVar.f4356b + i16;
                    int i19 = this.f4344d.a(i17, i18) ? 1 : 2;
                    this.f4342b[i17] = (i18 << 5) | i19;
                    this.f4343c[i18] = (i17 << 5) | i19;
                }
                i10 = gVar.f4355a;
                i11 = gVar.f4356b;
            }
        }

        private void h(int i10, int i11, int i12) {
            if (this.f4343c[i11 - 1] != 0) {
                return;
            }
            f(i10, i11, i12, true);
        }

        private static e i(List list, int i10, boolean z10) {
            int size = list.size() - 1;
            while (size >= 0) {
                e eVar = (e) list.get(size);
                if (eVar.f4348a == i10 && eVar.f4350c == z10) {
                    list.remove(size);
                    while (size < list.size()) {
                        ((e) list.get(size)).f4349b += z10 ? 1 : -1;
                        size++;
                    }
                    return eVar;
                }
                size--;
            }
            return null;
        }

        public void d(p pVar) {
            androidx.recyclerview.widget.e eVar = pVar instanceof androidx.recyclerview.widget.e ? (androidx.recyclerview.widget.e) pVar : new androidx.recyclerview.widget.e(pVar);
            ArrayList arrayList = new ArrayList();
            int i10 = this.f4345e;
            int i11 = this.f4346f;
            for (int size = this.f4341a.size() - 1; size >= 0; size--) {
                g gVar = (g) this.f4341a.get(size);
                int i12 = gVar.f4357c;
                int i13 = gVar.f4355a + i12;
                int i14 = gVar.f4356b + i12;
                if (i13 < i10) {
                    c(arrayList, eVar, i13, i10 - i13, i13);
                }
                if (i14 < i11) {
                    b(arrayList, eVar, i13, i11 - i14, i14);
                }
                for (int i15 = i12 - 1; i15 >= 0; i15--) {
                    int[] iArr = this.f4342b;
                    int i16 = gVar.f4355a;
                    if ((iArr[i16 + i15] & 31) == 2) {
                        eVar.d(i16 + i15, 1, this.f4344d.c(i16 + i15, gVar.f4356b + i15));
                    }
                }
                i10 = gVar.f4355a;
                i11 = gVar.f4356b;
            }
            eVar.e();
        }
    }

    public static abstract class d {
        public abstract boolean areContentsTheSame(Object obj, Object obj2);

        public abstract boolean areItemsTheSame(Object obj, Object obj2);

        public Object getChangePayload(Object obj, Object obj2) {
            return null;
        }
    }

    private static class e {

        /* renamed from: a, reason: collision with root package name */
        int f4348a;

        /* renamed from: b, reason: collision with root package name */
        int f4349b;

        /* renamed from: c, reason: collision with root package name */
        boolean f4350c;

        public e(int i10, int i11, boolean z10) {
            this.f4348a = i10;
            this.f4349b = i11;
            this.f4350c = z10;
        }
    }

    static class f {

        /* renamed from: a, reason: collision with root package name */
        int f4351a;

        /* renamed from: b, reason: collision with root package name */
        int f4352b;

        /* renamed from: c, reason: collision with root package name */
        int f4353c;

        /* renamed from: d, reason: collision with root package name */
        int f4354d;

        public f() {
        }

        public f(int i10, int i11, int i12, int i13) {
            this.f4351a = i10;
            this.f4352b = i11;
            this.f4353c = i12;
            this.f4354d = i13;
        }
    }

    static class g {

        /* renamed from: a, reason: collision with root package name */
        int f4355a;

        /* renamed from: b, reason: collision with root package name */
        int f4356b;

        /* renamed from: c, reason: collision with root package name */
        int f4357c;

        /* renamed from: d, reason: collision with root package name */
        boolean f4358d;

        /* renamed from: e, reason: collision with root package name */
        boolean f4359e;

        g() {
        }
    }

    public static c a(b bVar) {
        return b(bVar, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c b(b bVar, boolean z10) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int e10 = bVar.e();
        int d10 = bVar.d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new f(0, e10, 0, d10));
        int abs = e10 + d10 + Math.abs(e10 - d10);
        int i15 = abs * 2;
        int[] iArr = new int[i15];
        int[] iArr2 = new int[i15];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            f fVar = (f) arrayList2.remove(arrayList2.size() - 1);
            g c10 = c(bVar, fVar.f4351a, fVar.f4352b, fVar.f4353c, fVar.f4354d, iArr, iArr2, abs);
            if (c10 != null) {
                if (c10.f4357c > 0) {
                    arrayList.add(c10);
                }
                c10.f4355a += fVar.f4351a;
                c10.f4356b += fVar.f4353c;
                f fVar2 = arrayList3.isEmpty() ? new f() : (f) arrayList3.remove(arrayList3.size() - 1);
                fVar2.f4351a = fVar.f4351a;
                fVar2.f4353c = fVar.f4353c;
                if (c10.f4359e) {
                    i11 = c10.f4355a;
                } else if (c10.f4358d) {
                    i11 = c10.f4355a - 1;
                } else {
                    fVar2.f4352b = c10.f4355a;
                    i10 = c10.f4356b - 1;
                    fVar2.f4354d = i10;
                    arrayList2.add(fVar2);
                    if (c10.f4359e) {
                        int i16 = c10.f4355a;
                        i12 = c10.f4357c;
                        i13 = i16 + i12;
                    } else if (c10.f4358d) {
                        int i17 = c10.f4355a;
                        i12 = c10.f4357c;
                        i13 = i17 + i12 + 1;
                    } else {
                        int i18 = c10.f4355a;
                        int i19 = c10.f4357c;
                        fVar.f4351a = i18 + i19;
                        i14 = c10.f4356b + i19 + 1;
                        fVar.f4353c = i14;
                        arrayList2.add(fVar);
                    }
                    fVar.f4351a = i13;
                    i14 = c10.f4356b + i12;
                    fVar.f4353c = i14;
                    arrayList2.add(fVar);
                }
                fVar2.f4352b = i11;
                i10 = c10.f4356b;
                fVar2.f4354d = i10;
                arrayList2.add(fVar2);
                if (c10.f4359e) {
                }
                fVar.f4351a = i13;
                i14 = c10.f4356b + i12;
                fVar.f4353c = i14;
                arrayList2.add(fVar);
            } else {
                arrayList3.add(fVar);
            }
        }
        Collections.sort(arrayList, f4340a);
        return new c(bVar, arrayList, iArr, iArr2, z10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        if (r24[r13 - 1] < r24[r13 + r5]) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b5, code lost:
    
        if (r25[r12 - 1] < r25[r12 + 1]) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de A[LOOP:4: B:54:0x00ca->B:58:0x00de, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e9 A[EDGE_INSN: B:59:0x00e9->B:60:0x00e9 BREAK  A[LOOP:4: B:54:0x00ca->B:58:0x00de], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static g c(b bVar, int i10, int i11, int i12, int i13, int[] iArr, int[] iArr2, int i14) {
        int i15;
        int i16;
        boolean z10;
        int i17;
        int i18;
        int i19;
        boolean z11;
        int i20;
        int i21 = i11 - i10;
        int i22 = i13 - i12;
        int i23 = 1;
        if (i21 < 1 || i22 < 1) {
            return null;
        }
        int i24 = i21 - i22;
        int i25 = ((i21 + i22) + 1) / 2;
        int i26 = (i14 - i25) - 1;
        int i27 = i14 + i25 + 1;
        Arrays.fill(iArr, i26, i27, 0);
        Arrays.fill(iArr2, i26 + i24, i27 + i24, i21);
        boolean z12 = i24 % 2 != 0;
        int i28 = 0;
        while (i28 <= i25) {
            int i29 = -i28;
            int i30 = i29;
            while (i30 <= i28) {
                if (i30 != i29) {
                    if (i30 != i28) {
                        int i31 = i14 + i30;
                    }
                    i19 = iArr[(i14 + i30) - i23] + i23;
                    z11 = true;
                    for (i20 = i19 - i30; i19 < i21 && i20 < i22 && bVar.b(i10 + i19, i12 + i20); i20++) {
                        i19++;
                    }
                    int i32 = i14 + i30;
                    iArr[i32] = i19;
                    if (!z12 && i30 >= (i24 - i28) + 1 && i30 <= (i24 + i28) - 1 && i19 >= iArr2[i32]) {
                        g gVar = new g();
                        int i33 = iArr2[i32];
                        gVar.f4355a = i33;
                        gVar.f4356b = i33 - i30;
                        gVar.f4357c = iArr[i32] - i33;
                        gVar.f4358d = z11;
                        gVar.f4359e = false;
                        return gVar;
                    }
                    i30 += 2;
                    i23 = 1;
                }
                i19 = iArr[i14 + i30 + i23];
                z11 = false;
                while (i19 < i21) {
                    i19++;
                }
                int i322 = i14 + i30;
                iArr[i322] = i19;
                if (!z12) {
                }
                i30 += 2;
                i23 = 1;
            }
            int i34 = i29;
            while (i34 <= i28) {
                int i35 = i34 + i24;
                if (i35 != i28 + i24) {
                    if (i35 != i29 + i24) {
                        int i36 = i14 + i35;
                        i15 = 1;
                    } else {
                        i15 = 1;
                    }
                    i16 = iArr2[(i14 + i35) + i15] - i15;
                    z10 = true;
                    i17 = i16 - i35;
                    while (i16 > 0 && i17 > 0) {
                        i18 = i21;
                        if (bVar.b((i10 + i16) - 1, (i12 + i17) - 1)) {
                            break;
                        }
                        i16--;
                        i17--;
                        i21 = i18;
                    }
                    i18 = i21;
                    int i37 = i14 + i35;
                    iArr2[i37] = i16;
                    if (z12 && i35 >= i29 && i35 <= i28 && iArr[i37] >= i16) {
                        g gVar2 = new g();
                        int i38 = iArr2[i37];
                        gVar2.f4355a = i38;
                        gVar2.f4356b = i38 - i35;
                        gVar2.f4357c = iArr[i37] - i38;
                        gVar2.f4358d = z10;
                        gVar2.f4359e = true;
                        return gVar2;
                    }
                    i34 += 2;
                    i21 = i18;
                } else {
                    i15 = 1;
                }
                i16 = iArr2[(i14 + i35) - i15];
                z10 = false;
                i17 = i16 - i35;
                while (i16 > 0) {
                    i18 = i21;
                    if (bVar.b((i10 + i16) - 1, (i12 + i17) - 1)) {
                    }
                }
                i18 = i21;
                int i372 = i14 + i35;
                iArr2[i372] = i16;
                if (z12) {
                }
                i34 += 2;
                i21 = i18;
            }
            i28++;
            i21 = i21;
            i23 = 1;
        }
        throw new IllegalStateException("DiffUtil hit an unexpected case while trying to calculate the optimal path. Please make sure your data is not changing during the diff calculation.");
    }
}
