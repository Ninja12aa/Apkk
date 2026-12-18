package com.bumptech.glide.load;

import java.io.IOException;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
