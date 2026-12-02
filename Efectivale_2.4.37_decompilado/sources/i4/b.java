package i4;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRegistrarProcessor;
import com.google.firebase.components.d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements ComponentRegistrarProcessor {
    public static /* synthetic */ Object b(String str, d dVar, ComponentContainer componentContainer) {
        try {
            c.b(str);
            return dVar.f().a(componentContainer);
        } finally {
            c.a();
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrarProcessor
    public List a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final d dVar : componentRegistrar.getComponents()) {
            final String g6 = dVar.g();
            if (g6 != null) {
                dVar = dVar.p(new ComponentFactory() { // from class: i4.a
                    @Override // com.google.firebase.components.ComponentFactory
                    public final Object a(ComponentContainer componentContainer) {
                        return b.b(g6, dVar, componentContainer);
                    }
                });
            }
            arrayList.add(dVar);
        }
        return arrayList;
    }
}
