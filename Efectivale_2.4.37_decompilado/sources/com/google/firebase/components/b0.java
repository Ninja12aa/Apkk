package com.google.firebase.components;

import com.google.firebase.events.Publisher;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b0 extends com.google.firebase.components.a {

    /* renamed from: a, reason: collision with root package name */
    private final Set f10295a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f10296b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f10297c;

    /* renamed from: d, reason: collision with root package name */
    private final Set f10298d;

    /* renamed from: e, reason: collision with root package name */
    private final Set f10299e;

    /* renamed from: f, reason: collision with root package name */
    private final Set f10300f;

    /* renamed from: g, reason: collision with root package name */
    private final ComponentContainer f10301g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class a implements Publisher {

        /* renamed from: a, reason: collision with root package name */
        private final Set f10302a;

        /* renamed from: b, reason: collision with root package name */
        private final Publisher f10303b;

        public a(Set set, Publisher publisher) {
            this.f10302a = set;
            this.f10303b = publisher;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b0(d dVar, ComponentContainer componentContainer) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (n nVar : dVar.e()) {
            if (nVar.e()) {
                if (nVar.g()) {
                    hashSet4.add(nVar.c());
                } else {
                    hashSet.add(nVar.c());
                }
            } else if (nVar.d()) {
                hashSet3.add(nVar.c());
            } else if (nVar.g()) {
                hashSet5.add(nVar.c());
            } else {
                hashSet2.add(nVar.c());
            }
        }
        if (!dVar.i().isEmpty()) {
            hashSet.add(Publisher.class);
        }
        this.f10295a = DesugarCollections.unmodifiableSet(hashSet);
        this.f10296b = DesugarCollections.unmodifiableSet(hashSet2);
        this.f10297c = DesugarCollections.unmodifiableSet(hashSet3);
        this.f10298d = DesugarCollections.unmodifiableSet(hashSet4);
        this.f10299e = DesugarCollections.unmodifiableSet(hashSet5);
        this.f10300f = dVar.i();
        this.f10301g = componentContainer;
    }

    @Override // com.google.firebase.components.a, com.google.firebase.components.ComponentContainer
    public Object a(Class cls) {
        if (this.f10295a.contains(cls)) {
            Object a7 = this.f10301g.a(cls);
            if (!cls.equals(Publisher.class)) {
                return a7;
            }
            return new a(this.f10300f, (Publisher) a7);
        }
        throw new p(String.format("Attempting to request an undeclared dependency %s.", cls));
    }

    @Override // com.google.firebase.components.ComponentContainer
    public Provider b(Class cls) {
        if (this.f10296b.contains(cls)) {
            return this.f10301g.b(cls);
        }
        throw new p(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // com.google.firebase.components.ComponentContainer
    public Provider c(Class cls) {
        if (this.f10299e.contains(cls)) {
            return this.f10301g.c(cls);
        }
        throw new p(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }

    @Override // com.google.firebase.components.a, com.google.firebase.components.ComponentContainer
    public Set d(Class cls) {
        if (this.f10298d.contains(cls)) {
            return this.f10301g.d(cls);
        }
        throw new p(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }

    @Override // com.google.firebase.components.ComponentContainer
    public Deferred e(Class cls) {
        if (this.f10297c.contains(cls)) {
            return this.f10301g.e(cls);
        }
        throw new p(String.format("Attempting to request an undeclared dependency Deferred<%s>.", cls));
    }
}
