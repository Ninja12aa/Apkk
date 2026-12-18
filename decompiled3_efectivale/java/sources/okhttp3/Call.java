package okhttp3;

import a6.a0;
import a6.y;
import kotlin.Metadata;
import okio.w0;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public interface Call extends Cloneable {

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
