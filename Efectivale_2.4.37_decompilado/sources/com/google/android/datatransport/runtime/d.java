package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.TransportRuntimeComponent;
import com.google.android.datatransport.runtime.backends.CreationContextFactory_Factory;
import com.google.android.datatransport.runtime.backends.MetadataBackendRegistry_Factory;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler_Factory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer_Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore_Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.SchemaManager_Factory;
import javax.inject.Provider;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d extends TransportRuntimeComponent {

    /* renamed from: b, reason: collision with root package name */
    private Provider f6791b;

    /* renamed from: e, reason: collision with root package name */
    private Provider f6792e;

    /* renamed from: f, reason: collision with root package name */
    private Provider f6793f;

    /* renamed from: g, reason: collision with root package name */
    private Provider f6794g;

    /* renamed from: h, reason: collision with root package name */
    private Provider f6795h;

    /* renamed from: i, reason: collision with root package name */
    private Provider f6796i;

    /* renamed from: j, reason: collision with root package name */
    private Provider f6797j;

    /* renamed from: k, reason: collision with root package name */
    private Provider f6798k;

    /* renamed from: l, reason: collision with root package name */
    private Provider f6799l;

    /* renamed from: m, reason: collision with root package name */
    private Provider f6800m;

    /* renamed from: n, reason: collision with root package name */
    private Provider f6801n;

    /* renamed from: o, reason: collision with root package name */
    private Provider f6802o;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class b implements TransportRuntimeComponent.Builder {

        /* renamed from: a, reason: collision with root package name */
        private Context f6803a;

        private b() {
        }

        @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent.Builder
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b setApplicationContext(Context context) {
            this.f6803a = (Context) e1.c.b(context);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent.Builder
        public TransportRuntimeComponent build() {
            e1.c.a(this.f6803a, Context.class);
            return new d(this.f6803a);
        }
    }

    public static TransportRuntimeComponent.Builder j() {
        return new b();
    }

    private void m(Context context) {
        this.f6791b = e1.a.a(h.a());
        Factory a7 = e1.b.a(context);
        this.f6792e = a7;
        CreationContextFactory_Factory create = CreationContextFactory_Factory.create(a7, j1.b.a(), j1.c.a());
        this.f6793f = create;
        this.f6794g = e1.a.a(MetadataBackendRegistry_Factory.create(this.f6792e, create));
        this.f6795h = SchemaManager_Factory.create(this.f6792e, com.google.android.datatransport.runtime.scheduling.persistence.e.a(), com.google.android.datatransport.runtime.scheduling.persistence.f.a());
        this.f6796i = e1.a.a(SQLiteEventStore_Factory.create(j1.b.a(), j1.c.a(), com.google.android.datatransport.runtime.scheduling.persistence.g.a(), this.f6795h));
        h1.e b7 = h1.e.b(j1.b.a());
        this.f6797j = b7;
        h1.g a8 = h1.g.a(this.f6792e, this.f6796i, b7, j1.c.a());
        this.f6798k = a8;
        Provider provider = this.f6791b;
        Provider provider2 = this.f6794g;
        Provider provider3 = this.f6796i;
        this.f6799l = DefaultScheduler_Factory.create(provider, provider2, a8, provider3, provider3);
        Provider provider4 = this.f6792e;
        Provider provider5 = this.f6794g;
        Provider provider6 = this.f6796i;
        this.f6800m = Uploader_Factory.create(provider4, provider5, provider6, this.f6798k, this.f6791b, provider6, j1.b.a());
        Provider provider7 = this.f6791b;
        Provider provider8 = this.f6796i;
        this.f6801n = WorkInitializer_Factory.create(provider7, provider8, this.f6798k, provider8);
        this.f6802o = e1.a.a(TransportRuntime_Factory.create(j1.b.a(), j1.c.a(), this.f6799l, this.f6800m, this.f6801n));
    }

    @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent
    EventStore b() {
        return (EventStore) this.f6796i.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent
    public o c() {
        return (o) this.f6802o.get();
    }

    private d(Context context) {
        m(context);
    }
}
