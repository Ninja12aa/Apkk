package androidx.core.provider;

import android.graphics.Typeface;
import android.os.Handler;
import androidx.core.provider.f;
import androidx.core.provider.g;

/* loaded from: classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private final g.c f2910a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f2911b;

    /* renamed from: androidx.core.provider.a$a, reason: collision with other inner class name */
    class RunnableC0033a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f2912a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f2913b;

        RunnableC0033a(g.c cVar, Typeface typeface) {
            this.f2912a = cVar;
            this.f2913b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2912a.b(this.f2913b);
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ g.c f2915a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2916b;

        b(g.c cVar, int i10) {
            this.f2915a = cVar;
            this.f2916b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2915a.a(this.f2916b);
        }
    }

    a(g.c cVar, Handler handler) {
        this.f2910a = cVar;
        this.f2911b = handler;
    }

    private void a(int i10) {
        this.f2911b.post(new b(this.f2910a, i10));
    }

    private void c(Typeface typeface) {
        this.f2911b.post(new RunnableC0033a(this.f2910a, typeface));
    }

    void b(f.e eVar) {
        if (eVar.a()) {
            c(eVar.f2939a);
        } else {
            a(eVar.f2940b);
        }
    }
}
