package okio;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class m0 extends kotlin.collections.c implements RandomAccess {

    /* renamed from: g, reason: collision with root package name */
    public static final a f14202g = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private final f[] f14203e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f14204f;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        private final void a(long j6, e eVar, int i6, List list, int i7, int i8, List list2) {
            int i9;
            int i10;
            int i11;
            long j7;
            int i12 = i6;
            if (i7 < i8) {
                for (int i13 = i7; i13 < i8; i13++) {
                    if (((f) list.get(i13)).z() < i12) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                }
                f fVar = (f) list.get(i7);
                f fVar2 = (f) list.get(i8 - 1);
                if (i12 == fVar.z()) {
                    int intValue = ((Number) list2.get(i7)).intValue();
                    int i14 = i7 + 1;
                    f fVar3 = (f) list.get(i14);
                    i9 = i14;
                    i10 = intValue;
                    fVar = fVar3;
                } else {
                    i9 = i7;
                    i10 = -1;
                }
                if (fVar.e(i12) != fVar2.e(i12)) {
                    int i15 = 1;
                    for (int i16 = i9 + 1; i16 < i8; i16++) {
                        if (((f) list.get(i16 - 1)).e(i12) != ((f) list.get(i16)).e(i12)) {
                            i15++;
                        }
                    }
                    long c7 = j6 + c(eVar) + 2 + (i15 * 2);
                    eVar.writeInt(i15);
                    eVar.writeInt(i10);
                    for (int i17 = i9; i17 < i8; i17++) {
                        byte e6 = ((f) list.get(i17)).e(i12);
                        if (i17 == i9 || e6 != ((f) list.get(i17 - 1)).e(i12)) {
                            eVar.writeInt(e6 & 255);
                        }
                    }
                    e eVar2 = new e();
                    while (i9 < i8) {
                        byte e7 = ((f) list.get(i9)).e(i12);
                        int i18 = i9 + 1;
                        int i19 = i18;
                        while (true) {
                            if (i19 < i8) {
                                if (e7 != ((f) list.get(i19)).e(i12)) {
                                    i11 = i19;
                                    break;
                                }
                                i19++;
                            } else {
                                i11 = i8;
                                break;
                            }
                        }
                        if (i18 == i11 && i12 + 1 == ((f) list.get(i9)).z()) {
                            eVar.writeInt(((Number) list2.get(i9)).intValue());
                            j7 = c7;
                        } else {
                            eVar.writeInt(((int) (c(eVar2) + c7)) * (-1));
                            j7 = c7;
                            a(j7, eVar2, i12 + 1, list, i9, i11, list2);
                        }
                        c7 = j7;
                        i9 = i11;
                    }
                    eVar.O(eVar2);
                    return;
                }
                int min = Math.min(fVar.z(), fVar2.z());
                int i20 = 0;
                for (int i21 = i12; i21 < min && fVar.e(i21) == fVar2.e(i21); i21++) {
                    i20++;
                }
                long c8 = j6 + c(eVar) + 2 + i20 + 1;
                eVar.writeInt(-i20);
                eVar.writeInt(i10);
                int i22 = i12 + i20;
                while (i12 < i22) {
                    eVar.writeInt(fVar.e(i12) & 255);
                    i12++;
                }
                if (i9 + 1 == i8) {
                    if (i22 == ((f) list.get(i9)).z()) {
                        eVar.writeInt(((Number) list2.get(i9)).intValue());
                        return;
                    }
                    throw new IllegalStateException("Check failed.");
                }
                e eVar3 = new e();
                eVar.writeInt(((int) (c(eVar3) + c8)) * (-1));
                a(c8, eVar3, i22, list, i9, i8, list2);
                eVar.O(eVar3);
                return;
            }
            throw new IllegalArgumentException("Failed requirement.");
        }

        static /* synthetic */ void b(a aVar, long j6, e eVar, int i6, List list, int i7, int i8, List list2, int i9, Object obj) {
            int i10;
            int i11;
            int i12;
            if ((i9 & 1) != 0) {
                j6 = 0;
            }
            long j7 = j6;
            if ((i9 & 4) != 0) {
                i10 = 0;
            } else {
                i10 = i6;
            }
            if ((i9 & 16) != 0) {
                i11 = 0;
            } else {
                i11 = i7;
            }
            if ((i9 & 32) != 0) {
                i12 = list.size();
            } else {
                i12 = i8;
            }
            aVar.a(j7, eVar, i10, list, i11, i12, list2);
        }

        private final long c(e eVar) {
            return eVar.size() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x00cb, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final m0 d(f... fVarArr) {
            s5.h.f(fVarArr, "byteStrings");
            s5.f fVar = null;
            if (fVarArr.length == 0) {
                return new m0(new f[0], new int[]{0, -1}, fVar);
            }
            List z6 = kotlin.collections.g.z(fVarArr);
            kotlin.collections.m.u(z6);
            int size = z6.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i6 = 0; i6 < size; i6++) {
                arrayList.add(-1);
            }
            int length = fVarArr.length;
            int i7 = 0;
            int i8 = 0;
            while (i7 < length) {
                arrayList.set(kotlin.collections.m.i(z6, fVarArr[i7], 0, 0, 6, null), Integer.valueOf(i8));
                i7++;
                i8++;
            }
            if (((f) z6.get(0)).z() > 0) {
                int i9 = 0;
                while (i9 < z6.size()) {
                    f fVar2 = (f) z6.get(i9);
                    int i10 = i9 + 1;
                    int i11 = i10;
                    while (i11 < z6.size()) {
                        f fVar3 = (f) z6.get(i11);
                        if (fVar3.A(fVar2)) {
                            if (fVar3.z() != fVar2.z()) {
                                if (((Number) arrayList.get(i11)).intValue() > ((Number) arrayList.get(i9)).intValue()) {
                                    z6.remove(i11);
                                    ((Number) arrayList.remove(i11)).intValue();
                                } else {
                                    i11++;
                                }
                            } else {
                                throw new IllegalArgumentException(("duplicate option: " + fVar3).toString());
                            }
                        }
                    }
                    i9 = i10;
                }
                e eVar = new e();
                b(this, 0L, eVar, 0, z6, 0, 0, arrayList, 53, null);
                int c7 = (int) c(eVar);
                int[] iArr = new int[c7];
                for (int i12 = 0; i12 < c7; i12++) {
                    iArr[i12] = eVar.readInt();
                }
                Object[] copyOf = Arrays.copyOf(fVarArr, fVarArr.length);
                s5.h.e(copyOf, "copyOf(...)");
                return new m0((f[]) copyOf, iArr, fVar);
            }
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }

        private a() {
        }
    }

    public /* synthetic */ m0(f[] fVarArr, int[] iArr, s5.f fVar) {
        this(fVarArr, iArr);
    }

    @Override // kotlin.collections.b
    public int b() {
        return this.f14203e.length;
    }

    @Override // kotlin.collections.b, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        return d((f) obj);
    }

    public /* bridge */ boolean d(f fVar) {
        return super.contains(fVar);
    }

    @Override // kotlin.collections.c, java.util.List
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public f get(int i6) {
        return this.f14203e[i6];
    }

    public final f[] f() {
        return this.f14203e;
    }

    public final int[] g() {
        return this.f14204f;
    }

    public /* bridge */ int h(f fVar) {
        return super.indexOf(fVar);
    }

    public /* bridge */ int i(f fVar) {
        return super.lastIndexOf(fVar);
    }

    @Override // kotlin.collections.c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof f)) {
            return -1;
        }
        return h((f) obj);
    }

    @Override // kotlin.collections.c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof f)) {
            return -1;
        }
        return i((f) obj);
    }

    private m0(f[] fVarArr, int[] iArr) {
        this.f14203e = fVarArr;
        this.f14204f = iArr;
    }
}
