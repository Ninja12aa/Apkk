package p4;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import v4.z;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements IBinder.DeathRecipient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14925a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14926b;

    public /* synthetic */ l(Object obj, int i9) {
        this.f14925a = i9;
        this.f14926b = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        switch (this.f14925a) {
            case 0:
                p pVar = (p) this.f14926b;
                pVar.f14935b.d("reportBinderDeath", new Object[0]);
                if (pVar.f14942i.get() != null) {
                    throw new ClassCastException();
                }
                pVar.f14935b.d("%s : Binder has died.", pVar.f14936c);
                Iterator it = pVar.f14937d.iterator();
                while (it.hasNext()) {
                    k kVar = (k) it.next();
                    RemoteException remoteException = new RemoteException(String.valueOf(pVar.f14936c).concat(" : Binder has died."));
                    TaskCompletionSource taskCompletionSource = kVar.f14924a;
                    if (taskCompletionSource != null) {
                        taskCompletionSource.trySetException(remoteException);
                    }
                }
                pVar.f14937d.clear();
                synchronized (pVar.f14939f) {
                    pVar.d();
                }
                return;
            case 1:
                t4.h hVar = (t4.h) this.f14926b;
                hVar.f16313b.d("reportBinderDeath", new Object[0]);
                if (hVar.f16320i.get() != null) {
                    throw new ClassCastException();
                }
                hVar.f16313b.d("%s : Binder has died.", hVar.f16314c);
                Iterator it2 = hVar.f16315d.iterator();
                while (it2.hasNext()) {
                    t4.e eVar = (t4.e) it2.next();
                    RemoteException remoteException2 = new RemoteException(String.valueOf(hVar.f16314c).concat(" : Binder has died."));
                    TaskCompletionSource taskCompletionSource2 = eVar.f16305a;
                    if (taskCompletionSource2 != null) {
                        taskCompletionSource2.trySetException(remoteException2);
                    }
                }
                hVar.f16315d.clear();
                synchronized (hVar.f16317f) {
                    hVar.c();
                }
                return;
            default:
                v4.d dVar = (v4.d) this.f14926b;
                dVar.f17116b.b("reportBinderDeath", new Object[0]);
                if (dVar.f17124j.get() != null) {
                    throw new ClassCastException();
                }
                dVar.f17116b.b("%s : Binder has died.", dVar.f17117c);
                Iterator it3 = dVar.f17118d.iterator();
                while (it3.hasNext()) {
                    ((z) it3.next()).a(new RemoteException(String.valueOf(dVar.f17117c).concat(" : Binder has died.")));
                }
                dVar.f17118d.clear();
                synchronized (dVar.f17120f) {
                    dVar.e();
                }
                return;
        }
    }
}
