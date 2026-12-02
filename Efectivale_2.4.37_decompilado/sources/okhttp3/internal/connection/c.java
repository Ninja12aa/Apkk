package okhttp3.internal.connection;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
