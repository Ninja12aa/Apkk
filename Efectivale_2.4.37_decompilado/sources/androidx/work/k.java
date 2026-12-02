package androidx.work;

import androidx.work.q;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class k extends q {
    k(a aVar) {
        super(aVar.f5352b, aVar.f5353c, aVar.f5354d);
    }

    public static k d(Class cls) {
        return (k) new a(cls).b();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends q.a {
        public a(Class cls) {
            super(cls);
            this.f5353c.f5173d = OverwritingInputMerger.class.getName();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.q.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public k c() {
            if (this.f5351a && this.f5353c.f5179j.h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new k(this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.q.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public a d() {
            return this;
        }
    }
}
