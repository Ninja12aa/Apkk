package com.google.firebase.encoders;

import j$.util.DesugarCollections;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final String f10890a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f10891b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.google.firebase.encoders.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0120b {

        /* renamed from: a, reason: collision with root package name */
        private final String f10892a;

        /* renamed from: b, reason: collision with root package name */
        private Map f10893b = null;

        C0120b(String str) {
            this.f10892a = str;
        }

        public b a() {
            Map unmodifiableMap;
            String str = this.f10892a;
            if (this.f10893b == null) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(new HashMap(this.f10893b));
            }
            return new b(str, unmodifiableMap);
        }

        public C0120b b(Annotation annotation) {
            if (this.f10893b == null) {
                this.f10893b = new HashMap();
            }
            this.f10893b.put(annotation.annotationType(), annotation);
            return this;
        }
    }

    public static C0120b a(String str) {
        return new C0120b(str);
    }

    public static b d(String str) {
        return new b(str, Collections.EMPTY_MAP);
    }

    public String b() {
        return this.f10890a;
    }

    public Annotation c(Class cls) {
        return (Annotation) this.f10891b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f10890a.equals(bVar.f10890a) && this.f10891b.equals(bVar.f10891b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f10890a.hashCode() * 31) + this.f10891b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f10890a + ", properties=" + this.f10891b.values() + "}";
    }

    private b(String str, Map map) {
        this.f10890a = str;
        this.f10891b = map;
    }
}
