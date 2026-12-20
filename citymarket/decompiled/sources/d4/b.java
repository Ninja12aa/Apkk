package d4;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import e3.b0;
import e3.w;
import java.util.ArrayList;
import java.util.UUID;
import u3.g0;
import y3.f1;

/* loaded from: classes.dex */
public class b implements l {

    /* renamed from: k, reason: collision with root package name */
    private static int f26085k = 1;

    /* renamed from: a, reason: collision with root package name */
    private final h f26086a;

    /* renamed from: b, reason: collision with root package name */
    private final e f26087b;

    /* renamed from: d, reason: collision with root package name */
    private j f26089d;

    /* renamed from: e, reason: collision with root package name */
    private a f26090e;

    /* renamed from: f, reason: collision with root package name */
    private o f26091f;

    /* renamed from: g, reason: collision with root package name */
    private o f26092g;

    /* renamed from: i, reason: collision with root package name */
    private boolean f26094i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f26095j;

    /* renamed from: c, reason: collision with root package name */
    private final int f26088c = n();

    /* renamed from: h, reason: collision with root package name */
    private ArrayList f26093h = new ArrayList();

    public class a extends BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        public final String f26096a = UUID.randomUUID().toString();

        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            z4.b a10 = z4.b.a(intent);
            if (a10 == null) {
                return;
            }
            if (a10.c() == 3) {
                b.this.f26094i = false;
            }
            o oVar = null;
            if (a10.c() == 3 && b.this.f26092g != null) {
                o oVar2 = a10.e() == 1 ? b.this.f26092g : null;
                b.this.f26092g = null;
                oVar = oVar2;
            }
            if (b.this.f26091f == null || !b.this.f26091f.h().equals(a10.b())) {
                if (oVar == null) {
                    oVar = new o(b.this.f26087b.e(), a10.b(), a10.c(), b.this.f26087b.d().m(), a10.g(), a10.e(), a10.f(), false);
                }
                if (a10.c() == 2 && oVar.j() != null && w.a(oVar.j()).size() != 0) {
                    b.this.f26092g = oVar;
                    return;
                }
            } else if (oVar == null) {
                oVar = new o(b.this.f26087b.e(), a10.b(), a10.c(), null, a10.g(), a10.e(), a10.f(), true);
            }
            b.this.p(oVar);
            b.this.o(oVar);
        }
    }

    public b(h hVar, e eVar) {
        this.f26086a = hVar;
        this.f26087b = eVar;
    }

    static synchronized int n() {
        int i10;
        synchronized (b.class) {
            i10 = f26085k;
            f26085k = i10 + 1;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(o oVar) {
        j jVar = this.f26089d;
        if (jVar != null && jVar.b() && oVar.o() && oVar.i() == 3 && oVar.k() == 0) {
            q(2, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(o oVar) {
        o oVar2;
        if (!oVar.e() && oVar != (oVar2 = this.f26091f)) {
            this.f26086a.B(this, oVar2, oVar, this.f26093h);
            this.f26091f = oVar;
        }
        g0.f34465j.b(String.format("Updating UI: %s (%s).", getName(), z4.b.d(oVar.i())));
        j jVar = this.f26089d;
        if (jVar != null) {
            jVar.c(oVar);
        }
    }

    private synchronized void q(int i10, int i11) {
        a aVar = this.f26090e;
        if (aVar != null) {
            Context i12 = g0.f34456a.i();
            Intent intent = new Intent("com.artech.services.EntityService.LOAD_DATA");
            intent.setComponent(new ComponentName(i12, (Class<?>) g0.f34456a.h().b()));
            intent.putExtra("DataViewSession", this.f26086a.i());
            f1.m(intent, "DataProvider", x4.d.class, this.f26087b.d());
            intent.putExtra("IntentFilter", aVar.f26096a);
            intent.putExtra("RequestType", i10);
            intent.putExtra("RequestCount", i11);
            this.f26094i = true;
            i12.startService(intent);
        }
    }

    @Override // d4.l
    public void a() {
        this.f26089d = null;
    }

    @Override // d4.l
    public void b(j jVar) {
        this.f26089d = jVar;
        this.f26095j = true;
    }

    @Override // d4.l
    public j c() {
        return this.f26089d;
    }

    @Override // d4.k
    public void d() {
        j jVar;
        if (this.f26094i || (jVar = this.f26089d) == null || !jVar.b()) {
            return;
        }
        q(2, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    @Override // d4.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(n nVar) {
        int i10;
        j jVar;
        o oVar;
        this.f26086a.K(this);
        if (nVar.f26146b && (oVar = this.f26091f) != null) {
            if (!oVar.o()) {
                i10 = -1;
            } else if (this.f26091f.d() > this.f26087b.d().n()) {
                i10 = this.f26091f.d();
            }
            jVar = this.f26089d;
            if (jVar != null) {
                jVar.e(nVar);
            }
            q(3, i10);
        }
        i10 = 0;
        jVar = this.f26089d;
        if (jVar != null) {
        }
        q(3, i10);
    }

    @Override // d4.k
    public b0 getDefinition() {
        return this.f26087b.a();
    }

    @Override // d4.k
    public int getId() {
        return this.f26088c;
    }

    @Override // d4.k
    public String getName() {
        return this.f26087b.a().getName();
    }

    @Override // d4.k
    public m getParent() {
        return this.f26086a;
    }

    @Override // d4.k
    public e l() {
        return this.f26087b;
    }

    @Override // d4.l
    public void onPause() {
        if (this.f26090e != null) {
            k0.a.b(g0.f34456a.i()).e(this.f26090e);
            this.f26090e = null;
        }
    }

    @Override // d4.l
    public void onResume() {
        o oVar;
        if (this.f26090e == null) {
            this.f26090e = new a();
            k0.a.b(g0.f34456a.i()).c(this.f26090e, new IntentFilter(this.f26090e.f26096a));
            j jVar = this.f26089d;
            if (jVar != null && jVar.b()) {
                if (!this.f26095j || (oVar = this.f26091f) == null) {
                    q(1, 0);
                } else {
                    p(oVar);
                    o(this.f26091f);
                }
            }
        }
        this.f26095j = false;
    }
}
