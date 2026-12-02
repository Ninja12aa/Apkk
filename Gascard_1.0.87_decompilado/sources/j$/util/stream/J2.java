package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;

/* loaded from: classes2.dex */
public final class J2 extends AbstractC1331w0 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f10975s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f10976t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J2(AbstractC1341y0 abstractC1341y0, int i6, long j, long j6) {
        super(abstractC1341y0, i6);
        this.f10975s = j;
        this.f10976t = j6;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [j$.util.Spliterator, j$.util.stream.X3] */
    @Override // j$.util.stream.AbstractC1231c
    public final Spliterator V(AbstractC1231c abstractC1231c, Spliterator spliterator) {
        long t6 = abstractC1231c.t(spliterator);
        if (t6 > 0 && spliterator.hasCharacteristics(16384)) {
            j$.util.B b6 = (j$.util.B) abstractC1231c.O(spliterator);
            long j = this.f10975s;
            return new O3(b6, j, N1.i(j, this.f10976t));
        }
        if (!EnumC1324u3.ORDERED.I(abstractC1231c.f11123m)) {
            j$.util.B b7 = (j$.util.B) abstractC1231c.O(spliterator);
            long j6 = this.f10975s;
            long j7 = this.f10976t;
            if (j6 <= t6) {
                long j8 = t6 - j6;
                if (j7 >= 0) {
                    j8 = Math.min(j7, j8);
                }
                j7 = j8;
                j6 = 0;
            }
            return new X3(b7, j6, j7);
        }
        return ((W0) new N2(this, abstractC1231c, spliterator, new C1226b(9), this.f10975s, this.f10976t).invoke()).spliterator();
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [j$.util.Spliterator, j$.util.stream.X3] */
    @Override // j$.util.stream.AbstractC1231c
    public final W0 U(N1 n12, Spliterator spliterator, IntFunction intFunction) {
        long j;
        long j6;
        long t6 = n12.t(spliterator);
        if (t6 > 0 && spliterator.hasCharacteristics(16384)) {
            AbstractC1231c abstractC1231c = (AbstractC1231c) n12;
            while (abstractC1231c.f11122l > 0) {
                abstractC1231c = abstractC1231c.f11120i;
            }
            return N1.m(n12, N1.g(abstractC1231c.T(), spliterator, this.f10975s, this.f10976t), true);
        }
        if (!EnumC1324u3.ORDERED.I(((AbstractC1231c) n12).f11123m)) {
            j$.util.B b6 = (j$.util.B) n12.O(spliterator);
            long j7 = this.f10975s;
            long j8 = this.f10976t;
            if (j7 <= t6) {
                long j9 = t6 - j7;
                j = j8 >= 0 ? Math.min(j8, j9) : j9;
                j6 = 0;
            } else {
                j = j8;
                j6 = j7;
            }
            return N1.m(this, new X3(b6, j6, j), true);
        }
        return (W0) new N2(this, n12, spliterator, intFunction, this.f10975s, this.f10976t).invoke();
    }

    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        return new I2(this, d22);
    }
}
