package dagger.android;

import dagger.android.AndroidInjector;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements AndroidInjector {

    /* renamed from: a, reason: collision with root package name */
    private final Map f11630a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends RuntimeException {
        a(String str, ClassCastException classCastException) {
            super(str, classCastException);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Inject
    public e(Map<Class<?>, Provider<AndroidInjector.Factory<?>>> map, Map<String, Provider<AndroidInjector.Factory<?>>> map2) {
        this.f11630a = d(map, map2);
    }

    private String b(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            if (this.f11630a.containsKey(cls.getCanonicalName())) {
                arrayList.add(cls.getCanonicalName());
            }
        }
        if (arrayList.isEmpty()) {
            return String.format("No injector factory bound for Class<%s>", obj.getClass().getCanonicalName());
        }
        return String.format("No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?", obj.getClass().getCanonicalName(), arrayList);
    }

    private static Map d(Map map, Map map2) {
        if (map.isEmpty()) {
            return map2;
        }
        LinkedHashMap b7 = dagger.internal.a.b(map.size() + map2.size());
        b7.putAll(map2);
        for (Map.Entry entry : map.entrySet()) {
            b7.put(((Class) entry.getKey()).getName(), entry.getValue());
        }
        return DesugarCollections.unmodifiableMap(b7);
    }

    @Override // dagger.android.AndroidInjector
    public void a(Object obj) {
        if (c(obj)) {
        } else {
            throw new IllegalArgumentException(b(obj));
        }
    }

    public boolean c(Object obj) {
        Provider provider = (Provider) this.f11630a.get(obj.getClass().getName());
        if (provider == null) {
            return false;
        }
        AndroidInjector.Factory factory = (AndroidInjector.Factory) provider.get();
        try {
            ((AndroidInjector) dagger.internal.c.d(factory.a(obj), "%s.create(I) should not return null.", factory.getClass())).a(obj);
            return true;
        } catch (ClassCastException e6) {
            throw new a(String.format("%s does not implement AndroidInjector.Factory<%s>", factory.getClass().getCanonicalName(), obj.getClass().getCanonicalName()), e6);
        }
    }
}
