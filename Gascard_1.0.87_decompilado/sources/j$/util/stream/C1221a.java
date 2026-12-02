package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Supplier;

/* renamed from: j$.util.stream.a, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1221a implements Supplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11099a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11100b;

    public /* synthetic */ C1221a(Object obj, int i6) {
        this.f11099a = i6;
        this.f11100b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f11099a) {
            case 0:
                return ((AbstractC1231c) this.f11100b).Y(0);
            default:
                return (Spliterator) this.f11100b;
        }
    }
}
