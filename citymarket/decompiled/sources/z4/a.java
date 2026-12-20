package z4;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.collection.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import u3.g0;
import y3.f1;

/* loaded from: classes.dex */
public abstract class a extends Service {

    /* renamed from: a, reason: collision with root package name */
    private final h f36713a = new h();

    /* renamed from: b, reason: collision with root package name */
    private final c f36714b = new c();

    /* renamed from: c, reason: collision with root package name */
    private final Object f36715c = new Object();

    static void a(String str) {
    }

    private void b(int i10) {
        synchronized (this.f36715c) {
            try {
                List list = (List) this.f36713a.e(i10);
                if (list != null) {
                    a("EntityService: Discarding " + list.size() + " pending tasks for session " + i10);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).c();
                    }
                    list.clear();
                    this.f36713a.j(i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void d(d dVar) {
        a("EntityService: Readying task -- " + dVar);
        synchronized (this.f36715c) {
            try {
                List<d> list = (List) this.f36713a.e(dVar.n());
                if (list == null) {
                    list = new ArrayList();
                    this.f36713a.i(dVar.n(), list);
                } else {
                    for (d dVar2 : list) {
                        if (dVar2.m() == dVar.m() && dVar2.l().equals(dVar.l())) {
                            a("EntityService: Task ignored -- " + dVar);
                            return;
                        }
                    }
                }
                list.add(dVar);
                if (list.size() > 2) {
                    Collections.sort(list.subList(1, list.size()), d.f36729i);
                }
                if (list.size() == 1) {
                    a("EntityService: Task starting immediately -- " + dVar);
                    this.f36714b.a(dVar);
                } else {
                    a("EntityService: Task will wait -- " + dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void e(int i10, x4.d dVar, String str, int i11, int i12) {
        if (i11 == 1 || i11 == 4) {
            d(new d(this, i10, dVar, str, 4, -1));
        }
        if (i11 != 4) {
            d(new d(this, i10, dVar, str, i11, i12));
        }
    }

    void c(d dVar, String str, b bVar) {
        if (bVar != null) {
            a("EntityService: Task FINISHED_OK -- " + dVar);
            Intent intent = new Intent(str);
            b.h(intent, bVar);
            k0.a.b(this).d(intent);
        } else {
            a("EntityService: Task FINISHED_NO_DATA -- " + dVar);
        }
        synchronized (this.f36715c) {
            try {
                List list = (List) this.f36713a.e(dVar.n());
                if (dVar.e()) {
                    if (list != null && list.contains(dVar)) {
                        g0.f34465j.c("Task reports being cancelled, but it was in the list of running tasks! " + dVar);
                    }
                } else {
                    if (list == null || !list.contains(dVar)) {
                        throw new IllegalStateException("Task reports being finished, but it was not in the list of running tasks! " + dVar);
                    }
                    if (list.indexOf(dVar) != 0) {
                        throw new IllegalStateException("Finished task should be the first one in its queue, but it's not. Task: " + dVar);
                    }
                    list.remove(dVar);
                    if (list.size() != 0) {
                        d dVar2 = (d) list.get(0);
                        a("Service: Waking up next task for session -- " + dVar2);
                        this.f36714b.a(dVar2);
                    } else {
                        a("Service: No more tasks for session -- " + dVar.n());
                        this.f36713a.j(dVar.n());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        if (intent == null) {
            return 2;
        }
        String action = intent.getAction();
        int intExtra = intent.getIntExtra("DataViewSession", 0);
        if ("com.artech.services.EntityService.LOAD_DATA".equals(action)) {
            String stringExtra = intent.getStringExtra("IntentFilter");
            x4.d dVar = (x4.d) f1.d(intent, "DataProvider", x4.d.class);
            int intExtra2 = intent.getIntExtra("RequestType", 0);
            int intExtra3 = intent.getIntExtra("RequestCount", 0);
            if (intExtra == 0 || stringExtra == null || intExtra2 == 0 || dVar == null) {
                g0.f34465j.c("Incorrect intent passed to EntityService. Ignoring.");
                return 2;
            }
            e(intExtra, dVar, stringExtra, intExtra2, intExtra3);
        } else if ("com.artech.services.EntityService.DESTROY_SESSION".equals(action) && intExtra != 0) {
            b(intExtra);
        }
        return 2;
    }
}
