package p261q7;

import N7.a;
import java.util.Set;

/* JADX INFO: compiled from: ComponentContainer.java */
/* JADX INFO: loaded from: classes.dex */
public interface b {
    <T> N7.b<T> a(s<T> sVar);

    default <T> N7.b<T> b(Class<T> cls) {
        return a(s.a(cls));
    }

    <T> a<T> c(s<T> sVar);

    <T> N7.b<Set<T>> d(s<T> sVar);

    default <T> Set<T> e(s<T> sVar) {
        return d(sVar).get();
    }

    default <T> T f(s<T> sVar) {
        N7.b<T> bVarA = a(sVar);
        if (bVarA == null) {
            return null;
        }
        return bVarA.get();
    }

    default <T> T get(Class<T> cls) {
        return (T) f(s.a(cls));
    }
}
