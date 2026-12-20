package androidx.camera.core.impl;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface Config {

    public enum OptionPriority {
        ALWAYS_OVERRIDE,
        HIGH_PRIORITY_REQUIRED,
        REQUIRED,
        OPTIONAL
    }

    public static abstract class a<T> {
        public static d a(Class cls, String str) {
            return new d(str, cls, null);
        }

        public abstract String b();

        public abstract Object c();

        public abstract Class<T> d();
    }

    static r I(Config config, Config config2) {
        if (config == null && config2 == null) {
            return r.f13785R;
        }
        q qVarX = config2 != null ? q.X(config2) : q.W();
        if (config != null) {
            Iterator<a<?>> it = config.d().iterator();
            while (it.hasNext()) {
                T(qVarX, config2, config, it.next());
            }
        }
        return r.V(qVarX);
    }

    static void T(q qVar, Config config, Config config2, a<?> aVar) {
        if (!Objects.equals(aVar, o.f13781w)) {
            qVar.Y(aVar, config2.f(aVar), config2.a(aVar));
            return;
        }
        Z.c cVarA = (Z.c) config2.e(aVar, null);
        Z.c cVar = (Z.c) config.e(aVar, null);
        OptionPriority optionPriorityF = config2.f(aVar);
        if (cVarA == null) {
            cVarA = cVar;
        } else if (cVar != null) {
            Z.c.a aVarB = Z.c.a.b(cVar);
            Z.a aVar2 = cVarA.f10138a;
            if (aVar2 != null) {
                aVarB.f10141a = aVar2;
            }
            Z.d dVar = cVarA.f10139b;
            if (dVar != null) {
                aVarB.f10142b = dVar;
            }
            int i10 = cVarA.f10140c;
            if (i10 != 0) {
                aVarB.f10143c = i10;
            }
            cVarA = aVarB.a();
        }
        qVar.Y(aVar, optionPriorityF, cVarA);
    }

    <ValueT> ValueT a(a<ValueT> aVar);

    boolean b(a<?> aVar);

    <ValueT> ValueT c(a<ValueT> aVar, OptionPriority optionPriority);

    Set<a<?>> d();

    <ValueT> ValueT e(a<ValueT> aVar, ValueT valuet);

    OptionPriority f(a<?> aVar);

    Set<OptionPriority> g(a<?> aVar);

    void h(D.e eVar);
}
