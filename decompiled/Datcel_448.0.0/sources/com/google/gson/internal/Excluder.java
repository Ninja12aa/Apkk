package com.google.gson.internal;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Excluder implements com.google.gson.m, Cloneable {

    /* renamed from: c, reason: collision with root package name */
    public static final Excluder f11108c = new Excluder();

    /* renamed from: a, reason: collision with root package name */
    public final List f11109a;

    /* renamed from: b, reason: collision with root package name */
    public final List f11110b;

    public Excluder() {
        List list = Collections.EMPTY_LIST;
        this.f11109a = list;
        this.f11110b = list;
    }

    public static boolean b(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || (cls.getModifiers() & 8) != 0) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    public final void a(boolean z8) {
        Iterator it = (z8 ? this.f11109a : this.f11110b).iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    public final Object clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e9) {
            throw new AssertionError(e9);
        }
    }

    @Override // com.google.gson.m
    public final com.google.gson.l create(final com.google.gson.a aVar, final T5.a aVar2) {
        final boolean z8;
        final boolean z9;
        boolean b9 = b(aVar2.f());
        if (b9) {
            z8 = true;
        } else {
            a(true);
            z8 = false;
        }
        if (b9) {
            z9 = true;
        } else {
            a(false);
            z9 = false;
        }
        if (z8 || z9) {
            return new com.google.gson.l() { // from class: com.google.gson.internal.Excluder.1

                /* renamed from: a, reason: collision with root package name */
                public com.google.gson.l f11111a;

                @Override // com.google.gson.l
                public final Object b(U5.b bVar) {
                    if (z9) {
                        bVar.D();
                        return null;
                    }
                    com.google.gson.l lVar = this.f11111a;
                    if (lVar == null) {
                        lVar = aVar.d(Excluder.this, aVar2);
                        this.f11111a = lVar;
                    }
                    return lVar.b(bVar);
                }

                @Override // com.google.gson.l
                public final void c(U5.c cVar, Object obj) {
                    if (z8) {
                        cVar.i();
                        return;
                    }
                    com.google.gson.l lVar = this.f11111a;
                    if (lVar == null) {
                        lVar = aVar.d(Excluder.this, aVar2);
                        this.f11111a = lVar;
                    }
                    lVar.c(cVar, obj);
                }
            };
        }
        return null;
    }
}
