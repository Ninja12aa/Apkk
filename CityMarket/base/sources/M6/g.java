package M6;

import N6.t;
import W5.C1246k;
import W5.K;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f4675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f4676b = new Handler(Looper.getMainLooper());

    public g(l lVar) {
        this.f4675a = lVar;
    }

    @NonNull
    public final K a() {
        l lVar = this.f4675a;
        N6.i iVar = l.f4683c;
        iVar.a("requestInAppReview (%s)", lVar.f4685b);
        if (lVar.f4684a == null) {
            Object[] objArr = new Object[0];
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", N6.i.b(iVar.f5061a, "Play Store app is either not installed or not the official version", objArr));
            }
            return W5.m.d(new a(-1));
        }
        final C1246k c1246k = new C1246k();
        final t tVar = lVar.f4684a;
        i iVar2 = new i(lVar, c1246k, c1246k);
        synchronized (tVar.f5079f) {
            tVar.f5078e.add(c1246k);
            c1246k.f8920a.addOnCompleteListener(new OnCompleteListener() { // from class: N6.k
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    t tVar2 = tVar;
                    C1246k c1246k2 = c1246k;
                    synchronized (tVar2.f5079f) {
                        tVar2.f5078e.remove(c1246k2);
                    }
                }
            });
        }
        synchronized (tVar.f5079f) {
            try {
                if (tVar.f5084k.getAndIncrement() > 0) {
                    N6.i iVar3 = tVar.f5075b;
                    Object[] objArr2 = new Object[0];
                    iVar3.getClass();
                    if (Log.isLoggable("PlayCore", 3)) {
                        Log.d("PlayCore", N6.i.b(iVar3.f5061a, "Already connected to the service.", objArr2));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        tVar.a().post(new N6.m(tVar, iVar2.f5062a, iVar2));
        return c1246k.f8920a;
    }
}
