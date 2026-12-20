package androidx.lifecycle;

import android.os.Handler;
import androidx.lifecycle.i;
import com.google.firebase.messaging.Constants;

/* loaded from: classes.dex */
public class h0 {

    /* renamed from: a, reason: collision with root package name */
    private final p f3899a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f3900b;

    /* renamed from: c, reason: collision with root package name */
    private a f3901c;

    public static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final p f3902a;

        /* renamed from: b, reason: collision with root package name */
        private final i.a f3903b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f3904c;

        public a(p pVar, i.a aVar) {
            aa.k.f(pVar, "registry");
            aa.k.f(aVar, Constants.FirelogAnalytics.PARAM_EVENT);
            this.f3902a = pVar;
            this.f3903b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3904c) {
                return;
            }
            this.f3902a.h(this.f3903b);
            this.f3904c = true;
        }
    }

    public h0(o oVar) {
        aa.k.f(oVar, "provider");
        this.f3899a = new p(oVar);
        this.f3900b = new Handler();
    }

    private final void f(i.a aVar) {
        a aVar2 = this.f3901c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.f3899a, aVar);
        this.f3901c = aVar3;
        Handler handler = this.f3900b;
        aa.k.c(aVar3);
        handler.postAtFrontOfQueue(aVar3);
    }

    public i a() {
        return this.f3899a;
    }

    public void b() {
        f(i.a.ON_START);
    }

    public void c() {
        f(i.a.ON_CREATE);
    }

    public void d() {
        f(i.a.ON_STOP);
        f(i.a.ON_DESTROY);
    }

    public void e() {
        f(i.a.ON_START);
    }
}
