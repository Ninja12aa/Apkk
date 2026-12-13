package W0;

import S0.f0;
import android.os.Looper;
import android.os.SystemClock;
import g0.ThreadFactoryC0728a;
import java.io.IOException;
import java.util.concurrent.Executors;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class n implements o {

    /* renamed from: d, reason: collision with root package name */
    public static final I1.f f7219d = new I1.f(0, -9223372036854775807L, false);

    /* renamed from: e, reason: collision with root package name */
    public static final I1.f f7220e = new I1.f(2, -9223372036854775807L, false);

    /* renamed from: f, reason: collision with root package name */
    public static final I1.f f7221f = new I1.f(3, -9223372036854775807L, false);

    /* renamed from: a, reason: collision with root package name */
    public final X0.a f7222a;

    /* renamed from: b, reason: collision with root package name */
    public j f7223b;

    /* renamed from: c, reason: collision with root package name */
    public IOException f7224c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n(String str) {
        this(new X0.a(Executors.newSingleThreadExecutor(new ThreadFactoryC0728a(r3, 1)), new f0(6)));
        String h9 = U4.e.h("ExoPlayer:Loader:", str);
        String str2 = AbstractC1527v.f17731a;
    }

    @Override // W0.o
    public final void a() {
        IOException iOException;
        IOException iOException2 = this.f7224c;
        if (iOException2 != null) {
            throw iOException2;
        }
        j jVar = this.f7223b;
        if (jVar != null && (iOException = jVar.f7213e) != null && jVar.f7214f > jVar.f7209a) {
            throw iOException;
        }
    }

    public final void b() {
        j jVar = this.f7223b;
        AbstractC1506a.j(jVar);
        jVar.a(false);
    }

    public final boolean c() {
        return this.f7224c != null;
    }

    public final boolean d() {
        return this.f7223b != null;
    }

    public final void e(l lVar) {
        j jVar = this.f7223b;
        if (jVar != null) {
            jVar.a(true);
        }
        X0.a aVar = this.f7222a;
        if (lVar != null) {
            aVar.execute(new C6.c(lVar, 6));
        }
        f0 f0Var = aVar.f7332b;
        aVar.f7331a.shutdown();
    }

    public final void f(k kVar, i iVar, int i9) {
        Looper myLooper = Looper.myLooper();
        AbstractC1506a.j(myLooper);
        this.f7224c = null;
        j jVar = new j(this, myLooper, kVar, iVar, i9, SystemClock.elapsedRealtime());
        AbstractC1506a.i(this.f7223b == null);
        this.f7223b = jVar;
        jVar.b();
    }

    public n(X0.a aVar) {
        this.f7222a = aVar;
    }
}
