package s8;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes.dex */
public final class i implements q8.a {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f16065a = false;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f16066b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedBlockingQueue f16067c = new LinkedBlockingQueue();

    @Override // q8.a
    public final synchronized q8.b b(String str) {
        h hVar;
        hVar = (h) this.f16066b.get(str);
        if (hVar == null) {
            hVar = new h(str, this.f16067c, this.f16065a);
            this.f16066b.put(str, hVar);
        }
        return hVar;
    }
}
