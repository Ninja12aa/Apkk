package okhttp3.internal.connection;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public interface ExchangeFinder {
    @NotNull
    RealConnection find();

    @NotNull
    RoutePlanner getRoutePlanner();
}
