package D0;

import S0.J;
import java.util.HashMap;
import q.C1124m;
import x1.C1436a;
import y0.AbstractC1506a;
import y0.C1521p;
import y0.InterfaceC1511f;
import y0.InterfaceC1514i;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements InterfaceC1514i, InterfaceC1511f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f1253a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1254b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1255c;

    public /* synthetic */ e(a aVar, int i9, long j9, long j10) {
        this.f1255c = aVar;
        this.f1254b = i9;
        this.f1253a = j9;
    }

    @Override // y0.InterfaceC1511f
    public void accept(Object obj) {
        C1436a c1436a = (C1436a) obj;
        x1.m mVar = (x1.m) this.f1255c;
        AbstractC1506a.j(mVar.f17473h);
        byte[] l = C1124m.l(c1436a.f17440c, c1436a.f17438a);
        C1521p c1521p = mVar.f17468c;
        c1521p.getClass();
        c1521p.H(l, l.length);
        mVar.f17466a.d(c1521p, l.length, 0);
        long j9 = c1436a.f17439b;
        long j10 = this.f1253a;
        if (j9 == -9223372036854775807L) {
            AbstractC1506a.i(mVar.f17473h.f16975s == Long.MAX_VALUE);
        } else {
            long j11 = mVar.f17473h.f16975s;
            j10 = j11 == Long.MAX_VALUE ? j10 + j9 : j9 + j11;
        }
        mVar.f17466a.b(j10, this.f1254b | 1, l.length, 0, null);
    }

    @Override // y0.InterfaceC1514i
    public void invoke(Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        a aVar = (a) this.f1255c;
        J j9 = aVar.f1241d;
        if (j9 != null) {
            String c3 = lVar.f1291c.c(aVar.f1239b, j9);
            HashMap hashMap = lVar.f1297i;
            Long l = (Long) hashMap.get(c3);
            HashMap hashMap2 = lVar.f1296h;
            Long l8 = (Long) hashMap2.get(c3);
            hashMap.put(c3, Long.valueOf((l == null ? 0L : l.longValue()) + this.f1253a));
            hashMap2.put(c3, Long.valueOf((l8 != null ? l8.longValue() : 0L) + this.f1254b));
        }
    }

    public /* synthetic */ e(x1.m mVar, long j9, int i9) {
        this.f1255c = mVar;
        this.f1253a = j9;
        this.f1254b = i9;
    }
}
