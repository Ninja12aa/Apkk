package j$.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class j1 implements Iterator, Consumer {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12487a = false;

    /* renamed from: b, reason: collision with root package name */
    public Object f12488b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i1 f12489c;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    public j1(i1 i1Var) {
        this.f12489c = i1Var;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        this.f12487a = true;
        this.f12488b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.f12487a) {
            this.f12489c.tryAdvance(this);
        }
        return this.f12487a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f12487a && !hasNext()) {
            throw new NoSuchElementException();
        }
        this.f12487a = false;
        return this.f12488b;
    }
}
