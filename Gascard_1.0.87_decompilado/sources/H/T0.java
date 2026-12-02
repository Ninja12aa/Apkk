package H;

import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class T0 {

    /* renamed from: a, reason: collision with root package name */
    public final G0 f1228a;

    /* renamed from: b, reason: collision with root package name */
    public final W0 f1229b;

    /* renamed from: c, reason: collision with root package name */
    public final C0085l f1230c;

    /* renamed from: d, reason: collision with root package name */
    public final List f1231d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1232e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1233f = false;

    public T0(G0 g02, W0 w02, C0085l c0085l, List list) {
        this.f1228a = g02;
        this.f1229b = w02;
        this.f1230c = c0085l;
        this.f1231d = list;
    }

    public final String toString() {
        return "UseCaseAttachInfo{mSessionConfig=" + this.f1228a + ", mUseCaseConfig=" + this.f1229b + ", mStreamSpec=" + this.f1230c + ", mCaptureTypes=" + this.f1231d + ", mAttached=" + this.f1232e + ", mActive=" + this.f1233f + '}';
    }
}
