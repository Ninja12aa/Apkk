package androidx.camera.core.impl;

import java.util.Set;

/* JADX INFO: compiled from: ReadableConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface t extends Config {
    @Override // androidx.camera.core.impl.Config
    default <ValueT> ValueT a(Config.a<ValueT> aVar) {
        return (ValueT) l().a(aVar);
    }

    @Override // androidx.camera.core.impl.Config
    default boolean b(Config.a<?> aVar) {
        return l().b(aVar);
    }

    @Override // androidx.camera.core.impl.Config
    default <ValueT> ValueT c(Config.a<ValueT> aVar, Config.OptionPriority optionPriority) {
        return (ValueT) l().c(aVar, optionPriority);
    }

    @Override // androidx.camera.core.impl.Config
    default Set<Config.a<?>> d() {
        return l().d();
    }

    @Override // androidx.camera.core.impl.Config
    default <ValueT> ValueT e(Config.a<ValueT> aVar, ValueT valuet) {
        return (ValueT) l().e(aVar, valuet);
    }

    @Override // androidx.camera.core.impl.Config
    default Config.OptionPriority f(Config.a<?> aVar) {
        return l().f(aVar);
    }

    @Override // androidx.camera.core.impl.Config
    default Set<Config.OptionPriority> g(Config.a<?> aVar) {
        return l().g(aVar);
    }

    @Override // androidx.camera.core.impl.Config
    default void h(D.e eVar) {
        l().h(eVar);
    }

    Config l();
}
