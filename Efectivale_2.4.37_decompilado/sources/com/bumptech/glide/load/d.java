package com.bumptech.glide.load;

import java.io.IOException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d extends IOException {

    /* renamed from: b, reason: collision with root package name */
    private final int f6006b;

    public d(int i6) {
        this("Http request failed", i6);
    }

    public d(String str, int i6) {
        this(str, i6, null);
    }

    public d(String str, int i6, Throwable th) {
        super(str + ", status code: " + i6, th);
        this.f6006b = i6;
    }
}
