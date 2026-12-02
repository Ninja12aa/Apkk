package j$.util;

import java.util.NoSuchElementException;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class H implements InterfaceC1217o, IntConsumer {

    /* renamed from: a, reason: collision with root package name */
    public boolean f10772a = false;

    /* renamed from: b, reason: collision with root package name */
    public int f10773b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f10774c;

    public H(y yVar) {
        this.f10774c = yVar;
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i6) {
        this.f10772a = true;
        this.f10773b = i6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f10772a) {
            this.f10774c.tryAdvance((IntConsumer) this);
        }
        return this.f10772a;
    }

    @Override // j$.util.InterfaceC1217o
    public final int nextInt() {
        if (!this.f10772a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f10772a = false;
        return this.f10773b;
    }
}
