package J5;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final class O extends Binder {

    /* renamed from: a, reason: collision with root package name */
    public final D0.n f3883a;

    public O(D0.n nVar) {
        this.f3883a = nVar;
    }

    public final void a(P p9) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        Intent intent = p9.f3884a;
        AbstractServiceC0130h abstractServiceC0130h = (AbstractServiceC0130h) this.f3883a.f1314b;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        abstractServiceC0130h.f3916a.execute(new B2.j(abstractServiceC0130h, intent, taskCompletionSource, 3));
        taskCompletionSource.getTask().addOnCompleteListener(new L1.b(0), new M(p9, 1));
    }
}
