package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.h;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class d {

    /* renamed from: h, reason: collision with root package name */
    private static final Executor f4274h = new c();

    /* renamed from: a, reason: collision with root package name */
    private final p f4275a;

    /* renamed from: b, reason: collision with root package name */
    final androidx.recyclerview.widget.c f4276b;

    /* renamed from: c, reason: collision with root package name */
    Executor f4277c;

    /* renamed from: e, reason: collision with root package name */
    private List f4279e;

    /* renamed from: g, reason: collision with root package name */
    int f4281g;

    /* renamed from: d, reason: collision with root package name */
    private final List f4278d = new CopyOnWriteArrayList();

    /* renamed from: f, reason: collision with root package name */
    private List f4280f = Collections.emptyList();

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f4282a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f4283b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4284c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Runnable f4285d;

        /* renamed from: androidx.recyclerview.widget.d$a$a, reason: collision with other inner class name */
        class C0070a extends h.b {
            C0070a() {
            }

            @Override // androidx.recyclerview.widget.h.b
            public boolean a(int i10, int i11) {
                Object obj = a.this.f4282a.get(i10);
                Object obj2 = a.this.f4283b.get(i11);
                if (obj != null && obj2 != null) {
                    return d.this.f4276b.b().areContentsTheSame(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.h.b
            public boolean b(int i10, int i11) {
                Object obj = a.this.f4282a.get(i10);
                Object obj2 = a.this.f4283b.get(i11);
                return (obj == null || obj2 == null) ? obj == null && obj2 == null : d.this.f4276b.b().areItemsTheSame(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.h.b
            public Object c(int i10, int i11) {
                Object obj = a.this.f4282a.get(i10);
                Object obj2 = a.this.f4283b.get(i11);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return d.this.f4276b.b().getChangePayload(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.h.b
            public int d() {
                return a.this.f4283b.size();
            }

            @Override // androidx.recyclerview.widget.h.b
            public int e() {
                return a.this.f4282a.size();
            }
        }

        class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ h.c f4288a;

            b(h.c cVar) {
                this.f4288a = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                d dVar = d.this;
                if (dVar.f4281g == aVar.f4284c) {
                    dVar.c(aVar.f4283b, this.f4288a, aVar.f4285d);
                }
            }
        }

        a(List list, List list2, int i10, Runnable runnable) {
            this.f4282a = list;
            this.f4283b = list2;
            this.f4284c = i10;
            this.f4285d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f4277c.execute(new b(h.a(new C0070a())));
        }
    }

    public interface b {
        void a(List list, List list2);
    }

    private static class c implements Executor {

        /* renamed from: a, reason: collision with root package name */
        final Handler f4290a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f4290a.post(runnable);
        }
    }

    public d(p pVar, androidx.recyclerview.widget.c cVar) {
        this.f4275a = pVar;
        this.f4276b = cVar;
        this.f4277c = cVar.c() != null ? cVar.c() : f4274h;
    }

    private void d(List list, Runnable runnable) {
        Iterator it = this.f4278d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(list, this.f4280f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void a(b bVar) {
        this.f4278d.add(bVar);
    }

    public List b() {
        return this.f4280f;
    }

    void c(List list, h.c cVar, Runnable runnable) {
        List list2 = this.f4280f;
        this.f4279e = list;
        this.f4280f = Collections.unmodifiableList(list);
        cVar.d(this.f4275a);
        d(list2, runnable);
    }

    public void e(List list) {
        f(list, null);
    }

    public void f(List list, Runnable runnable) {
        int i10 = this.f4281g + 1;
        this.f4281g = i10;
        List list2 = this.f4279e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List list3 = this.f4280f;
        if (list == null) {
            int size = list2.size();
            this.f4279e = null;
            this.f4280f = Collections.emptyList();
            this.f4275a.c(0, size);
            d(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.f4276b.a().execute(new a(list2, list, i10, runnable));
            return;
        }
        this.f4279e = list;
        this.f4280f = Collections.unmodifiableList(list);
        this.f4275a.b(0, list.size());
        d(list3, runnable);
    }
}
