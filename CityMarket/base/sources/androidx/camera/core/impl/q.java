package androidx.camera.core.impl;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: MutableOptionsBundle.java */
/* JADX INFO: loaded from: classes.dex */
public final class q extends r implements p {

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final Config.OptionPriority f13783S = Config.OptionPriority.OPTIONAL;

    private q(TreeMap<Config.a<?>, Map<Config.OptionPriority, Object>> treeMap) {
        super(treeMap);
    }

    public static q W() {
        return new q(new TreeMap(r.f13784Q));
    }

    public static q X(Config config) {
        TreeMap treeMap = new TreeMap(r.f13784Q);
        for (Config.a<?> aVar : config.d()) {
            Set<Config.OptionPriority> setG = config.g(aVar);
            ArrayMap arrayMap = new ArrayMap();
            for (Config.OptionPriority optionPriority : setG) {
                arrayMap.put(optionPriority, config.c(aVar, optionPriority));
            }
            treeMap.put(aVar, arrayMap);
        }
        return new q(treeMap);
    }

    public final <ValueT> void Y(Config.a<ValueT> aVar, Config.OptionPriority optionPriority, ValueT valuet) {
        Config.OptionPriority optionPriority2;
        TreeMap<Config.a<?>, Map<Config.OptionPriority, Object>> treeMap = this.f13786P;
        Map<Config.OptionPriority, Object> map = treeMap.get(aVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put((Config.a<?>) aVar, arrayMap);
            arrayMap.put(optionPriority, valuet);
            return;
        }
        Config.OptionPriority optionPriority3 = (Config.OptionPriority) Collections.min(map.keySet());
        if (Objects.equals(map.get(optionPriority3), valuet) || optionPriority3 != (optionPriority2 = Config.OptionPriority.REQUIRED) || optionPriority != optionPriority2) {
            map.put(optionPriority, valuet);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + aVar.b() + ", existing value (" + optionPriority3 + ")=" + map.get(optionPriority3) + ", conflicting (" + optionPriority + ")=" + valuet);
    }

    public final void Z(d dVar) {
        this.f13786P.remove(dVar);
    }

    @Override // androidx.camera.core.impl.p
    public final <ValueT> void s(Config.a<ValueT> aVar, ValueT valuet) {
        Y(aVar, f13783S, valuet);
    }
}
