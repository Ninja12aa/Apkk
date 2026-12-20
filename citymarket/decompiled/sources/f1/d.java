package f1;

import android.content.Context;
import androidx.work.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: f, reason: collision with root package name */
    private static final String f27758f = l.f("ConstraintTracker");

    /* renamed from: a, reason: collision with root package name */
    protected final j1.a f27759a;

    /* renamed from: b, reason: collision with root package name */
    protected final Context f27760b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f27761c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final Set f27762d = new LinkedHashSet();

    /* renamed from: e, reason: collision with root package name */
    Object f27763e;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f27764a;

        a(List list) {
            this.f27764a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f27764a.iterator();
            while (it.hasNext()) {
                ((d1.a) it.next()).a(d.this.f27763e);
            }
        }
    }

    d(Context context, j1.a aVar) {
        this.f27760b = context.getApplicationContext();
        this.f27759a = aVar;
    }

    public void a(d1.a aVar) {
        synchronized (this.f27761c) {
            try {
                if (this.f27762d.add(aVar)) {
                    if (this.f27762d.size() == 1) {
                        this.f27763e = b();
                        l.c().a(f27758f, String.format("%s: initial state = %s", getClass().getSimpleName(), this.f27763e), new Throwable[0]);
                        e();
                    }
                    aVar.a(this.f27763e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract Object b();

    public void c(d1.a aVar) {
        synchronized (this.f27761c) {
            try {
                if (this.f27762d.remove(aVar) && this.f27762d.isEmpty()) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(Object obj) {
        synchronized (this.f27761c) {
            try {
                Object obj2 = this.f27763e;
                if (obj2 != obj && (obj2 == null || !obj2.equals(obj))) {
                    this.f27763e = obj;
                    this.f27759a.a().execute(new a(new ArrayList(this.f27762d)));
                }
            } finally {
            }
        }
    }

    public abstract void e();

    public abstract void f();
}
