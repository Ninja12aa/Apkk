package a;

import android.content.Context;
import androidx.activity.contextaware.OnContextAvailableListener;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final Set f0a = new CopyOnWriteArraySet();

    /* renamed from: b, reason: collision with root package name */
    private volatile Context f1b;

    public final void a(OnContextAvailableListener onContextAvailableListener) {
        h.f(onContextAvailableListener, "listener");
        Context context = this.f1b;
        if (context != null) {
            onContextAvailableListener.a(context);
        }
        this.f0a.add(onContextAvailableListener);
    }

    public final void b() {
        this.f1b = null;
    }

    public final void c(Context context) {
        h.f(context, "context");
        this.f1b = context;
        Iterator it = this.f0a.iterator();
        while (it.hasNext()) {
            ((OnContextAvailableListener) it.next()).a(context);
        }
    }

    public final Context d() {
        return this.f1b;
    }

    public final void e(OnContextAvailableListener onContextAvailableListener) {
        h.f(onContextAvailableListener, "listener");
        this.f0a.remove(onContextAvailableListener);
    }
}
