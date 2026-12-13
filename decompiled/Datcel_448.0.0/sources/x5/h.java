package x5;

import u5.C1290b;
import u5.C1291c;

/* loaded from: classes.dex */
public final class h implements u5.g {

    /* renamed from: a, reason: collision with root package name */
    public boolean f17638a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f17639b = false;

    /* renamed from: c, reason: collision with root package name */
    public C1291c f17640c;

    /* renamed from: d, reason: collision with root package name */
    public final f f17641d;

    public h(f fVar) {
        this.f17641d = fVar;
    }

    @Override // u5.g
    public final u5.g c(String str) {
        if (this.f17638a) {
            throw new C1290b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f17638a = true;
        this.f17641d.e(this.f17640c, str, this.f17639b);
        return this;
    }

    @Override // u5.g
    public final u5.g e(boolean z8) {
        if (this.f17638a) {
            throw new C1290b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f17638a = true;
        this.f17641d.c(this.f17640c, z8 ? 1 : 0, this.f17639b);
        return this;
    }
}
