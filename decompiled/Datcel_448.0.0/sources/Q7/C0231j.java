package Q7;

import java.util.concurrent.ScheduledFuture;

/* renamed from: Q7.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0231j implements InterfaceC0232k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5575a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5576b;

    public /* synthetic */ C0231j(Object obj, int i9) {
        this.f5575a = i9;
        this.f5576b = obj;
    }

    @Override // Q7.InterfaceC0232k
    public final void b(Throwable th) {
        switch (this.f5575a) {
            case 0:
                if (th != null) {
                    ((ScheduledFuture) this.f5576b).cancel(false);
                    break;
                }
                break;
            case 1:
                ((R7.d) this.f5576b).invoke(th);
                break;
            default:
                ((O) this.f5576b).a();
                break;
        }
    }

    public final String toString() {
        switch (this.f5575a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f5576b) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + R7.d.class.getSimpleName() + '@' + E.j(this) + ']';
            default:
                return "DisposeOnCancel[" + ((O) this.f5576b) + ']';
        }
    }
}
