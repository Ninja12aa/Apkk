package c5;

import java.util.concurrent.ScheduledFuture;

/* renamed from: c5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0751e implements g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6603a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f6604b;

    public /* synthetic */ C0751e(int i5, Object obj) {
        this.f6603a = i5;
        this.f6604b = obj;
    }

    public final String toString() {
        switch (this.f6603a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f6604b) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((R4.l) this.f6604b).getClass().getSimpleName() + '@' + AbstractC0767v.g(this) + ']';
            default:
                return "DisposeOnCancel[" + ((F) this.f6604b) + ']';
        }
    }
}
