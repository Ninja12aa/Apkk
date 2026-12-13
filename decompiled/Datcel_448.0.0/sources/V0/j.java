package V0;

import S0.t0;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Map;
import java.util.Objects;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import u7.AbstractC1330t;
import v0.C1357U;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class j extends C1357U {

    /* renamed from: C, reason: collision with root package name */
    public static final j f6964C = new j(new i());

    /* renamed from: A, reason: collision with root package name */
    public final SparseArray f6965A;

    /* renamed from: B, reason: collision with root package name */
    public final SparseBooleanArray f6966B;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f6967t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f6968u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f6969v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f6970w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f6971x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f6972y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f6973z;

    static {
        AbstractC1330t.g(PipesIterator.DEFAULT_QUEUE_SIZE, 1001, 1002, 1003, 1004);
        AbstractC1330t.g(1005, 1006, 1007, 1008, 1009);
        AbstractC1330t.g(1010, 1011, 1012, 1013, 1014);
        AbstractC1527v.F(1015);
        AbstractC1527v.F(1016);
        AbstractC1527v.F(1017);
        AbstractC1527v.F(1018);
    }

    public j(i iVar) {
        super(iVar);
        this.f6967t = iVar.f6957t;
        this.f6968u = iVar.f6958u;
        this.f6969v = iVar.f6959v;
        this.f6970w = iVar.f6960w;
        this.f6971x = iVar.f6961x;
        this.f6972y = iVar.f6962y;
        this.f6973z = iVar.f6963z;
        this.f6965A = iVar.f6955A;
        this.f6966B = iVar.f6956B;
    }

    @Override // v0.C1357U
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class == obj.getClass()) {
            j jVar = (j) obj;
            if (super.equals(jVar) && this.f6967t == jVar.f6967t && this.f6968u == jVar.f6968u && this.f6969v == jVar.f6969v && this.f6970w == jVar.f6970w && this.f6971x == jVar.f6971x && this.f6972y == jVar.f6972y && this.f6973z == jVar.f6973z) {
                SparseBooleanArray sparseBooleanArray = this.f6966B;
                int size = sparseBooleanArray.size();
                SparseBooleanArray sparseBooleanArray2 = jVar.f6966B;
                if (sparseBooleanArray2.size() == size) {
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size) {
                            SparseArray sparseArray = this.f6965A;
                            int size2 = sparseArray.size();
                            SparseArray sparseArray2 = jVar.f6965A;
                            if (sparseArray2.size() == size2) {
                                for (int i10 = 0; i10 < size2; i10++) {
                                    int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i10));
                                    if (indexOfKey >= 0) {
                                        Map map = (Map) sparseArray.valueAt(i10);
                                        Map map2 = (Map) sparseArray2.valueAt(indexOfKey);
                                        if (map2.size() == map.size()) {
                                            for (Map.Entry entry : map.entrySet()) {
                                                t0 t0Var = (t0) entry.getKey();
                                                if (map2.containsKey(t0Var) && Objects.equals(entry.getValue(), map2.get(t0Var))) {
                                                }
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                        } else {
                            if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i9)) < 0) {
                                break;
                            }
                            i9++;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // v0.C1357U
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.f6967t ? 1 : 0)) * 961) + (this.f6968u ? 1 : 0)) * 961) + (this.f6969v ? 1 : 0)) * 28629151) + (this.f6970w ? 1 : 0)) * 31) + (this.f6971x ? 1 : 0)) * 31) + (this.f6972y ? 1 : 0)) * 961) + (this.f6973z ? 1 : 0)) * 31;
    }
}
