package u2;

import O2.P7;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.concurrent.TimeUnit;
import t2.InterfaceC1718n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n extends P7 {

    /* renamed from: a, reason: collision with root package name */
    public final BasePendingResult f13539a;

    public n(BasePendingResult basePendingResult) {
        this.f13539a = basePendingResult;
    }

    @Override // O2.P7
    public final InterfaceC1718n a() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return this.f13539a.a();
    }
}
