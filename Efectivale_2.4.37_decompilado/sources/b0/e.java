package b0;

import androidx.sqlite.db.SupportSQLiteProgram;
import androidx.sqlite.db.SupportSQLiteQuery;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e implements SupportSQLiteQuery, SupportSQLiteProgram {

    /* renamed from: l, reason: collision with root package name */
    static final TreeMap f5366l = new TreeMap();

    /* renamed from: b, reason: collision with root package name */
    private volatile String f5367b;

    /* renamed from: e, reason: collision with root package name */
    final long[] f5368e;

    /* renamed from: f, reason: collision with root package name */
    final double[] f5369f;

    /* renamed from: g, reason: collision with root package name */
    final String[] f5370g;

    /* renamed from: h, reason: collision with root package name */
    final byte[][] f5371h;

    /* renamed from: i, reason: collision with root package name */
    private final int[] f5372i;

    /* renamed from: j, reason: collision with root package name */
    final int f5373j;

    /* renamed from: k, reason: collision with root package name */
    int f5374k;

    private e(int i6) {
        this.f5373j = i6;
        int i7 = i6 + 1;
        this.f5372i = new int[i7];
        this.f5368e = new long[i7];
        this.f5369f = new double[i7];
        this.f5370g = new String[i7];
        this.f5371h = new byte[i7];
    }

    public static e j(String str, int i6) {
        TreeMap treeMap = f5366l;
        synchronized (treeMap) {
            try {
                Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i6));
                if (ceilingEntry != null) {
                    treeMap.remove(ceilingEntry.getKey());
                    e eVar = (e) ceilingEntry.getValue();
                    eVar.m(str, i6);
                    return eVar;
                }
                e eVar2 = new e(i6);
                eVar2.m(str, i6);
                return eVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void y() {
        TreeMap treeMap = f5366l;
        if (treeMap.size() > 15) {
            int size = treeMap.size() - 10;
            Iterator it = treeMap.descendingKeySet().iterator();
            while (true) {
                int i6 = size - 1;
                if (size > 0) {
                    it.next();
                    it.remove();
                    size = i6;
                } else {
                    return;
                }
            }
        }
    }

    public void B() {
        TreeMap treeMap = f5366l;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f5373j), this);
            y();
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public void D(int i6, long j6) {
        this.f5372i[i6] = 2;
        this.f5368e[i6] = j6;
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public void G(int i6, byte[] bArr) {
        this.f5372i[i6] = 5;
        this.f5371h[i6] = bArr;
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public void V(int i6) {
        this.f5372i[i6] = 1;
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public String b() {
        return this.f5367b;
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public void c(SupportSQLiteProgram supportSQLiteProgram) {
        for (int i6 = 1; i6 <= this.f5374k; i6++) {
            int i7 = this.f5372i[i6];
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        if (i7 != 4) {
                            if (i7 == 5) {
                                supportSQLiteProgram.G(i6, this.f5371h[i6]);
                            }
                        } else {
                            supportSQLiteProgram.l(i6, this.f5370g[i6]);
                        }
                    } else {
                        supportSQLiteProgram.r(i6, this.f5369f[i6]);
                    }
                } else {
                    supportSQLiteProgram.D(i6, this.f5368e[i6]);
                }
            } else {
                supportSQLiteProgram.V(i6);
            }
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public void l(int i6, String str) {
        this.f5372i[i6] = 4;
        this.f5370g[i6] = str;
    }

    void m(String str, int i6) {
        this.f5367b = str;
        this.f5374k = i6;
    }

    @Override // androidx.sqlite.db.SupportSQLiteProgram
    public void r(int i6, double d6) {
        this.f5372i[i6] = 3;
        this.f5369f[i6] = d6;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
