package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public abstract class i0 implements g8 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12650a;

    /* renamed from: b, reason: collision with root package name */
    public Object f12651b;

    @Override // j$.util.stream.k5, j$.util.stream.h5, java.util.function.DoubleConsumer
    public /* synthetic */ void accept(double d6) {
        u3.D();
        throw null;
    }

    @Override // j$.util.stream.k5
    public /* synthetic */ void accept(int i6) {
        u3.K();
        throw null;
    }

    @Override // j$.util.stream.k5, java.util.function.LongConsumer
    public /* synthetic */ void accept(long j6) {
        u3.L();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void c(long j6) {
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void end() {
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void n(Object obj) {
        if (this.f12650a) {
            return;
        }
        this.f12650a = true;
        this.f12651b = obj;
    }

    @Override // j$.util.stream.k5
    public final boolean e() {
        return this.f12650a;
    }
}
