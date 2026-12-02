package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class l {

    /* renamed from: a, reason: collision with root package name */
    private final Map f6328a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f6329b = new HashMap();

    private Map b(boolean z6) {
        if (z6) {
            return this.f6329b;
        }
        return this.f6328a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h a(Key key, boolean z6) {
        return (h) b(z6).get(key);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(Key key, h hVar) {
        b(hVar.p()).put(key, hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Key key, h hVar) {
        Map b7 = b(hVar.p());
        if (hVar.equals(b7.get(key))) {
            b7.remove(key);
        }
    }
}
