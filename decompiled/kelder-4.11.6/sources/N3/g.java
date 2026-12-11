package N3;

import B.AbstractC0020i;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements ComponentFactory {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ g f2765a = new g();

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        Set of = componentContainer.setOf(c.class);
        d dVar = new d();
        new HashMap();
        new HashMap();
        Iterator it = of.iterator();
        if (it.hasNext()) {
            throw AbstractC0020i.h(it);
        }
        return dVar;
    }
}
