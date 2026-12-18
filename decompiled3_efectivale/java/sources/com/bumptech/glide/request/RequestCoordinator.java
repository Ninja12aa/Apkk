package com.bumptech.glide.request;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface RequestCoordinator {

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);


        /* renamed from: b, reason: collision with root package name */
        private final boolean f6696b;

        a(boolean z6) {
            this.f6696b = z6;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean b() {
            return this.f6696b;
        }
    }

    void a(Request request);

    boolean b();

    boolean c(Request request);

    boolean f(Request request);

    RequestCoordinator getRoot();

    void h(Request request);

    boolean k(Request request);
}
