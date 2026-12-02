package com.google.firebase.components;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final String f10305a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f10306b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f10307c;

    /* renamed from: d, reason: collision with root package name */
    private final int f10308d;

    /* renamed from: e, reason: collision with root package name */
    private final int f10309e;

    /* renamed from: f, reason: collision with root package name */
    private final ComponentFactory f10310f;

    /* renamed from: g, reason: collision with root package name */
    private final Set f10311g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private String f10312a;

        /* renamed from: b, reason: collision with root package name */
        private final Set f10313b;

        /* renamed from: c, reason: collision with root package name */
        private final Set f10314c;

        /* renamed from: d, reason: collision with root package name */
        private int f10315d;

        /* renamed from: e, reason: collision with root package name */
        private int f10316e;

        /* renamed from: f, reason: collision with root package name */
        private ComponentFactory f10317f;

        /* renamed from: g, reason: collision with root package name */
        private Set f10318g;

        /* JADX INFO: Access modifiers changed from: private */
        public b g() {
            this.f10316e = 1;
            return this;
        }

        private b h(int i6) {
            boolean z6;
            if (this.f10315d == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            a0.d(z6, "Instantiation type has already been set.");
            this.f10315d = i6;
            return this;
        }

        private void i(Class cls) {
            a0.a(!this.f10313b.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b b(n nVar) {
            a0.c(nVar, "Null dependency");
            i(nVar.c());
            this.f10314c.add(nVar);
            return this;
        }

        public b c() {
            return h(1);
        }

        public d d() {
            boolean z6;
            if (this.f10317f != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            a0.d(z6, "Missing required property: factory.");
            return new d(this.f10312a, new HashSet(this.f10313b), new HashSet(this.f10314c), this.f10315d, this.f10316e, this.f10317f, this.f10318g);
        }

        public b e() {
            return h(2);
        }

        public b f(ComponentFactory componentFactory) {
            this.f10317f = (ComponentFactory) a0.c(componentFactory, "Null factory");
            return this;
        }

        private b(Class cls, Class... clsArr) {
            this.f10312a = null;
            HashSet hashSet = new HashSet();
            this.f10313b = hashSet;
            this.f10314c = new HashSet();
            this.f10315d = 0;
            this.f10316e = 0;
            this.f10318g = new HashSet();
            a0.c(cls, "Null interface");
            hashSet.add(cls);
            for (Class cls2 : clsArr) {
                a0.c(cls2, "Null interface");
            }
            Collections.addAll(this.f10313b, clsArr);
        }
    }

    public static b c(Class cls) {
        return new b(cls, new Class[0]);
    }

    public static b d(Class cls, Class... clsArr) {
        return new b(cls, clsArr);
    }

    public static d j(final Object obj, Class cls) {
        return k(cls).f(new ComponentFactory() { // from class: com.google.firebase.components.b
            @Override // com.google.firebase.components.ComponentFactory
            public final Object a(ComponentContainer componentContainer) {
                return d.b(obj, componentContainer);
            }
        }).d();
    }

    public static b k(Class cls) {
        return c(cls).g();
    }

    public static d o(final Object obj, Class cls, Class... clsArr) {
        return d(cls, clsArr).f(new ComponentFactory() { // from class: com.google.firebase.components.c
            @Override // com.google.firebase.components.ComponentFactory
            public final Object a(ComponentContainer componentContainer) {
                return d.a(obj, componentContainer);
            }
        }).d();
    }

    public Set e() {
        return this.f10307c;
    }

    public ComponentFactory f() {
        return this.f10310f;
    }

    public String g() {
        return this.f10305a;
    }

    public Set h() {
        return this.f10306b;
    }

    public Set i() {
        return this.f10311g;
    }

    public boolean l() {
        if (this.f10308d == 1) {
            return true;
        }
        return false;
    }

    public boolean m() {
        if (this.f10308d == 2) {
            return true;
        }
        return false;
    }

    public boolean n() {
        if (this.f10309e == 0) {
            return true;
        }
        return false;
    }

    public d p(ComponentFactory componentFactory) {
        return new d(this.f10305a, this.f10306b, this.f10307c, this.f10308d, this.f10309e, componentFactory, this.f10311g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f10306b.toArray()) + ">{" + this.f10308d + ", type=" + this.f10309e + ", deps=" + Arrays.toString(this.f10307c.toArray()) + "}";
    }

    private d(String str, Set set, Set set2, int i6, int i7, ComponentFactory componentFactory, Set set3) {
        this.f10305a = str;
        this.f10306b = DesugarCollections.unmodifiableSet(set);
        this.f10307c = DesugarCollections.unmodifiableSet(set2);
        this.f10308d = i6;
        this.f10309e = i7;
        this.f10310f = componentFactory;
        this.f10311g = DesugarCollections.unmodifiableSet(set3);
    }

    public static /* synthetic */ Object a(Object obj, ComponentContainer componentContainer) {
        return obj;
    }

    public static /* synthetic */ Object b(Object obj, ComponentContainer componentContainer) {
        return obj;
    }
}
