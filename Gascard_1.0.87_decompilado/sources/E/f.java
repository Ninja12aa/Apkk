package E;

import G5.i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends C.c {

    /* renamed from: c, reason: collision with root package name */
    public static final e f776c = e.OFF;

    /* renamed from: a, reason: collision with root package name */
    public final e f777a;

    /* renamed from: b, reason: collision with root package name */
    public final b f778b;

    public f(e eVar) {
        i.f("mode", eVar);
        this.f777a = eVar;
        this.f778b = b.VIDEO_STABILIZATION;
    }

    @Override // C.c
    public final b a() {
        return this.f778b;
    }

    public final String toString() {
        return "VideoStabilizationFeature(mode=" + this.f777a.name() + ')';
    }
}
