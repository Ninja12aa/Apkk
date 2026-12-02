package com.google.firebase.installations;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g extends k3.h {

    /* renamed from: b, reason: collision with root package name */
    private final a f10937b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
