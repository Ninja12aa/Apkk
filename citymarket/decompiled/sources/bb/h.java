package bb;

import va.e0;
import va.y;

/* loaded from: classes3.dex */
public final class h extends e0 {

    /* renamed from: b, reason: collision with root package name */
    private final String f5290b;

    /* renamed from: c, reason: collision with root package name */
    private final long f5291c;

    /* renamed from: d, reason: collision with root package name */
    private final kb.h f5292d;

    public h(String str, long j10, kb.h hVar) {
        aa.k.f(hVar, "source");
        this.f5290b = str;
        this.f5291c = j10;
        this.f5292d = hVar;
    }

    @Override // va.e0
    public long c() {
        return this.f5291c;
    }

    @Override // va.e0
    public y d() {
        String str = this.f5290b;
        if (str != null) {
            return y.f35145g.b(str);
        }
        return null;
    }

    @Override // va.e0
    public kb.h e() {
        return this.f5292d;
    }
}
