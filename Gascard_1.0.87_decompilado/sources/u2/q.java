package u2;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Map;
import t2.InterfaceC1716l;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q implements InterfaceC1716l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasePendingResult f13545a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ io.sentry.util.q f13546b;

    public q(io.sentry.util.q qVar, BasePendingResult basePendingResult) {
        this.f13546b = qVar;
        this.f13545a = basePendingResult;
    }

    @Override // t2.InterfaceC1716l
    public final void a(Status status) {
        ((Map) this.f13546b.f10417L).remove(this.f13545a);
    }
}
