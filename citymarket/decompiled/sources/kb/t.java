package kb;

import com.google.common.primitives.UnsignedBytes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class t extends o9.c implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public static final a f30266d = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final i[] f30267b;

    /* renamed from: c, reason: collision with root package name */
    private final int[] f30268c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        private final void a(long j10, f fVar, int i10, List list, int i11, int i12, List list2) {
            int i13;
            int i14;
            int i15;
            int i16;
            f fVar2;
            int i17 = i10;
            if (!(i11 < i12)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (int i18 = i11; i18 < i12; i18++) {
                if (!(((i) list.get(i18)).t() >= i17)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            i iVar = (i) list.get(i11);
            i iVar2 = (i) list.get(i12 - 1);
            if (i17 == iVar.t()) {
                int intValue = ((Number) list2.get(i11)).intValue();
                int i19 = i11 + 1;
                i iVar3 = (i) list.get(i19);
                i13 = i19;
                i14 = intValue;
                iVar = iVar3;
            } else {
                i13 = i11;
                i14 = -1;
            }
            if (iVar.e(i17) == iVar2.e(i17)) {
                int min = Math.min(iVar.t(), iVar2.t());
                int i20 = 0;
                for (int i21 = i17; i21 < min && iVar.e(i21) == iVar2.e(i21); i21++) {
                    i20++;
                }
                long c10 = j10 + c(fVar) + 2 + i20 + 1;
                fVar.writeInt(-i20);
                fVar.writeInt(i14);
                int i22 = i17 + i20;
                while (i17 < i22) {
                    fVar.writeInt(iVar.e(i17) & UnsignedBytes.MAX_VALUE);
                    i17++;
                }
                if (i13 + 1 == i12) {
                    if (!(i22 == ((i) list.get(i13)).t())) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    fVar.writeInt(((Number) list2.get(i13)).intValue());
                    return;
                } else {
                    f fVar3 = new f();
                    fVar.writeInt(((int) (c(fVar3) + c10)) * (-1));
                    a(c10, fVar3, i22, list, i13, i12, list2);
                    fVar.S0(fVar3);
                    return;
                }
            }
            int i23 = 1;
            for (int i24 = i13 + 1; i24 < i12; i24++) {
                if (((i) list.get(i24 - 1)).e(i17) != ((i) list.get(i24)).e(i17)) {
                    i23++;
                }
            }
            long c11 = j10 + c(fVar) + 2 + (i23 * 2);
            fVar.writeInt(i23);
            fVar.writeInt(i14);
            for (int i25 = i13; i25 < i12; i25++) {
                byte e10 = ((i) list.get(i25)).e(i17);
                if (i25 == i13 || e10 != ((i) list.get(i25 - 1)).e(i17)) {
                    fVar.writeInt(e10 & UnsignedBytes.MAX_VALUE);
                }
            }
            f fVar4 = new f();
            while (i13 < i12) {
                byte e11 = ((i) list.get(i13)).e(i17);
                int i26 = i13 + 1;
                int i27 = i26;
                while (true) {
                    if (i27 >= i12) {
                        i15 = i12;
                        break;
                    } else {
                        if (e11 != ((i) list.get(i27)).e(i17)) {
                            i15 = i27;
                            break;
                        }
                        i27++;
                    }
                }
                if (i26 == i15 && i17 + 1 == ((i) list.get(i13)).t()) {
                    fVar.writeInt(((Number) list2.get(i13)).intValue());
                    i16 = i15;
                    fVar2 = fVar4;
                } else {
                    fVar.writeInt(((int) (c11 + c(fVar4))) * (-1));
                    i16 = i15;
                    fVar2 = fVar4;
                    a(c11, fVar4, i17 + 1, list, i13, i15, list2);
                }
                fVar4 = fVar2;
                i13 = i16;
            }
            fVar.S0(fVar4);
        }

        static /* synthetic */ void b(a aVar, long j10, f fVar, int i10, List list, int i11, int i12, List list2, int i13, Object obj) {
            aVar.a((i13 & 1) != 0 ? 0L : j10, fVar, (i13 & 4) != 0 ? 0 : i10, list, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? list.size() : i12, list2);
        }

        private final long c(f fVar) {
            return fVar.N() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:45:0x00e7, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final t d(i... iVarArr) {
            List v10;
            List l10;
            int g10;
            aa.k.f(iVarArr, "byteStrings");
            aa.g gVar = null;
            int i10 = 0;
            if (iVarArr.length == 0) {
                return new t(new i[0], new int[]{0, -1}, gVar);
            }
            v10 = o9.k.v(iVarArr);
            o9.s.q(v10);
            ArrayList arrayList = new ArrayList(iVarArr.length);
            for (i iVar : iVarArr) {
                arrayList.add(-1);
            }
            Object[] array = arrayList.toArray(new Integer[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            Integer[] numArr = (Integer[]) array;
            l10 = o9.o.l((Integer[]) Arrays.copyOf(numArr, numArr.length));
            int length = iVarArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                g10 = o9.o.g(v10, iVarArr[i11], 0, 0, 6, null);
                l10.set(g10, Integer.valueOf(i12));
                i11++;
                i12++;
            }
            if (!(((i) v10.get(0)).t() > 0)) {
                throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
            }
            int i13 = 0;
            while (i13 < v10.size()) {
                i iVar2 = (i) v10.get(i13);
                int i14 = i13 + 1;
                int i15 = i14;
                while (i15 < v10.size()) {
                    i iVar3 = (i) v10.get(i15);
                    if (!iVar3.x(iVar2)) {
                        break;
                    }
                    if (!(iVar3.t() != iVar2.t())) {
                        throw new IllegalArgumentException(("duplicate option: " + iVar3).toString());
                    }
                    if (((Number) l10.get(i15)).intValue() > ((Number) l10.get(i13)).intValue()) {
                        v10.remove(i15);
                        l10.remove(i15);
                    } else {
                        i15++;
                    }
                }
                i13 = i14;
            }
            f fVar = new f();
            b(this, 0L, fVar, 0, v10, 0, 0, l10, 53, null);
            int[] iArr = new int[(int) c(fVar)];
            while (!fVar.K()) {
                iArr[i10] = fVar.readInt();
                i10++;
            }
            Object[] copyOf = Arrays.copyOf(iVarArr, iVarArr.length);
            aa.k.e(copyOf, "java.util.Arrays.copyOf(this, size)");
            return new t((i[]) copyOf, iArr, gVar);
        }
    }

    private t(i[] iVarArr, int[] iArr) {
        this.f30267b = iVarArr;
        this.f30268c = iArr;
    }

    public static final t v(i... iVarArr) {
        return f30266d.d(iVarArr);
    }

    @Override // o9.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof i) {
            return m((i) obj);
        }
        return false;
    }

    @Override // o9.c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof i) {
            return t((i) obj);
        }
        return -1;
    }

    @Override // o9.a
    public int l() {
        return this.f30267b.length;
    }

    @Override // o9.c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof i) {
            return u((i) obj);
        }
        return -1;
    }

    public /* bridge */ boolean m(i iVar) {
        return super.contains(iVar);
    }

    @Override // o9.c, java.util.List
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public i get(int i10) {
        return this.f30267b[i10];
    }

    public final i[] q() {
        return this.f30267b;
    }

    public final int[] s() {
        return this.f30268c;
    }

    public /* bridge */ int t(i iVar) {
        return super.indexOf(iVar);
    }

    public /* bridge */ int u(i iVar) {
        return super.lastIndexOf(iVar);
    }

    public /* synthetic */ t(i[] iVarArr, int[] iArr, aa.g gVar) {
        this(iVarArr, iArr);
    }
}
