package androidx.fragment.app;

import android.os.Handler;

/* loaded from: classes.dex */
public abstract class T extends P {

    /* renamed from: S, reason: collision with root package name */
    public final M f5882S;

    /* renamed from: T, reason: collision with root package name */
    public final M f5883T;

    /* renamed from: U, reason: collision with root package name */
    public final Handler f5884U;

    /* renamed from: V, reason: collision with root package name */
    public final k0 f5885V;

    public T(M m6) {
        Handler handler = new Handler();
        this.f5882S = m6;
        this.f5883T = m6;
        this.f5884U = handler;
        this.f5885V = new k0();
    }
}
