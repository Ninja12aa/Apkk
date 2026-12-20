package d1;

import android.content.Context;
import androidx.work.l;
import e1.c;
import e1.e;
import e1.f;
import e1.g;
import e1.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class d implements c.a {

    /* renamed from: d, reason: collision with root package name */
    private static final String f26061d = l.f("WorkConstraintsTracker");

    /* renamed from: a, reason: collision with root package name */
    private final c f26062a;

    /* renamed from: b, reason: collision with root package name */
    private final e1.c[] f26063b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f26064c;

    public d(Context context, j1.a aVar, c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f26062a = cVar;
        this.f26063b = new e1.c[]{new e1.a(applicationContext, aVar), new e1.b(applicationContext, aVar), new h(applicationContext, aVar), new e1.d(applicationContext, aVar), new g(applicationContext, aVar), new f(applicationContext, aVar), new e(applicationContext, aVar)};
        this.f26064c = new Object();
    }

    @Override // e1.c.a
    public void a(List list) {
        synchronized (this.f26064c) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (c(str)) {
                        l.c().a(f26061d, String.format("Constraints met for %s", str), new Throwable[0]);
                        arrayList.add(str);
                    }
                }
                c cVar = this.f26062a;
                if (cVar != null) {
                    cVar.f(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // e1.c.a
    public void b(List list) {
        synchronized (this.f26064c) {
            try {
                c cVar = this.f26062a;
                if (cVar != null) {
                    cVar.b(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean c(String str) {
        synchronized (this.f26064c) {
            try {
                for (e1.c cVar : this.f26063b) {
                    if (cVar.d(str)) {
                        l.c().a(f26061d, String.format("Work %s constrained by %s", str, cVar.getClass().getSimpleName()), new Throwable[0]);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(Iterable iterable) {
        synchronized (this.f26064c) {
            try {
                for (e1.c cVar : this.f26063b) {
                    cVar.g(null);
                }
                for (e1.c cVar2 : this.f26063b) {
                    cVar2.e(iterable);
                }
                for (e1.c cVar3 : this.f26063b) {
                    cVar3.g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.f26064c) {
            try {
                for (e1.c cVar : this.f26063b) {
                    cVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
