package com.google.firebase.platforminfo;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.n;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements UserAgentPublisher {

    /* renamed from: a, reason: collision with root package name */
    private final String f11150a;

    /* renamed from: b, reason: collision with root package name */
    private final c f11151b;

    b(Set set, c cVar) {
        this.f11150a = d(set);
        this.f11151b = cVar;
    }

    public static /* synthetic */ UserAgentPublisher b(ComponentContainer componentContainer) {
        return new b(componentContainer.d(d.class), c.a());
    }

    public static com.google.firebase.components.d c() {
        return com.google.firebase.components.d.c(UserAgentPublisher.class).b(n.l(d.class)).f(new ComponentFactory() { // from class: h4.a
            @Override // com.google.firebase.components.ComponentFactory
            public final Object a(ComponentContainer componentContainer) {
                return com.google.firebase.platforminfo.b.b(componentContainer);
            }
        }).d();
    }

    private static String d(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            sb.append(dVar.b());
            sb.append('/');
            sb.append(dVar.c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // com.google.firebase.platforminfo.UserAgentPublisher
    public String a() {
        if (this.f11151b.b().isEmpty()) {
            return this.f11150a;
        }
        return this.f11150a + ' ' + d(this.f11151b.b());
    }
}
