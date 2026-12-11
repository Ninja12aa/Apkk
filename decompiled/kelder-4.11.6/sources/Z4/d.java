package Z4;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class d implements Iterator, S4.a {

    /* renamed from: S, reason: collision with root package name */
    public Object f5109S;

    /* renamed from: T, reason: collision with root package name */
    public int f5110T = -2;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ c f5111U;

    public d(c cVar) {
        this.f5111U = cVar;
    }

    public final void a() {
        Object invoke;
        int i5 = this.f5110T;
        c cVar = this.f5111U;
        if (i5 == -2) {
            invoke = ((com.google.firebase.crashlytics.internal.concurrency.b) cVar.f5107b).invoke();
        } else {
            G4.a aVar = (G4.a) cVar.f5108c;
            Object obj = this.f5109S;
            l.c(obj);
            invoke = aVar.invoke(obj);
        }
        this.f5109S = invoke;
        this.f5110T = invoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f5110T < 0) {
            a();
        }
        return this.f5110T == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f5110T < 0) {
            a();
        }
        if (this.f5110T == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f5109S;
        l.d(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
        this.f5110T = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
