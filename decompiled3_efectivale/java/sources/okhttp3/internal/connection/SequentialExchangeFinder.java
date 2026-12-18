package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.Metadata;
import okhttp3.internal.connection.RoutePlanner;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public final class SequentialExchangeFinder implements ExchangeFinder {

    @NotNull
    private final RoutePlanner routePlanner;

    public SequentialExchangeFinder(@NotNull RoutePlanner routePlanner) {
        h.f(routePlanner, "routePlanner");
        this.routePlanner = routePlanner;
    }

    @Override // okhttp3.internal.connection.ExchangeFinder
    @NotNull
    public RealConnection find() {
        RoutePlanner.Plan plan;
        IOException iOException = null;
        while (!getRoutePlanner().isCanceled()) {
            try {
                plan = getRoutePlanner().plan();
            } catch (IOException e6) {
                if (iOException == null) {
                    iOException = e6;
                } else {
                    g5.b.a(iOException, e6);
                }
                if (!c.a(getRoutePlanner(), null, 1, null)) {
                    throw iOException;
                }
            }
            if (!plan.isReady()) {
                RoutePlanner.ConnectResult mo15connectTcp = plan.mo15connectTcp();
                if (mo15connectTcp.isSuccess()) {
                    mo15connectTcp = plan.mo16connectTlsEtc();
                }
                RoutePlanner.Plan component2 = mo15connectTcp.component2();
                Throwable component3 = mo15connectTcp.component3();
                if (component3 == null) {
                    if (component2 != null) {
                        getRoutePlanner().getDeferredPlans().addFirst(component2);
                    }
                } else {
                    throw component3;
                }
            }
            return plan.mo12handleSuccess();
        }
        throw new IOException("Canceled");
    }

    @Override // okhttp3.internal.connection.ExchangeFinder
    @NotNull
    public RoutePlanner getRoutePlanner() {
        return this.routePlanner;
    }
}
