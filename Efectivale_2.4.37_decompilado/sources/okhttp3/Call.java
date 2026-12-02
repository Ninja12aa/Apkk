package okhttp3;

import a6.a0;
import a6.y;
import kotlin.Metadata;
import okio.w0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public interface Call extends Cloneable {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public interface Factory {
        Call a(y yVar);
    }

    void cancel();

    void enqueue(Callback callback);

    a0 execute();

    boolean isCanceled();

    y request();

    w0 timeout();
}
