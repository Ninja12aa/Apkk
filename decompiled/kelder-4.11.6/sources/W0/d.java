package W0;

import X0.e;
import X0.f;
import X0.g;
import X0.h;
import X2.AbstractC0256h3;
import android.net.Uri;
import android.view.InputEvent;
import c5.AbstractC0767v;
import c5.E;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final e f3568a;

    public d(e eVar) {
        this.f3568a = eVar;
    }

    public ListenableFuture a(X0.a deletionRequest) {
        l.f(deletionRequest, "deletionRequest");
        throw null;
    }

    public ListenableFuture b() {
        return AbstractC0256h3.a(AbstractC0767v.b(AbstractC0767v.a(E.f6563a), new a(this, null)));
    }

    public ListenableFuture c(f request) {
        l.f(request, "request");
        throw null;
    }

    public ListenableFuture d(Uri attributionSource, InputEvent inputEvent) {
        l.f(attributionSource, "attributionSource");
        return AbstractC0256h3.a(AbstractC0767v.b(AbstractC0767v.a(E.f6563a), new b(this, attributionSource, inputEvent, null)));
    }

    public ListenableFuture e(Uri trigger) {
        l.f(trigger, "trigger");
        return AbstractC0256h3.a(AbstractC0767v.b(AbstractC0767v.a(E.f6563a), new c(this, trigger, null)));
    }

    public ListenableFuture f(g request) {
        l.f(request, "request");
        throw null;
    }

    public ListenableFuture g(h request) {
        l.f(request, "request");
        throw null;
    }
}
