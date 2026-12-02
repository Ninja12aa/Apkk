package j$.util.stream;

import j$.util.C1210h;
import j$.util.C1214l;
import j$.util.C1218p;
import j$.util.InterfaceC1352v;
import java.util.Objects;
import java.util.function.DoubleConsumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* renamed from: j$.util.stream.q2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1304q2 extends AbstractC1348z2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11251b = 1;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11252c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f11253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC1231c f11254e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1304q2(A a6, D2 d22) {
        super(d22);
        this.f11254e = a6;
        D2 d23 = this.f11343a;
        Objects.requireNonNull(d23);
        this.f11253d = new C1214l(d23);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1304q2(C1345z c1345z, D2 d22) {
        super(d22);
        this.f11254e = c1345z;
        D2 d23 = this.f11343a;
        Objects.requireNonNull(d23);
        this.f11253d = new C1210h(d23);
    }

    @Override // j$.util.stream.AbstractC1348z2, j$.util.stream.D2
    public final void f(long j) {
        switch (this.f11251b) {
            case 0:
                this.f11343a.f(-1L);
                return;
            case 1:
                this.f11343a.f(-1L);
                return;
            default:
                this.f11343a.f(-1L);
                return;
        }
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f11251b) {
            case 0:
                B0 b02 = (B0) ((Function) ((B) this.f11254e).f10907t).apply(obj);
                if (b02 != null) {
                    try {
                        if (!this.f11252c) {
                            b02.sequential().forEach((C1218p) this.f11253d);
                        } else {
                            j$.util.B spliterator = b02.sequential().spliterator();
                            while (!this.f11343a.h() && spliterator.tryAdvance((LongConsumer) this.f11253d)) {
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            b02.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (b02 != null) {
                    b02.close();
                    return;
                }
                return;
            case 1:
                IntStream intStream = (IntStream) ((Function) ((A) this.f11254e).f10903t).apply(obj);
                if (intStream != null) {
                    try {
                        if (!this.f11252c) {
                            intStream.sequential().forEach((C1214l) this.f11253d);
                        } else {
                            j$.util.y spliterator2 = intStream.sequential().spliterator();
                            while (!this.f11343a.h() && spliterator2.tryAdvance((IntConsumer) this.f11253d)) {
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            intStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
                if (intStream != null) {
                    intStream.close();
                    return;
                }
                return;
            default:
                K k6 = (K) ((Function) ((C1345z) this.f11254e).f11341t).apply(obj);
                if (k6 != null) {
                    try {
                        if (!this.f11252c) {
                            k6.sequential().forEach((C1210h) this.f11253d);
                        } else {
                            InterfaceC1352v spliterator3 = k6.sequential().spliterator();
                            while (!this.f11343a.h() && spliterator3.tryAdvance((DoubleConsumer) this.f11253d)) {
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            k6.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                }
                if (k6 != null) {
                    k6.close();
                    return;
                }
                return;
        }
    }

    @Override // j$.util.stream.AbstractC1348z2, j$.util.stream.D2
    public final boolean h() {
        switch (this.f11251b) {
            case 0:
                this.f11252c = true;
                return this.f11343a.h();
            case 1:
                this.f11252c = true;
                return this.f11343a.h();
            default:
                this.f11252c = true;
                return this.f11343a.h();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1304q2(B b6, D2 d22) {
        super(d22);
        this.f11254e = b6;
        D2 d23 = this.f11343a;
        Objects.requireNonNull(d23);
        this.f11253d = new C1218p(d23);
    }
}
