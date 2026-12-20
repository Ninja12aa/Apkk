package p7;

import aa.k;

/* loaded from: classes3.dex */
public final class g extends n7.a {

    /* renamed from: a, reason: collision with root package name */
    private m7.d f32678a = m7.d.UNKNOWN;

    /* renamed from: b, reason: collision with root package name */
    private float f32679b;

    /* renamed from: c, reason: collision with root package name */
    private float f32680c;

    /* renamed from: d, reason: collision with root package name */
    private String f32681d;

    @Override // n7.a, n7.c
    public void a(m7.e eVar, String str) {
        k.f(eVar, "youTubePlayer");
        k.f(str, "videoId");
        this.f32681d = str;
    }

    @Override // n7.a, n7.c
    public void d(m7.e eVar, float f10) {
        k.f(eVar, "youTubePlayer");
        this.f32679b = f10;
    }

    @Override // n7.a, n7.c
    public void g(m7.e eVar, m7.d dVar) {
        k.f(eVar, "youTubePlayer");
        k.f(dVar, "state");
        this.f32678a = dVar;
    }

    @Override // n7.a, n7.c
    public void i(m7.e eVar, float f10) {
        k.f(eVar, "youTubePlayer");
        this.f32680c = f10;
    }

    public final float k() {
        return this.f32679b;
    }
}
