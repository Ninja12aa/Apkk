package androidx.lifecycle;

import a.AbstractC0345a;
import o0.C1021b;

/* loaded from: classes.dex */
public interface X {
    default V a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default V b(Class cls, C1021b c1021b) {
        return a(cls);
    }

    default V c(kotlin.jvm.internal.e eVar, C1021b c1021b) {
        return b(AbstractC0345a.h(eVar), c1021b);
    }
}
