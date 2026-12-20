package androidx.camera.core.impl;

import O.d0;
import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OptionsBundle.java */
/* JADX INFO: loaded from: classes.dex */
public class r implements Config {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final d0 f13784Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final r f13785R;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final TreeMap<Config.a<?>, Map<Config.OptionPriority, Object>> f13786P;

    static {
        d0 d0Var = new d0();
        f13784Q = d0Var;
        f13785R = new r(new TreeMap(d0Var));
    }

    public r(TreeMap<Config.a<?>, Map<Config.OptionPriority, Object>> treeMap) {
        this.f13786P = treeMap;
    }

    public static r V(Config config) {
        if (r.class.equals(config.getClass())) {
            return (r) config;
        }
        TreeMap treeMap = new TreeMap(f13784Q);
        for (Config.a<?> aVar : config.d()) {
            Set<Config.OptionPriority> setG = config.g(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (Config.OptionPriority optionPriority : setG) {
                arrayMap.put(optionPriority, config.c(aVar, optionPriority));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new r(treeMap);
    }

    @Override // androidx.camera.core.impl.Config
    public final <ValueT> ValueT a(Config.a<ValueT> aVar) {
        Map<Config.OptionPriority, Object> map = this.f13786P.get(aVar);
        if (map != null) {
            return (ValueT) map.get((Config.OptionPriority) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // androidx.camera.core.impl.Config
    public final boolean b(Config.a<?> aVar) {
        return this.f13786P.containsKey(aVar);
    }

    @Override // androidx.camera.core.impl.Config
    public final <ValueT> ValueT c(Config.a<ValueT> aVar, Config.OptionPriority optionPriority) {
        Map<Config.OptionPriority, Object> map = this.f13786P.get(aVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + aVar);
        }
        if (map.containsKey(optionPriority)) {
            return (ValueT) map.get(optionPriority);
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar + " with priority=" + optionPriority);
    }

    @Override // androidx.camera.core.impl.Config
    public final Set<Config.a<?>> d() {
        return Collections.unmodifiableSet(this.f13786P.keySet());
    }

    @Override // androidx.camera.core.impl.Config
    public final <ValueT> ValueT e(Config.a<ValueT> aVar, ValueT valuet) {
        Map<Config.OptionPriority, Object> map = this.f13786P.get(aVar);
        return map == null ? valuet : (ValueT) map.get((Config.OptionPriority) Collections.min(map.keySet()));
    }

    @Override // androidx.camera.core.impl.Config
    public final Config.OptionPriority f(Config.a<?> aVar) {
        Map<Config.OptionPriority, Object> map = this.f13786P.get(aVar);
        if (map != null) {
            return (Config.OptionPriority) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + aVar);
    }

    @Override // androidx.camera.core.impl.Config
    public final Set<Config.OptionPriority> g(Config.a<?> aVar) {
        Map<Config.OptionPriority, Object> map = this.f13786P.get(aVar);
        return map == null ? Collections.emptySet() : Collections.unmodifiableSet(map.keySet());
    }

    @Override // androidx.camera.core.impl.Config
    public final void h(D.e eVar) {
        for (Map.Entry<Config.a<?>, Map<Config.OptionPriority, Object>> entry : this.f13786P.tailMap(Config.a.a(Void.class, "camera2.captureRequest.option.")).entrySet()) {
            if (!entry.getKey().b().startsWith("camera2.captureRequest.option.")) {
                return;
            }
            Config.a<?> it = entry.getKey();
            Intrinsics.checkNotNullParameter(it, "it");
            D.f.a aVar = (D.f.a) eVar.f1122b;
            Config config = (Config) eVar.f1123c;
            aVar.f1126a.Y(it, config.f(it), config.a(it));
        }
    }
}
