package com.bumptech.glide.load.engine;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f6249a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final f f6250b = new b();

    /* renamed from: c, reason: collision with root package name */
    public static final f f6251c = new c();

    /* renamed from: d, reason: collision with root package name */
    public static final f f6252d = new d();

    /* renamed from: e, reason: collision with root package name */
    public static final f f6253e = new e();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends f {
        a() {
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean c(com.bumptech.glide.load.a aVar) {
            if (aVar == com.bumptech.glide.load.a.REMOTE) {
                return true;
            }
            return false;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean d(boolean z6, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.c cVar) {
            if (aVar != com.bumptech.glide.load.a.RESOURCE_DISK_CACHE && aVar != com.bumptech.glide.load.a.MEMORY_CACHE) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends f {
        b() {
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean c(com.bumptech.glide.load.a aVar) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean d(boolean z6, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.c cVar) {
            return false;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c extends f {
        c() {
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean c(com.bumptech.glide.load.a aVar) {
            if (aVar != com.bumptech.glide.load.a.DATA_DISK_CACHE && aVar != com.bumptech.glide.load.a.MEMORY_CACHE) {
                return true;
            }
            return false;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean d(boolean z6, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.c cVar) {
            return false;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class d extends f {
        d() {
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean c(com.bumptech.glide.load.a aVar) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean d(boolean z6, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.c cVar) {
            if (aVar != com.bumptech.glide.load.a.RESOURCE_DISK_CACHE && aVar != com.bumptech.glide.load.a.MEMORY_CACHE) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class e extends f {
        e() {
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean c(com.bumptech.glide.load.a aVar) {
            if (aVar == com.bumptech.glide.load.a.REMOTE) {
                return true;
            }
            return false;
        }

        @Override // com.bumptech.glide.load.engine.f
        public boolean d(boolean z6, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.c cVar) {
            if (((z6 && aVar == com.bumptech.glide.load.a.DATA_DISK_CACHE) || aVar == com.bumptech.glide.load.a.LOCAL) && cVar == com.bumptech.glide.load.c.TRANSFORMED) {
                return true;
            }
            return false;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(com.bumptech.glide.load.a aVar);

    public abstract boolean d(boolean z6, com.bumptech.glide.load.a aVar, com.bumptech.glide.load.c cVar);
}
