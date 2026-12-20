package m3;

import android.content.Context;
import e3.z;
import u3.g0;

/* loaded from: classes.dex */
public class b implements l3.h {

    /* renamed from: a, reason: collision with root package name */
    private final Context f30983a;

    /* renamed from: b, reason: collision with root package name */
    private final z f30984b;

    public b(Context context, z zVar) {
        this.f30983a = context;
        this.f30984b = zVar;
    }

    @Override // l3.h
    public void a() {
        t3.a<t3.b> d10;
        t3.b d11 = l3.i.d(this.f30983a, this.f30984b.e().toLowerCase() + ".deeplink", this.f30984b, true);
        if (d11 == null || (d10 = d11.d("DeepLinks")) == null) {
            return;
        }
        for (t3.b bVar : d10) {
            g0.f34456a.getDefinition().E(bVar.getString("link"), bVar.getString("panel"));
        }
    }
}
