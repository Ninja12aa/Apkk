package j$.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class j1 implements Iterator, Consumer {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12484a = false;

    /* renamed from: b, reason: collision with root package name */
    public Object f12485b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i1 f12486c;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    public j1(i1 i1Var) {
        this.f12486c = i1Var;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        this.f12484a = true;
        this.f12485b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f12484a) {
            this.f12486c.tryAdvance(this);
        }
        return this.f12484a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f12484a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f12484a = false;
        return this.f12485b;
    }
}
