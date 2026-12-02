package j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class n7 implements j5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12742a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LongConsumer f12743b;

    public /* synthetic */ n7(LongConsumer longConsumer, int i6) {
        this.f12742a = i6;
        this.f12743b = longConsumer;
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
        switch (this.f12742a) {
            case 0:
                u3.D();
                throw null;
            default:
                u3.D();
                throw null;
        }
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void accept(int i6) {
        switch (this.f12742a) {
            case 0:
                u3.K();
                throw null;
            default:
                u3.K();
                throw null;
        }
    }

    @Override // j$.util.stream.j5, j$.util.stream.k5, java.util.function.LongConsumer
    public final void accept(long j6) {
        switch (this.f12742a) {
            case 0:
                this.f12743b.accept(j6);
                return;
            default:
                ((r6) this.f12743b).accept(j6);
                return;
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void n(Object obj) {
        switch (this.f12742a) {
            case 0:
                l((Long) obj);
                return;
            default:
                l((Long) obj);
                return;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f12742a) {
            case 0:
                return j$.com.android.tools.r8.a.e(this, consumer);
            default:
                return j$.com.android.tools.r8.a.e(this, consumer);
        }
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        switch (this.f12742a) {
            case 0:
                return j$.com.android.tools.r8.a.h(this, longConsumer);
            default:
                return j$.com.android.tools.r8.a.h(this, longConsumer);
        }
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void c(long j6) {
        int i6 = this.f12742a;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        switch (this.f12742a) {
            case 0:
                return false;
            default:
                return false;
        }
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void end() {
        int i6 = this.f12742a;
    }

    @Override // j$.util.stream.j5
    public final /* synthetic */ void l(Long l6) {
        switch (this.f12742a) {
            case 0:
                u3.I(this, l6);
                return;
            default:
                u3.I(this, l6);
                return;
        }
    }
}
