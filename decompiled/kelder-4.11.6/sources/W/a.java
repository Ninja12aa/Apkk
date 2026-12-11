package W;

import D.C0073c;
import D.C0111v0;
import D.InterfaceC0084h0;
import D.a1;
import I.m;
import V.S;
import q.InterfaceC1685a;
import v0.e;

/* loaded from: classes.dex */
public final class a implements a1, InterfaceC0084h0, m {

    /* renamed from: T, reason: collision with root package name */
    public static final C0073c f3555T = new C0073c("camerax.video.VideoCapture.videoOutput", S.class, null);

    /* renamed from: U, reason: collision with root package name */
    public static final C0073c f3556U = new C0073c("camerax.video.VideoCapture.videoEncoderInfoFinder", InterfaceC1685a.class, null);

    /* renamed from: V, reason: collision with root package name */
    public static final C0073c f3557V = new C0073c("camerax.video.VideoCapture.forceEnableSurfaceProcessing", Boolean.class, null);

    /* renamed from: S, reason: collision with root package name */
    public final C0111v0 f3558S;

    public a(C0111v0 c0111v0) {
        e.a(c0111v0.f1185S.containsKey(f3555T));
        this.f3558S = c0111v0;
    }

    @Override // D.F0
    public final D.S n() {
        return this.f3558S;
    }

    @Override // D.InterfaceC0082g0
    public final int p() {
        return 34;
    }
}
