package p231o9;

import com.onesignal.common.threading.N;
import com.onesignal.core.internal.application.impl.a;
import java.lang.ref.WeakReference;
import p041c9.c;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ApplicationService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lo9/g;", "Lo9/h;", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f33984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N f33985b;

    public g(a aVar, N n10) {
        this.f33984a = aVar;
        this.f33985b = n10;
    }

    @Override // p231o9.h
    public final void a() {
        c cVar = c.f16540a;
        WeakReference weakReference = new WeakReference(this.f33984a.f25776f);
        cVar.getClass();
        if (c.c(weakReference)) {
            return;
        }
        this.f33985b.b();
    }
}
