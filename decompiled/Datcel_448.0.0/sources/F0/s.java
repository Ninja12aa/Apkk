package F0;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
import k1.C0905b;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class s implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final W0.e f2216a;

    /* renamed from: b, reason: collision with root package name */
    public final L5.c f2217b;

    /* renamed from: f, reason: collision with root package name */
    public G0.c f2221f;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2222t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f2223u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f2224v;

    /* renamed from: e, reason: collision with root package name */
    public final TreeMap f2220e = new TreeMap();

    /* renamed from: d, reason: collision with root package name */
    public final Handler f2219d = AbstractC1527v.n(this);

    /* renamed from: c, reason: collision with root package name */
    public final C0905b f2218c = new C0905b(1);

    public s(G0.c cVar, L5.c cVar2, W0.e eVar) {
        this.f2221f = cVar;
        this.f2217b = cVar2;
        this.f2216a = eVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (!this.f2224v) {
            if (message.what != 1) {
                return false;
            }
            q qVar = (q) message.obj;
            long j9 = qVar.f2209a;
            TreeMap treeMap = this.f2220e;
            long j10 = qVar.f2210b;
            Long l = (Long) treeMap.get(Long.valueOf(j10));
            if (l == null) {
                treeMap.put(Long.valueOf(j10), Long.valueOf(j9));
                return true;
            }
            if (l.longValue() > j9) {
                treeMap.put(Long.valueOf(j10), Long.valueOf(j9));
            }
        }
        return true;
    }
}
