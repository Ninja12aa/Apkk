package D;

import java.util.List;

/* loaded from: classes.dex */
public final class Y0 {

    /* renamed from: a, reason: collision with root package name */
    public final Q0 f1030a;

    /* renamed from: b, reason: collision with root package name */
    public final a1 f1031b;

    /* renamed from: c, reason: collision with root package name */
    public final C0091l f1032c;

    /* renamed from: d, reason: collision with root package name */
    public final List f1033d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1034e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1035f = false;

    public Y0(Q0 q0, a1 a1Var, C0091l c0091l, List list) {
        this.f1030a = q0;
        this.f1031b = a1Var;
        this.f1032c = c0091l;
        this.f1033d = list;
    }

    public final String toString() {
        return "UseCaseAttachInfo{mSessionConfig=" + this.f1030a + ", mUseCaseConfig=" + this.f1031b + ", mStreamSpec=" + this.f1032c + ", mCaptureTypes=" + this.f1033d + ", mAttached=" + this.f1034e + ", mActive=" + this.f1035f + '}';
    }
}
