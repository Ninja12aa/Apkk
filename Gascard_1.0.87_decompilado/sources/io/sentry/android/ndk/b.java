package io.sentry.android.ndk;

import io.sentry.ndk.NativeScope;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9469H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ d f9470L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ String f9471M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ String f9472Q;

    public /* synthetic */ b(d dVar, String str, String str2, int i6) {
        this.f9469H = i6;
        this.f9470L = dVar;
        this.f9471M = str;
        this.f9472Q = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9469H) {
            case 0:
                this.f9470L.f9477b.getClass();
                NativeScope.nativeSetExtra(this.f9471M, this.f9472Q);
                return;
            default:
                this.f9470L.f9477b.getClass();
                NativeScope.nativeSetTag(this.f9471M, this.f9472Q);
                return;
        }
    }
}
