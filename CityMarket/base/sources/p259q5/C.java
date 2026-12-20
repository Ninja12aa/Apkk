package p259q5;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.a;
import java.util.HashSet;
import java.util.Iterator;
import p227o5.C3125b;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C implements U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f34921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34922b = false;

    public C(X x10) {
        this.f34921a = x10;
    }

    @Override // p259q5.U
    public final void a() {
        if (this.f34922b) {
            this.f34922b = false;
            B b10 = new B(this, this);
            W w10 = this.f34921a.f35029i;
            w10.sendMessage(w10.obtainMessage(1, b10));
        }
    }

    @Override // p259q5.U
    public final a b(a aVar) {
        X x10 = this.f34921a;
        try {
            T t10 = x10.f35038r;
            G0 g10 = t10.f35016x;
            g10.f34935a.add(aVar);
            aVar.f17131e.set(g10.f34936b);
            Object obj = aVar.f17136k;
            p5.a.f fVar = (p5.a.f) t10.f35007o.get(obj);
            C3247p.i(fVar, "Appropriate Api was not requested.");
            if (fVar.isConnected() || !x10.f35031k.containsKey(obj)) {
                try {
                    aVar.j(fVar);
                } catch (DeadObjectException e10) {
                    aVar.k(new Status(8, e10.getLocalizedMessage(), (PendingIntent) null));
                    throw e10;
                } catch (RemoteException e11) {
                    aVar.k(new Status(8, e11.getLocalizedMessage(), (PendingIntent) null));
                }
            } else {
                aVar.k(new Status(17));
            }
        } catch (DeadObjectException unused) {
            A a10 = new A(this, this);
            W w10 = x10.f35029i;
            w10.sendMessage(w10.obtainMessage(1, a10));
        }
        return aVar;
    }

    @Override // p259q5.U
    public final boolean c() {
        if (this.f34922b) {
            return false;
        }
        X x10 = this.f34921a;
        HashSet hashSet = x10.f35038r.f35015w;
        if (hashSet == null || hashSet.isEmpty()) {
            x10.h(null);
            return true;
        }
        this.f34922b = true;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((E0) it.next()).getClass();
        }
        return false;
    }

    @Override // p259q5.U
    public final void d() {
    }

    @Override // p259q5.U
    public final void e(Bundle bundle) {
    }

    @Override // p259q5.U
    public final void f(C3125b c3125b, p243p5.a aVar, boolean z10) {
    }

    @Override // p259q5.U
    public final void g(int i10) {
        X x10 = this.f34921a;
        x10.h(null);
        x10.f35039s.c(i10, this.f34922b);
    }
}
