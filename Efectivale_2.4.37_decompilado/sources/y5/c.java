package y5;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Delay;
import org.jetbrains.annotations.Nullable;
import s5.f;
import s5.h;
import x5.b0;
import x5.k0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c extends d implements Delay {

    @Nullable
    private volatile c _immediate;

    /* renamed from: f, reason: collision with root package name */
    private final Handler f15543f;

    /* renamed from: g, reason: collision with root package name */
    private final String f15544g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f15545h;

    /* renamed from: i, reason: collision with root package name */
    private final c f15546i;

    private c(Handler handler, String str, boolean z6) {
        super(null);
        this.f15543f = handler;
        this.f15544g = str;
        this.f15545h = z6;
        this._immediate = z6 ? this : null;
        c cVar = this._immediate;
        if (cVar == null) {
            cVar = new c(handler, str, true);
            this._immediate = cVar;
        }
        this.f15546i = cVar;
    }

    private final void x0(CoroutineContext coroutineContext, Runnable runnable) {
        k0.a(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        b0.b().m0(coroutineContext, runnable);
    }

    public boolean equals(Object obj) {
        if ((obj instanceof c) && ((c) obj).f15543f == this.f15543f) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return System.identityHashCode(this.f15543f);
    }

    @Override // x5.r
    public void m0(CoroutineContext coroutineContext, Runnable runnable) {
        if (!this.f15543f.post(runnable)) {
            x0(coroutineContext, runnable);
        }
    }

    @Override // x5.r
    public boolean t0(CoroutineContext coroutineContext) {
        if (this.f15545h && h.a(Looper.myLooper(), this.f15543f.getLooper())) {
            return false;
        }
        return true;
    }

    @Override // x5.r
    public String toString() {
        String w02 = w0();
        if (w02 == null) {
            String str = this.f15544g;
            if (str == null) {
                str = this.f15543f.toString();
            }
            if (this.f15545h) {
                return str + ".immediate";
            }
            return str;
        }
        return w02;
    }

    @Override // x5.o0
    /* renamed from: y0, reason: merged with bridge method [inline-methods] */
    public c v0() {
        return this.f15546i;
    }

    public /* synthetic */ c(Handler handler, String str, int i6, f fVar) {
        this(handler, (i6 & 2) != 0 ? null : str);
    }

    public c(Handler handler, String str) {
        this(handler, str, false);
    }
}
