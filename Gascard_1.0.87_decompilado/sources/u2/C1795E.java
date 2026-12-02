package u2;

import B.AbstractC0025m0;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import q2.AbstractC1565i;
import t2.InterfaceC1708d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u2.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1795E extends AbstractC1798H {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1565i f13493b;

    public C1795E(int i6, AbstractC1565i abstractC1565i) {
        super(i6);
        this.f13493b = abstractC1565i;
    }

    @Override // u2.AbstractC1798H
    public final void a(Status status) {
        try {
            this.f13493b.h(status);
        } catch (IllegalStateException e5) {
            Log.w("ApiCallRunner", "Exception reporting failure", e5);
        }
    }

    @Override // u2.AbstractC1798H
    public final void b(Exception exc) {
        try {
            this.f13493b.h(new Status(10, AbstractC0025m0.m(exc.getClass().getSimpleName(), ": ", exc.getLocalizedMessage()), null, null));
        } catch (IllegalStateException e5) {
            Log.w("ApiCallRunner", "Exception reporting failure", e5);
        }
    }

    @Override // u2.AbstractC1798H
    public final void c(t tVar) {
        try {
            AbstractC1565i abstractC1565i = this.f13493b;
            InterfaceC1708d interfaceC1708d = tVar.f13556f;
            abstractC1565i.getClass();
            try {
                abstractC1565i.g(interfaceC1708d);
            } catch (DeadObjectException e5) {
                abstractC1565i.h(new Status(8, e5.getLocalizedMessage(), null, null));
                throw e5;
            } catch (RemoteException e6) {
                abstractC1565i.h(new Status(8, e6.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e7) {
            b(e7);
        }
    }

    @Override // u2.AbstractC1798H
    public final void d(io.sentry.util.q qVar, boolean z3) {
        Boolean valueOf = Boolean.valueOf(z3);
        Map map = (Map) qVar.f10417L;
        AbstractC1565i abstractC1565i = this.f13493b;
        map.put(abstractC1565i, valueOf);
        abstractC1565i.b(new q(qVar, abstractC1565i));
    }
}
