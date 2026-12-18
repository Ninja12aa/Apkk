package okhttp3.internal.connection;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract /* synthetic */ class c {
    public static /* synthetic */ boolean a(RoutePlanner routePlanner, RealConnection realConnection, int i6, Object obj) {
        if (obj == null) {
            if ((i6 & 1) != 0) {
                realConnection = null;
            }
            return routePlanner.hasNext(realConnection);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hasNext");
    }
}
