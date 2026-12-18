package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
