package m3;

import android.content.Context;
import e3.z;
import u3.g0;
import x3.y;

/* loaded from: classes.dex */
public class f implements l3.h {

    /* renamed from: a, reason: collision with root package name */
    private final Context f30990a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f30991b;

    /* renamed from: c, reason: collision with root package name */
    private final z f30992c;

    public f(Context context, boolean z10, z zVar) {
        this.f30990a = context;
        this.f30991b = z10;
        this.f30992c = zVar;
    }

    @Override // l3.h
    public void a() {
        o3.c a10 = o3.d.a(this.f30990a, this.f30992c);
        if (a10 != null) {
            g0.f34456a.getDefinition().J(a10);
            if (this.f30991b) {
                y yVar = new y("15.0.1");
                y yVar2 = new y(a10.b().k("@Version"));
                if (yVar2.d(yVar)) {
                    throw new IllegalStateException(String.format("Metadata generated with version '%s' cannot be read. It should be at least '%s'.", yVar2, yVar));
                }
            }
        }
    }
}
