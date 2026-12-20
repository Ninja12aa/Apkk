package p259q5;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.a;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class I0 extends M0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f34942b;

    public I0(int i10, a aVar) {
        super(i10);
        C3247p.i(aVar, "Null methods are not runnable.");
        this.f34942b = aVar;
    }

    @Override // p259q5.M0
    public final void a(@NonNull Status status) {
        try {
            this.f34942b.k(status);
        } catch (IllegalStateException e10) {
            Log.w("ApiCallRunner", "Exception reporting failure", e10);
        }
    }

    @Override // p259q5.M0
    public final void b(@NonNull RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        try {
            this.f34942b.k(new Status(10, Dc.a.m(new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length()), simpleName, ": ", localizedMessage)));
        } catch (IllegalStateException e10) {
            Log.w("ApiCallRunner", "Exception reporting failure", e10);
        }
    }

    @Override // p259q5.M0
    public final void c(@NonNull C3224w c3224w, boolean z10) {
        a aVar = this.f34942b;
        c3224w.f35188a.put(aVar, Boolean.valueOf(z10));
        Y0 y10 = new Y0(c3224w, aVar);
        aVar.getClass();
        synchronized (aVar.f17127a) {
            try {
                if (aVar.e()) {
                    y10.onComplete();
                } else {
                    aVar.f17130d.add(y10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p259q5.M0
    public final void d(C3190e0 c3190e0) throws DeadObjectException {
        try {
            a aVar = this.f34942b;
            p5.a.f fVar = c3190e0.f35084f;
            aVar.getClass();
            try {
                aVar.j(fVar);
            } catch (DeadObjectException e10) {
                aVar.k(new Status(8, e10.getLocalizedMessage(), (PendingIntent) null));
                throw e10;
            } catch (RemoteException e11) {
                aVar.k(new Status(8, e11.getLocalizedMessage(), (PendingIntent) null));
            }
        } catch (RuntimeException e12) {
            b(e12);
        }
    }
}
