package O7;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class d implements Iterator, J7.a {

    /* renamed from: a, reason: collision with root package name */
    public Object f5195a;

    /* renamed from: b, reason: collision with root package name */
    public int f5196b = -2;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f5197c;

    public d(c cVar) {
        this.f5197c = cVar;
    }

    public final void a() {
        Object invoke;
        int i9 = this.f5196b;
        c cVar = this.f5197c;
        if (i9 == -2) {
            invoke = ((L6.a) cVar.f5193b).invoke();
        } else {
            j jVar = (j) cVar.f5194c;
            Object obj = this.f5195a;
            kotlin.jvm.internal.k.c(obj);
            invoke = jVar.invoke(obj);
        }
        this.f5195a = invoke;
        this.f5196b = invoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f5196b < 0) {
            a();
        }
        return this.f5196b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f5196b < 0) {
            a();
        }
        if (this.f5196b == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f5195a;
        kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.f5196b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
