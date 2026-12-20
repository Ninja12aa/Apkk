package p069e5;

import Z4.b;

/* JADX INFO: compiled from: EventStoreModule_StoreConfigFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class i implements b<e> {

    /* JADX INFO: compiled from: EventStoreModule_StoreConfigFactory.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f26706a = new i();

        private a() {
        }
    }

    @Override // Yc.a
    public final Object get() {
        p069e5.a aVar = e.f26702a;
        if (aVar != null) {
            return aVar;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
