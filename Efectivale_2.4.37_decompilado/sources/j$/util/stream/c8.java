package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class c8 implements k5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12587a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Consumer f12588b;

    public /* synthetic */ c8(Consumer consumer, int i6) {
        this.f12587a = i6;
        this.f12588b = consumer;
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
        switch (this.f12587a) {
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
        switch (this.f12587a) {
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
        switch (this.f12587a) {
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
    public final void n(Object obj) {
        switch (this.f12587a) {
            case 0:
                ((u6) this.f12588b).n(obj);
                return;
            default:
                this.f12588b.n(obj);
                return;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.f12587a) {
            case 0:
                return j$.com.android.tools.r8.a.e(this, consumer);
            default:
                return j$.com.android.tools.r8.a.e(this, consumer);
        }
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void c(long j6) {
        int i6 = this.f12587a;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        switch (this.f12587a) {
            case 0:
                return false;
            default:
                return false;
        }
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void end() {
        int i6 = this.f12587a;
    }
}
