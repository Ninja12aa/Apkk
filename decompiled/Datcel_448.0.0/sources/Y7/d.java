package Y7;

import android.os.Handler;
import android.os.Looper;
import k4.e;

/* loaded from: classes.dex */
public final class d implements c {

    /* renamed from: b, reason: collision with root package name */
    public static d f8098b;

    /* renamed from: a, reason: collision with root package name */
    public final Object f8099a;

    public d() {
        this.f8099a = new Object();
        new Handler(Looper.getMainLooper(), new e(this, 0));
    }

    public d(Object obj) {
        this.f8099a = obj;
    }
}
