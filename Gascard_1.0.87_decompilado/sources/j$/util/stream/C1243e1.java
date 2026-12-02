package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.BinaryOperator;
import java.util.function.LongFunction;

/* renamed from: j$.util.stream.e1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C1243e1 extends AbstractC1246f {

    /* renamed from: h, reason: collision with root package name */
    public final N1 f11150h;

    /* renamed from: i, reason: collision with root package name */
    public final LongFunction f11151i;
    public final BinaryOperator j;

    @Override // j$.util.stream.AbstractC1246f, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        AbstractC1246f abstractC1246f = this.f11163d;
        if (abstractC1246f != null) {
            this.f11165f = (W0) this.j.apply((W0) ((C1243e1) abstractC1246f).f11165f, (W0) ((C1243e1) this.f11164e).f11165f);
        }
        super.onCompletion(countedCompleter);
    }

    public C1243e1(N1 n12, Spliterator spliterator, LongFunction longFunction, BinaryOperator binaryOperator) {
        super(n12, spliterator);
        this.f11150h = n12;
        this.f11151i = longFunction;
        this.j = binaryOperator;
    }

    public C1243e1(C1243e1 c1243e1, Spliterator spliterator) {
        super(c1243e1, spliterator);
        this.f11150h = c1243e1.f11150h;
        this.f11151i = c1243e1.f11151i;
        this.j = c1243e1.j;
    }

    @Override // j$.util.stream.AbstractC1246f
    public final AbstractC1246f c(Spliterator spliterator) {
        return new C1243e1(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC1246f
    public final Object a() {
        O0 o02 = (O0) this.f11151i.apply(this.f11150h.t(this.f11161b));
        this.f11150h.M(this.f11161b, o02);
        return o02.build();
    }
}
