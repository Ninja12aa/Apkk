package com.google.firebase.installations;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class g extends k3.h {

    /* renamed from: b, reason: collision with root package name */
    private final a f10937b;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public enum a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public g(a aVar) {
        this.f10937b = aVar;
    }

    public g(String str, a aVar) {
        super(str);
        this.f10937b = aVar;
    }
}
