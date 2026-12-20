package androidx.dynamicanimation.animation;

import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* loaded from: classes.dex */
class a {

    /* renamed from: g, reason: collision with root package name */
    public static final ThreadLocal f3295g = new ThreadLocal();

    /* renamed from: d, reason: collision with root package name */
    private c f3299d;

    /* renamed from: a, reason: collision with root package name */
    private final androidx.collection.g f3296a = new androidx.collection.g();

    /* renamed from: b, reason: collision with root package name */
    final ArrayList f3297b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final C0047a f3298c = new C0047a();

    /* renamed from: e, reason: collision with root package name */
    long f3300e = 0;

    /* renamed from: f, reason: collision with root package name */
    private boolean f3301f = false;

    /* renamed from: androidx.dynamicanimation.animation.a$a, reason: collision with other inner class name */
    class C0047a {
        C0047a() {
        }

        void a() {
            a.this.f3300e = SystemClock.uptimeMillis();
            a aVar = a.this;
            aVar.c(aVar.f3300e);
            if (a.this.f3297b.size() > 0) {
                a.this.e().a();
            }
        }
    }

    interface b {
        boolean a(long j10);
    }

    static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final C0047a f3303a;

        c(C0047a c0047a) {
            this.f3303a = c0047a;
        }

        abstract void a();
    }

    private static class d extends c {

        /* renamed from: b, reason: collision with root package name */
        private final Choreographer f3304b;

        /* renamed from: c, reason: collision with root package name */
        private final Choreographer.FrameCallback f3305c;

        /* renamed from: androidx.dynamicanimation.animation.a$d$a, reason: collision with other inner class name */
        class ChoreographerFrameCallbackC0048a implements Choreographer.FrameCallback {
            ChoreographerFrameCallbackC0048a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j10) {
                d.this.f3303a.a();
            }
        }

        d(C0047a c0047a) {
            super(c0047a);
            this.f3304b = Choreographer.getInstance();
            this.f3305c = new ChoreographerFrameCallbackC0048a();
        }

        @Override // androidx.dynamicanimation.animation.a.c
        void a() {
            this.f3304b.postFrameCallback(this.f3305c);
        }
    }

    a() {
    }

    private void b() {
        if (this.f3301f) {
            for (int size = this.f3297b.size() - 1; size >= 0; size--) {
                if (this.f3297b.get(size) == null) {
                    this.f3297b.remove(size);
                }
            }
            this.f3301f = false;
        }
    }

    public static a d() {
        ThreadLocal threadLocal = f3295g;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        return (a) threadLocal.get();
    }

    private boolean f(b bVar, long j10) {
        Long l10 = (Long) this.f3296a.get(bVar);
        if (l10 == null) {
            return true;
        }
        if (l10.longValue() >= j10) {
            return false;
        }
        this.f3296a.remove(bVar);
        return true;
    }

    public void a(b bVar, long j10) {
        if (this.f3297b.size() == 0) {
            e().a();
        }
        if (!this.f3297b.contains(bVar)) {
            this.f3297b.add(bVar);
        }
        if (j10 > 0) {
            this.f3296a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j10));
        }
    }

    void c(long j10) {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (int i10 = 0; i10 < this.f3297b.size(); i10++) {
            b bVar = (b) this.f3297b.get(i10);
            if (bVar != null && f(bVar, uptimeMillis)) {
                bVar.a(j10);
            }
        }
        b();
    }

    c e() {
        if (this.f3299d == null) {
            this.f3299d = new d(this.f3298c);
        }
        return this.f3299d;
    }

    public void g(b bVar) {
        this.f3296a.remove(bVar);
        int indexOf = this.f3297b.indexOf(bVar);
        if (indexOf >= 0) {
            this.f3297b.set(indexOf, null);
            this.f3301f = true;
        }
    }
}
