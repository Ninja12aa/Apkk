package D2;

import C0.C0025s;
import C0.L;
import J2.C0097y;
import android.content.Context;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import q2.s;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1378a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f1379b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1380c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1381d;

    public /* synthetic */ a(long j9, String str, Context context) {
        this.f1379b = j9;
        this.f1380c = str;
        this.f1381d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar;
        switch (this.f1378a) {
            case 0:
                long j9 = this.f1379b;
                String str = (String) this.f1380c;
                Context appContext = (Context) this.f1381d;
                n nVar2 = d.f1392g;
                Long l = nVar2 != null ? (Long) nVar2.f1416c : null;
                if (d.f1392g == null) {
                    d.f1392g = new n(Long.valueOf(j9), null);
                    String str2 = d.f1394i;
                    kotlin.jvm.internal.k.e(appContext, "appContext");
                    o.b(appContext, str, str2);
                } else if (l != null) {
                    long longValue = j9 - l.longValue();
                    String str3 = d.f1386a;
                    if (longValue > (C0097y.b(s.b()) == null ? 60 : r4.f3627b) * PipesIterator.DEFAULT_QUEUE_SIZE) {
                        o.d(str, d.f1392g, d.f1394i);
                        String str4 = d.f1394i;
                        kotlin.jvm.internal.k.e(appContext, "appContext");
                        o.b(appContext, str, str4);
                        d.f1392g = new n(Long.valueOf(j9), null);
                    } else if (longValue > 1000 && (nVar = d.f1392g) != null) {
                        nVar.f1414a++;
                    }
                }
                n nVar3 = d.f1392g;
                if (nVar3 != null) {
                    nVar3.f1416c = Long.valueOf(j9);
                }
                n nVar4 = d.f1392g;
                if (nVar4 != null) {
                    nVar4.o();
                    break;
                }
                break;
            default:
                E0.h hVar = (E0.h) this.f1380c;
                hVar.getClass();
                String str5 = AbstractC1527v.f17731a;
                L l8 = hVar.f1924b.f636a;
                D0.f fVar = l8.f687s;
                D0.a L8 = fVar.L();
                long j10 = this.f1379b;
                Object obj = this.f1381d;
                fVar.M(L8, 26, new D0.d(L8, obj, j10));
                if (l8.P == obj) {
                    l8.m.e(26, new C0025s(2));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ a(E0.h hVar, Object obj, long j9) {
        this.f1380c = hVar;
        this.f1381d = obj;
        this.f1379b = j9;
    }
}
