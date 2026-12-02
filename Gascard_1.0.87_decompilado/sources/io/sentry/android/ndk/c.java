package io.sentry.android.ndk;

import io.sentry.ndk.NativeScope;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9473H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ d f9474L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ String f9475M;

    public /* synthetic */ c(d dVar, String str, int i6) {
        this.f9473H = i6;
        this.f9474L = dVar;
        this.f9475M = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9473H) {
            case 0:
                this.f9474L.f9477b.getClass();
                NativeScope.nativeRemoveTag(this.f9475M);
                return;
            default:
                this.f9474L.f9477b.getClass();
                NativeScope.nativeRemoveExtra(this.f9475M);
                return;
        }
    }
}
