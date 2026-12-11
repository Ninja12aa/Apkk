package A3;

import c3.g;
import c3.h;
import c3.k;
import c3.l;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f32a = new LinkedHashSet();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f33b;

    /* renamed from: c, reason: collision with root package name */
    public g f34c;

    /* renamed from: d, reason: collision with root package name */
    public h f35d;

    /* renamed from: e, reason: collision with root package name */
    public k f36e;

    /* renamed from: f, reason: collision with root package name */
    public l f37f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f38g;

    public b(c cVar) {
        this.f38g = cVar;
        this.f33b = cVar;
    }

    public final void a() {
        LinkedHashSet linkedHashSet = this.f32a;
        for (Object obj : linkedHashSet) {
            c cVar = this.f33b;
            cVar.getClass();
            c.c(obj);
            cVar.f40T.remove(obj);
        }
        linkedHashSet.clear();
    }
}
