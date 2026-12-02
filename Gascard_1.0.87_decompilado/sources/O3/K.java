package O3;

import B.C0036y;
import B0.RunnableC0042e;
import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class K extends Binder {

    /* renamed from: e, reason: collision with root package name */
    public final A.j f3194e;

    public K(A.j jVar) {
        this.f3194e = jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final void a(L l4) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = l4.f3195a;
            AbstractServiceC0419g abstractServiceC0419g = (AbstractServiceC0419g) this.f3194e.f24L;
            b3.j jVar = new b3.j();
            abstractServiceC0419g.f3225H.execute(new RunnableC0042e(abstractServiceC0419g, intent, jVar, 6));
            jVar.f6233a.i(new Object(), new C0036y(7, l4));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
