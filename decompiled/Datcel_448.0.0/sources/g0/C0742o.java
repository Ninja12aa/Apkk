package g0;

import h0.C0777a;
import java.nio.ByteBuffer;

/* renamed from: g0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0742o {

    /* renamed from: a, reason: collision with root package name */
    public int f12066a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final C0745r f12067b;

    /* renamed from: c, reason: collision with root package name */
    public C0745r f12068c;

    /* renamed from: d, reason: collision with root package name */
    public C0745r f12069d;

    /* renamed from: e, reason: collision with root package name */
    public int f12070e;

    /* renamed from: f, reason: collision with root package name */
    public int f12071f;

    public C0742o(C0745r c0745r) {
        this.f12067b = c0745r;
        this.f12068c = c0745r;
    }

    public final void a() {
        this.f12066a = 1;
        this.f12068c = this.f12067b;
        this.f12071f = 0;
    }

    public final boolean b() {
        C0777a b9 = this.f12068c.f12082b.b();
        int a2 = b9.a(6);
        return !(a2 == 0 || ((ByteBuffer) b9.f6616d).get(a2 + b9.f6613a) == 0) || this.f12070e == 65039;
    }
}
