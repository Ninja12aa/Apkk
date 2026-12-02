package j$.util;

import java.util.NoSuchElementException;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class J implements InterfaceC1213k, DoubleConsumer {

    /* renamed from: a, reason: collision with root package name */
    public boolean f10778a = false;

    /* renamed from: b, reason: collision with root package name */
    public double f10779b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1352v f10780c;

    public J(InterfaceC1352v interfaceC1352v) {
        this.f10780c = interfaceC1352v;
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d6) {
        this.f10778a = true;
        this.f10779b = d6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f10778a) {
            this.f10780c.tryAdvance((DoubleConsumer) this);
        }
        return this.f10778a;
    }

    @Override // j$.util.InterfaceC1213k
    public final double nextDouble() {
        if (!this.f10778a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f10778a = false;
        return this.f10779b;
    }
}
