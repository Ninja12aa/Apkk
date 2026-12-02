package q2;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import o2.AbstractC1496a;
import t2.AbstractC1714j;
import t2.InterfaceC1708d;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1565i extends BasePendingResult {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1565i(AbstractC1714j abstractC1714j) {
        super(abstractC1714j);
        v.h("GoogleApiClient must not be null", abstractC1714j);
        v.h("Api must not be null", AbstractC1496a.f12184a);
    }

    public abstract void g(InterfaceC1708d interfaceC1708d);

    public final void h(Status status) {
        v.a("Failed result must not be success", !status.b());
        f(c(status));
    }
}
