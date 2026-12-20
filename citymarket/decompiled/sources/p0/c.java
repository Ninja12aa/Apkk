package p0;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import t0.e;

/* loaded from: classes.dex */
public class c implements e, t0.d {

    /* renamed from: i, reason: collision with root package name */
    static final TreeMap f32506i = new TreeMap();

    /* renamed from: a, reason: collision with root package name */
    private volatile String f32507a;

    /* renamed from: b, reason: collision with root package name */
    final long[] f32508b;

    /* renamed from: c, reason: collision with root package name */
    final double[] f32509c;

    /* renamed from: d, reason: collision with root package name */
    final String[] f32510d;

    /* renamed from: e, reason: collision with root package name */
    final byte[][] f32511e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f32512f;

    /* renamed from: g, reason: collision with root package name */
    final int f32513g;

    /* renamed from: h, reason: collision with root package name */
    int f32514h;

    private c(int i10) {
        this.f32513g = i10;
        int i11 = i10 + 1;
        this.f32512f = new int[i11];
        this.f32508b = new long[i11];
        this.f32509c = new double[i11];
        this.f32510d = new String[i11];
        this.f32511e = new byte[i11][];
    }

    public static c c(String str, int i10) {
        TreeMap treeMap = f32506i;
        synchronized (treeMap) {
            try {
                Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (ceilingEntry == null) {
                    c cVar = new c(i10);
                    cVar.d(str, i10);
                    return cVar;
                }
                treeMap.remove(ceilingEntry.getKey());
                c cVar2 = (c) ceilingEntry.getValue();
                cVar2.d(str, i10);
                return cVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void e() {
        TreeMap treeMap = f32506i;
        if (treeMap.size() <= 15) {
            return;
        }
        int size = treeMap.size() - 10;
        Iterator it = treeMap.descendingKeySet().iterator();
        while (true) {
            int i10 = size - 1;
            if (size <= 0) {
                return;
            }
            it.next();
            it.remove();
            size = i10;
        }
    }

    @Override // t0.d
    public void A(int i10, String str) {
        this.f32512f[i10] = 4;
        this.f32510d[i10] = str;
    }

    @Override // t0.d
    public void H(int i10, double d10) {
        this.f32512f[i10] = 3;
        this.f32509c[i10] = d10;
    }

    @Override // t0.d
    public void U(int i10, long j10) {
        this.f32512f[i10] = 2;
        this.f32508b[i10] = j10;
    }

    @Override // t0.e
    public void a(t0.d dVar) {
        for (int i10 = 1; i10 <= this.f32514h; i10++) {
            int i11 = this.f32512f[i10];
            if (i11 == 1) {
                dVar.w0(i10);
            } else if (i11 == 2) {
                dVar.U(i10, this.f32508b[i10]);
            } else if (i11 == 3) {
                dVar.H(i10, this.f32509c[i10]);
            } else if (i11 == 4) {
                dVar.A(i10, this.f32510d[i10]);
            } else if (i11 == 5) {
                dVar.e0(i10, this.f32511e[i10]);
            }
        }
    }

    @Override // t0.e
    public String b() {
        return this.f32507a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    void d(String str, int i10) {
        this.f32507a = str;
        this.f32514h = i10;
    }

    @Override // t0.d
    public void e0(int i10, byte[] bArr) {
        this.f32512f[i10] = 5;
        this.f32511e[i10] = bArr;
    }

    public void release() {
        TreeMap treeMap = f32506i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f32513g), this);
            e();
        }
    }

    @Override // t0.d
    public void w0(int i10) {
        this.f32512f[i10] = 1;
    }
}
