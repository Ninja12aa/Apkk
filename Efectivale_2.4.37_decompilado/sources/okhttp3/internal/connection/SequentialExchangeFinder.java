package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.Metadata;
import okhttp3.internal.connection.RoutePlanner;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
