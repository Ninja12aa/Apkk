package j$.util;

import java.util.NoSuchElementException;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class I implements InterfaceC1220s, LongConsumer {

    /* renamed from: a, reason: collision with root package name */
    public boolean f10775a = false;

    /* renamed from: b, reason: collision with root package name */
    public long f10776b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B f10777c;

    public I(B b6) {
        this.f10777c = b6;
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j) {
        this.f10775a = true;
        this.f10776b = j;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f10775a) {
            this.f10777c.tryAdvance((LongConsumer) this);
        }
        return this.f10775a;
    }

    @Override // j$.util.InterfaceC1220s
    public final long nextLong() {
        if (!this.f10775a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f10775a = false;
        return this.f10776b;
    }
}
