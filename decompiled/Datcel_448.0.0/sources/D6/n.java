package D6;

import C0.C0010c;
import J2.A;
import J5.B;
import a7.C0363a;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import b5.C0445b;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import e5.C0684c;
import e5.s;
import g5.C0759b;
import g5.C0762e;
import g5.C0764g;
import g5.C0765h;
import g5.C0771n;
import g5.E;
import g5.z;
import j5.C0864b;
import j5.C0869g;
import j5.C0870h;
import j5.C0875m;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.apache.tika.utils.StringUtils;
import org.json.JSONException;
import r2.AbstractC1195i;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1579a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1580b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1581c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1582d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1583e;

    public /* synthetic */ n() {
        this.f1579a = 3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1579a) {
            case 0:
                synchronized (o.f1587f) {
                    e eVar = (e) this.f1580b;
                    if (eVar != null) {
                        o.a((o) this.f1583e, eVar);
                    }
                    try {
                        if (a.a(o.f1588t)) {
                            Log.d("Sqflite", "delete database " + ((String) this.f1581c));
                        }
                        SQLiteDatabase.deleteDatabase(new File((String) this.f1581c));
                    } catch (Exception e9) {
                        Log.e("Sqflite", "error " + e9 + " while closing database " + o.f1592x);
                    }
                }
                ((Y6.i) this.f1582d).c(null);
                return;
            case 1:
                b5.g gVar = (b5.g) this.f1583e;
                C0771n c0771n = (C0771n) gVar.f819b;
                C0875m c0875m = (C0875m) ((C0870h) this.f1581c).f13396b;
                s3.k kVar = c0771n.f12235i;
                boolean N8 = kVar.N();
                C0764g c0764g = (C0764g) gVar.f820c;
                if (N8) {
                    kVar.t("update: " + c0764g, null, new Object[0]);
                }
                s3.k kVar2 = c0771n.f12237k;
                boolean N9 = kVar2.N();
                Map map = (Map) this.f1582d;
                if (N9) {
                    kVar2.t("update: " + c0764g + StringUtils.SPACE + map, null, new Object[0]);
                }
                C0759b c0759b = (C0759b) this.f1580b;
                C0869g c0869g = c0759b.f12170a;
                if (c0869g.isEmpty()) {
                    if (kVar.N()) {
                        kVar.t("update called with no changes. No-op", null, new Object[0]);
                    }
                    c0771n.i(c0875m, null, c0764g);
                    return;
                }
                C0759b x8 = AbstractC1198l.x(c0759b, c0771n.f12238n, c0764g, AbstractC1198l.f(c0771n.f12228b));
                long j9 = c0771n.l;
                c0771n.l = 1 + j9;
                E e10 = c0771n.f12238n;
                e10.getClass();
                c0771n.m((List) e10.f12143g.e(new z(e10, true, c0764g, c0759b, j9, x8)));
                c0771n.f12229c.e("m", c0764g.i(), map, null, new C0765h(c0771n, c0764g, j9, c0875m, 0));
                Iterator it = c0869g.iterator();
                while (it.hasNext()) {
                    c0771n.p(c0771n.a(c0764g.k((C0764g) ((Map.Entry) it.next()).getKey()), -9));
                }
                return;
            case 2:
                b5.m mVar = (b5.m) this.f1583e;
                C0771n c0771n2 = (C0771n) mVar.f9451b;
                C0764g c0764g2 = (C0764g) mVar.f9452c;
                C0875m c0875m2 = (C0875m) ((C0870h) this.f1581c).f13396b;
                s sVar = c0771n2.f12229c;
                ArrayList i9 = c0764g2.i();
                B b9 = new B(c0771n2, c0764g2, this.f1580b, (Object) c0875m2, 26);
                sVar.f11631G = true;
                boolean z8 = sVar.f11639h == e5.m.f11605e;
                Map map2 = (Map) this.f1582d;
                if (z8) {
                    sVar.m("om", i9, map2, b9);
                } else {
                    sVar.m.add(new e5.n("om", i9, map2, b9));
                }
                sVar.b();
                return;
            case 3:
                com.google.firebase.storage.n nVar = (com.google.firebase.storage.n) this.f1580b;
                N5.a aVar = new N5.a(nVar.b(), nVar.f11047b.f11009a, 1);
                ((M5.e) this.f1583e).a(aVar, true);
                boolean l = aVar.l();
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f1581c;
                if (l) {
                    try {
                        this.f1582d = new D2.p(aVar.i(), nVar).b();
                    } catch (JSONException e11) {
                        Log.e("GetMetadataTask", "Unable to parse resulting metadata. " + aVar.f4757f, e11);
                        taskCompletionSource.setException(com.google.firebase.storage.j.b(e11, 0));
                        return;
                    }
                }
                if (taskCompletionSource != null) {
                    aVar.a(taskCompletionSource, (com.google.firebase.storage.k) this.f1582d);
                    return;
                }
                return;
            case 4:
                C0771n c0771n3 = (C0771n) this.f1583e;
                E e12 = c0771n3.f12238n;
                final C0010c c0010c = (C0010c) this.f1580b;
                l5.i k2 = c0010c.k();
                e12.getClass();
                o5.s sVar2 = (o5.s) e12.f12143g.e(new A(2, e12, k2));
                final TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.f1581c;
                C0771n c0771n4 = (C0771n) c0010c.f819b;
                C0764g c0764g3 = (C0764g) c0010c.f820c;
                if (sVar2 != null) {
                    taskCompletionSource2.setResult(new C0445b(new b5.g(c0771n4, c0764g3), o5.m.k(sVar2)));
                    return;
                }
                E e13 = c0771n3.f12238n;
                l5.i k8 = c0010c.k();
                e13.getClass();
                e13.f12143g.e(new T6.c(1, e13, k8));
                E e14 = c0771n3.f12238n;
                e14.getClass();
                b5.g gVar2 = new b5.g(c0771n4, c0764g3);
                o5.m mVar2 = e14.f12143g.i(c0010c.k()).f14161a;
                final C0445b c0445b = new C0445b(gVar2, mVar2);
                boolean isEmpty = mVar2.f14685a.isEmpty();
                C0762e c0762e = c0771n3.f12234h;
                if (!isEmpty) {
                    ((C0864b) c0762e.f12182e.f14912b).schedule(new Z4.d(13, taskCompletionSource2, c0445b), 3000L, TimeUnit.MILLISECONDS);
                }
                s sVar3 = c0771n3.f12229c;
                ArrayList i10 = c0764g3.i();
                HashMap b10 = c0010c.k().f14190b.b();
                sVar3.getClass();
                TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                long j10 = sVar3.f11641j;
                sVar3.f11641j = 1 + j10;
                HashMap hashMap = new HashMap();
                hashMap.put("p", AbstractC1195i.o(i10));
                hashMap.put("q", b10);
                sVar3.f11644o.put(Long.valueOf(j10), new e5.o(hashMap, new C0684c(taskCompletionSource3)));
                if (sVar3.f11639h == e5.m.f11605e) {
                    sVar3.k(Long.valueOf(j10));
                }
                sVar3.b();
                Task task = taskCompletionSource3.getTask();
                C0864b c0864b = (C0864b) c0762e.f12182e.f14912b;
                final C0771n c0771n5 = (C0771n) this.f1582d;
                task.addOnCompleteListener(c0864b, new OnCompleteListener() { // from class: g5.l
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task2) {
                        List list;
                        D6.n nVar2 = D6.n.this;
                        TaskCompletionSource taskCompletionSource4 = taskCompletionSource2;
                        if (taskCompletionSource4.getTask().isComplete()) {
                            return;
                        }
                        if (!task2.isSuccessful()) {
                            C0445b c0445b2 = c0445b;
                            if (!c0445b2.f9425a.f14685a.isEmpty()) {
                                taskCompletionSource4.setResult(c0445b2);
                                return;
                            }
                            Exception exception = task2.getException();
                            Objects.requireNonNull(exception);
                            taskCompletionSource4.setException(exception);
                            return;
                        }
                        o5.s a2 = AbstractC1195i.a(task2.getResult(), o5.k.f14683e);
                        C0010c c0010c2 = c0010c;
                        l5.i k9 = c0010c2.k();
                        C0771n c0771n6 = (C0771n) nVar2.f1583e;
                        c0771n6.k(k9, true, true);
                        boolean h9 = k9.f14190b.h();
                        C0764g c0764g4 = k9.f14189a;
                        if (h9) {
                            list = c0771n6.f12238n.g(c0764g4, a2);
                        } else {
                            E e15 = c0771n6.f12238n;
                            list = (List) e15.f12143g.e(new u(e15, e15.m(k9), c0764g4, a2, 1));
                        }
                        c0771n5.m(list);
                        taskCompletionSource4.setResult(new C0445b(new b5.g((C0771n) c0010c2.f819b, (C0764g) c0010c2.f820c), new o5.m(a2, c0010c2.k().f14190b.f14187g)));
                        c0771n6.k(k9, false, true);
                    }
                });
                return;
            default:
                p.e eVar2 = (p.e) this.f1580b;
                if (eVar2 != null) {
                    C0363a c0363a = (C0363a) this.f1583e;
                    ((p.f) c0363a.f8461b).f14786M = true;
                    eVar2.f14772b.c(false);
                    ((p.f) c0363a.f8461b).f14786M = false;
                }
                p.n nVar2 = (p.n) this.f1581c;
                if (nVar2.isEnabled() && nVar2.hasSubMenu()) {
                    ((p.l) this.f1582d).q(nVar2, null, 4);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ n(Object obj, Object obj2, Object obj3, Object obj4, int i9) {
        this.f1579a = i9;
        this.f1583e = obj;
        this.f1580b = obj2;
        this.f1581c = obj3;
        this.f1582d = obj4;
    }
}
