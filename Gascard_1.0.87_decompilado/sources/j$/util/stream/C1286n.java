package j$.util.stream;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* renamed from: j$.util.stream.n, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1286n implements Consumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11226a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11227b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11228c;

    public /* synthetic */ C1286n(int i6, Object obj, Object obj2) {
        this.f11226a = i6;
        this.f11227b = obj;
        this.f11228c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f11226a) {
            case 0:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f11227b;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f11228c;
                if (obj == null) {
                    atomicBoolean.set(true);
                    return;
                } else {
                    concurrentHashMap.putIfAbsent(obj, Boolean.TRUE);
                    return;
                }
            case 1:
                ((BiConsumer) this.f11227b).accept(this.f11228c, obj);
                return;
            default:
                D3 d32 = (D3) this.f11227b;
                Consumer consumer = (Consumer) this.f11228c;
                if (d32.f10928b.putIfAbsent(obj != null ? obj : D3.f10926d, Boolean.TRUE) == null) {
                    consumer.accept(obj);
                    return;
                }
                return;
        }
    }
}
