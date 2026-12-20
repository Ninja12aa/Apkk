package m3;

import android.content.Context;
import e3.z;

/* loaded from: classes.dex */
public final class h implements l3.h {

    /* renamed from: a, reason: collision with root package name */
    private final Context f30994a;

    /* renamed from: b, reason: collision with root package name */
    private final z f30995b;

    public h(Context context, z zVar) {
        aa.k.f(context, "context");
        aa.k.f(zVar, "app");
        this.f30994a = context;
        this.f30995b = zVar;
    }

    @Override // l3.h
    public void a() {
        t3.b c10 = l3.i.c(this.f30994a, "languages");
        j3.b a10 = c10 != null ? l3.e.a(this.f30994a, c10) : new j3.b();
        t3.b c11 = l3.i.c(this.f30994a, "GXImages");
        this.f30995b.h().N(c11 != null ? l3.d.a(this.f30994a, c11) : new i3.a());
        this.f30995b.h().O(a10);
    }
}
