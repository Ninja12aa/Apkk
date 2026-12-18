package k4;

import com.google.gson.InstanceCreator;
import com.google.gson.internal.ObjectConstructor;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final Map f13225a;

    /* renamed from: b, reason: collision with root package name */
    private final n4.b f13226b = n4.b.a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class a implements ObjectConstructor {
        a() {
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public Object a() {
            return new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class b implements ObjectConstructor {
        b() {
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public Object a() {
            return new TreeMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: k4.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0144c implements ObjectConstructor {
        C0144c() {
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public Object a() {
            return new LinkedHashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class d implements ObjectConstructor {
        d() {
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public Object a() {
            return new k4.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class e implements ObjectConstructor {

        /* renamed from: a, reason: collision with root package name */
        private final k4.l f13231a = k4.l.b();

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f13232b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Type f13233c;

        e(Class cls, Type type) {
            this.f13232b = cls;
            this.f13233c = type;
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public Object a() {
            try {
                return this.f13231a.c(this.f13232b);
            } catch (Exception e6) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.f13233c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e6);
            }
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    class f implements ObjectConstructor {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InstanceCreator f13235a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Type f13236b;

        f(InstanceCreator instanceCreator, Type type) {
            this.f13235a = instanceCreator;
            this.f13236b = type;
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public Object a() {
            return this.f13235a.a(this.f13236b);
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    class g implements ObjectConstructor {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InstanceCreator f13238a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Type f13239b;

        g(InstanceCreator instanceCreator, Type type) {
            this.f13238a = instanceCreator;
            this.f13239b = type;
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public Object a() {
            return this.f13238a.a(this.f13239b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class h implements ObjectConstructor {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Constructor f13241a;

        h(Constructor constructor) {
            this.f13241a = constructor;
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public Object a() {
            try {
                return this.f13241a.newInstance(null);
            } catch (IllegalAccessException e6) {
                throw new AssertionError(e6);
            } catch (InstantiationException e7) {
                throw new RuntimeException("Failed to invoke " + this.f13241a + " with no args", e7);
            } catch (InvocationTargetException e8) {
                throw new RuntimeException("Failed to invoke " + this.f13241a + " with no args", e8.getTargetException());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class i implements ObjectConstructor {
        i() {
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public Object a() {
            return new TreeSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class j implements ObjectConstructor {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f13244a;

        j(Type type) {
            this.f13244a = type;
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public Object a() {
            Type type = this.f13244a;
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new j4.g("Invalid EnumSet type: " + this.f13244a.toString());
            }
            throw new j4.g("Invalid EnumSet type: " + this.f13244a.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class k implements ObjectConstructor {
        k() {
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public Object a() {
            return new LinkedHashSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class l implements ObjectConstructor {
        l() {
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public Object a() {
            return new ArrayDeque();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class m implements ObjectConstructor {
        m() {
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public Object a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class n implements ObjectConstructor {
        n() {
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public Object a() {
            return new ConcurrentSkipListMap();
        }
    }

    public c(Map map) {
        this.f13225a = map;
    }

    private ObjectConstructor b(Class cls) {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!declaredConstructor.isAccessible()) {
                this.f13226b.b(declaredConstructor);
            }
            return new h(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private ObjectConstructor c(Type type, Class cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new i();
            }
            if (EnumSet.class.isAssignableFrom(cls)) {
                return new j(type);
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new k();
            }
            if (Queue.class.isAssignableFrom(cls)) {
                return new l();
            }
            return new m();
        }
        if (Map.class.isAssignableFrom(cls)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
                return new n();
            }
            if (ConcurrentMap.class.isAssignableFrom(cls)) {
                return new a();
            }
            if (SortedMap.class.isAssignableFrom(cls)) {
                return new b();
            }
            if ((type instanceof ParameterizedType) && !String.class.isAssignableFrom(p4.a.b(((ParameterizedType) type).getActualTypeArguments()[0]).c())) {
                return new C0144c();
            }
            return new d();
        }
        return null;
    }

    private ObjectConstructor d(Type type, Class cls) {
        return new e(cls, type);
    }

    public ObjectConstructor a(p4.a aVar) {
        Type d6 = aVar.d();
        Class c7 = aVar.c();
        InstanceCreator instanceCreator = (InstanceCreator) this.f13225a.get(d6);
        if (instanceCreator != null) {
            return new f(instanceCreator, d6);
        }
        InstanceCreator instanceCreator2 = (InstanceCreator) this.f13225a.get(c7);
        if (instanceCreator2 != null) {
            return new g(instanceCreator2, d6);
        }
        ObjectConstructor b7 = b(c7);
        if (b7 != null) {
            return b7;
        }
        ObjectConstructor c8 = c(d6, c7);
        if (c8 != null) {
            return c8;
        }
        return d(d6, c7);
    }

    public String toString() {
        return this.f13225a.toString();
    }
}
