package j$.util.stream;

import j$.util.Objects;
import java.util.Comparator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class z7 extends b8 implements j$.util.i1, Consumer {

    /* renamed from: f, reason: collision with root package name */
    public Object f12927f;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return j$.util.c.d(this);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return j$.util.c.e(this, i6);
    }

    @Override // j$.util.i1
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void n(Object obj) {
        this.f12927f = obj;
    }

    @Override // j$.util.i1
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        while (f() != a8.NO_MORE && this.f12566a.tryAdvance(this)) {
            if (a(1L) == 1) {
                consumer.n(this.f12927f);
                this.f12927f = null;
                return true;
            }
        }
        return false;
    }

    @Override // j$.util.i1
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        g7 g7Var = null;
        while (true) {
            a8 f6 = f();
            if (f6 == a8.NO_MORE) {
                return;
            }
            a8 a8Var = a8.MAYBE_MORE;
            j$.util.i1 i1Var = this.f12566a;
            if (f6 == a8Var) {
                int i6 = this.f12568c;
                if (g7Var == null) {
                    g7Var = new g7(i6);
                } else {
                    g7Var.f12647a = 0;
                }
                long j6 = 0;
                while (i1Var.tryAdvance(g7Var)) {
                    j6++;
                    if (j6 >= i6) {
                        break;
                    }
                }
                if (j6 == 0) {
                    return;
                }
                long a7 = a(j6);
                for (int i7 = 0; i7 < a7; i7++) {
                    consumer.n(g7Var.f12635b[i7]);
                }
            } else {
                i1Var.forEachRemaining(consumer);
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.util.stream.b8, j$.util.i1] */
    @Override // j$.util.stream.b8
    public final j$.util.i1 b(j$.util.i1 i1Var) {
        return new b8(i1Var, this);
    }
}
