package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class l7 implements i5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12719a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IntConsumer f12720b;

    public /* synthetic */ l7(IntConsumer intConsumer, int i6) {
        this.f12719a = i6;
        this.f12720b = intConsumer;
    }

    private final /* synthetic */ void a(long j6) {
    }

    private final /* synthetic */ void b(long j6) {
    }

    private final /* synthetic */ void f() {
    }

    private final /* synthetic */ void g() {
    }

    @Override // j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d6) {
        switch (this.f12719a) {
            case 0:
                u3.D();
                throw null;
            default:
                u3.D();
                throw null;
        }
    }

    @Override // j$.util.stream.i5, j$.util.stream.k5
    public final void accept(int i6) {
        switch (this.f12719a) {
            case 0:
                this.f12720b.accept(i6);
                return;
            default:
                ((p6) this.f12720b).accept(i6);
                return;
        }
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j6) {
        switch (this.f12719a) {
            case 0:
                u3.L();
                throw null;
            default:
                u3.L();
                throw null;
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        switch (this.f12719a) {
            case 0:
                d((Integer) obj);
                return;
            default:
                d((Integer) obj);
                return;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f12719a) {
            case 0:
                return j$.com.android.tools.r8.a.e(this, consumer);
            default:
                return j$.com.android.tools.r8.a.e(this, consumer);
        }
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        switch (this.f12719a) {
            case 0:
                return j$.com.android.tools.r8.a.g(this, intConsumer);
            default:
                return j$.com.android.tools.r8.a.g(this, intConsumer);
        }
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void c(long j6) {
        int i6 = this.f12719a;
    }

    @Override // j$.util.stream.i5
    public final /* synthetic */ void d(Integer num) {
        switch (this.f12719a) {
            case 0:
                u3.G(this, num);
                return;
            default:
                u3.G(this, num);
                return;
        }
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        switch (this.f12719a) {
            case 0:
                return false;
            default:
                return false;
        }
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void end() {
        int i6 = this.f12719a;
    }
}
