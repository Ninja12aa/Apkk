package com.google.android.gms.common;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class v extends w {

    /* renamed from: f, reason: collision with root package name */
    private final Callable f7579f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ v(Callable callable, p1.h hVar) {
        super();
        this.f7579f = callable;
    }

    @Override // com.google.android.gms.common.w
    final String a() {
        try {
            return (String) this.f7579f.call();
        } catch (Exception e6) {
            throw new RuntimeException(e6);
        }
    }
}
