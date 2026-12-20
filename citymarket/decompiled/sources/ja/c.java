package ja;

import aa.k;
import android.os.Handler;
import android.os.Looper;
import ia.n1;
import ia.t0;
import java.util.concurrent.CancellationException;
import r9.g;

/* loaded from: classes3.dex */
public final class c extends d {
    private volatile c _immediate;

    /* renamed from: c, reason: collision with root package name */
    private final Handler f29770c;

    /* renamed from: d, reason: collision with root package name */
    private final String f29771d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f29772e;

    /* renamed from: f, reason: collision with root package name */
    private final c f29773f;

    public c(Handler handler, String str) {
        this(handler, str, false);
    }

    private final void C(g gVar, Runnable runnable) {
        n1.a(gVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        t0.b().g(gVar, runnable);
    }

    @Override // ia.t1
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public c v() {
        return this.f29773f;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && ((c) obj).f29770c == this.f29770c;
    }

    @Override // ia.d0
    public void g(g gVar, Runnable runnable) {
        if (this.f29770c.post(runnable)) {
            return;
        }
        C(gVar, runnable);
    }

    public int hashCode() {
        return System.identityHashCode(this.f29770c);
    }

    @Override // ia.d0
    public boolean i(g gVar) {
        return (this.f29772e && k.a(Looper.myLooper(), this.f29770c.getLooper())) ? false : true;
    }

    @Override // ia.d0
    public String toString() {
        String w10 = w();
        if (w10 != null) {
            return w10;
        }
        String str = this.f29771d;
        if (str == null) {
            str = this.f29770c.toString();
        }
        if (!this.f29772e) {
            return str;
        }
        return str + ".immediate";
    }

    public /* synthetic */ c(Handler handler, String str, int i10, aa.g gVar) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    private c(Handler handler, String str, boolean z10) {
        super(null);
        this.f29770c = handler;
        this.f29771d = str;
        this.f29772e = z10;
        this._immediate = z10 ? this : null;
        c cVar = this._immediate;
        if (cVar == null) {
            cVar = new c(handler, str, true);
            this._immediate = cVar;
        }
        this.f29773f = cVar;
    }
}
