package androidx.fragment.app;

import java.util.ArrayList;

/* renamed from: androidx.fragment.app.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0672w implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6097S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f6098T;

    public /* synthetic */ RunnableC0672w(int i5, Object obj) {
        this.f6097S = i5;
        this.f6098T = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6097S) {
            case 0:
                H h6 = (H) this.f6098T;
                B0 b02 = h6.mViewLifecycleOwner;
                b02.f5818W.b(h6.mSavedViewRegistryState);
                h6.mSavedViewRegistryState = null;
                break;
            default:
                t0.a(4, (ArrayList) this.f6098T);
                break;
        }
    }
}
