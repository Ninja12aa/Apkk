package h2;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private final Looper f11952a;

    public e(Looper looper) {
        super(looper);
        this.f11952a = Looper.getMainLooper();
    }

    public e(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f11952a = Looper.getMainLooper();
    }
}
