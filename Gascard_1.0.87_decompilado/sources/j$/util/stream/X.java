package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class X extends Y {

    /* renamed from: b, reason: collision with root package name */
    public final Consumer f11064b;

    public X(Consumer consumer, boolean z3) {
        super(z3);
        this.f11064b = consumer;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f11064b.accept(obj);
    }
}
