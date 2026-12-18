package h2;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class e extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private final Looper f11949a;

    public e(Looper looper) {
        super(looper);
        this.f11949a = Looper.getMainLooper();
    }

    public e(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f11949a = Looper.getMainLooper();
    }
}
