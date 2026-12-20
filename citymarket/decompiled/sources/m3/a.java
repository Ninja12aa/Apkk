package m3;

import java.util.Iterator;
import u3.g0;

/* loaded from: classes.dex */
public class a implements l3.h {

    /* renamed from: a, reason: collision with root package name */
    private final l3.g f30982a;

    public a(l3.g gVar) {
        this.f30982a = gVar;
    }

    @Override // l3.h
    public void a() {
        Iterator it = this.f30982a.a().iterator();
        while (it.hasNext()) {
            g0.f34456a.getDefinition().C(new e3.d((t3.b) it.next()));
        }
    }
}
