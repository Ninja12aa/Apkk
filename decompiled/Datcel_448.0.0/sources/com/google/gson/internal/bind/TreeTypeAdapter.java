package com.google.gson.internal.bind;

import com.dexterous.flutterlocalnotifications.models.ScheduleMode;
import com.google.gson.l;
import com.google.gson.m;

/* loaded from: classes.dex */
public final class TreeTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.gson.d f11148a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.gson.a f11149b;

    /* renamed from: c, reason: collision with root package name */
    public final T5.a f11150c;

    /* renamed from: d, reason: collision with root package name */
    public final m f11151d;

    /* renamed from: e, reason: collision with root package name */
    public final Y7.b f11152e = new Y7.b(12);

    /* renamed from: f, reason: collision with root package name */
    public final boolean f11153f;

    /* renamed from: g, reason: collision with root package name */
    public volatile l f11154g;

    public static final class SingleTypeFactory implements m {

        /* renamed from: a, reason: collision with root package name */
        public final T5.a f11155a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f11156b;

        /* renamed from: c, reason: collision with root package name */
        public final com.google.gson.d f11157c;

        public SingleTypeFactory(ScheduleMode.Deserializer deserializer, T5.a aVar, boolean z8) {
            this.f11157c = deserializer;
            this.f11155a = aVar;
            this.f11156b = z8;
        }

        @Override // com.google.gson.m
        public final l create(com.google.gson.a aVar, T5.a aVar2) {
            T5.a aVar3 = this.f11155a;
            if (aVar3 == null) {
                aVar2.f();
                throw null;
            }
            if (aVar3.equals(aVar2) || (this.f11156b && aVar3.g() == aVar2.f())) {
                return new TreeTypeAdapter(this.f11157c, aVar, aVar2, this, true);
            }
            return null;
        }
    }

    public TreeTypeAdapter(com.google.gson.d dVar, com.google.gson.a aVar, T5.a aVar2, m mVar, boolean z8) {
        this.f11148a = dVar;
        this.f11149b = aVar;
        this.f11150c = aVar2;
        this.f11151d = mVar;
        this.f11153f = z8;
    }

    public static m e(T5.a aVar, ScheduleMode.Deserializer deserializer) {
        return new SingleTypeFactory(deserializer, aVar, aVar.g() == aVar.f());
    }

    @Override // com.google.gson.l
    public final Object b(U5.b bVar) {
        com.google.gson.d dVar = this.f11148a;
        if (dVar == null) {
            l lVar = this.f11154g;
            if (lVar == null) {
                lVar = this.f11149b.d(this.f11151d, this.f11150c);
                this.f11154g = lVar;
            }
            return lVar.b(bVar);
        }
        com.google.gson.e h9 = com.google.gson.internal.d.h(bVar);
        if (this.f11153f) {
            h9.getClass();
            if (h9 instanceof com.google.gson.g) {
                return null;
            }
        }
        return dVar.deserialize(h9, this.f11150c.g(), this.f11152e);
    }

    @Override // com.google.gson.l
    public final void c(U5.c cVar, Object obj) {
        l lVar = this.f11154g;
        if (lVar == null) {
            lVar = this.f11149b.d(this.f11151d, this.f11150c);
            this.f11154g = lVar;
        }
        lVar.c(cVar, obj);
    }

    @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
    public final l d() {
        l lVar = this.f11154g;
        if (lVar != null) {
            return lVar;
        }
        l d4 = this.f11149b.d(this.f11151d, this.f11150c);
        this.f11154g = d4;
        return d4;
    }
}
