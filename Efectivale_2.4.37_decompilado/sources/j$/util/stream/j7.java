package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class j7 implements h5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12683a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DoubleConsumer f12684b;

    public /* synthetic */ j7(DoubleConsumer doubleConsumer, int i6) {
        this.f12683a = i6;
        this.f12684b = doubleConsumer;
    }

    private final /* synthetic */ void a(long j6) {
    }

    private final /* synthetic */ void b(long j6) {
    }

    private final /* synthetic */ void f() {
    }

    private final /* synthetic */ void g() {
    }

    @Override // j$.util.stream.h5, java.util.function.DoubleConsumer
    public final void accept(double d6) {
        switch (this.f12683a) {
            case 0:
                this.f12684b.accept(d6);
                return;
            default:
                ((n6) this.f12684b).accept(d6);
                return;
        }
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void accept(int i6) {
        switch (this.f12683a) {
            case 0:
                u3.K();
                throw null;
            default:
                u3.K();
                throw null;
        }
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public final /* synthetic */ void accept(long j6) {
        switch (this.f12683a) {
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
        switch (this.f12683a) {
            case 0:
                n((Double) obj);
                return;
            default:
                n((Double) obj);
                return;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f12683a) {
            case 0:
                return j$.com.android.tools.r8.a.e(this, consumer);
            default:
                return j$.com.android.tools.r8.a.e(this, consumer);
        }
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        switch (this.f12683a) {
            case 0:
                return j$.com.android.tools.r8.a.f(this, doubleConsumer);
            default:
                return j$.com.android.tools.r8.a.f(this, doubleConsumer);
        }
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void c(long j6) {
        int i6 = this.f12683a;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        switch (this.f12683a) {
            case 0:
                return false;
            default:
                return false;
        }
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void end() {
        int i6 = this.f12683a;
    }

    @Override // j$.util.stream.h5
    public final /* synthetic */ void n(Double d6) {
        switch (this.f12683a) {
            case 0:
                u3.E(this, d6);
                return;
            default:
                u3.E(this, d6);
                return;
        }
    }
}
