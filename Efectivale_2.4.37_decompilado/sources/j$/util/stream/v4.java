package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public abstract class v4 extends q4 implements p4 {

    /* renamed from: b, reason: collision with root package name */
    public long f12861b;

    public /* synthetic */ void accept(double d6) {
        u3.D();
        throw null;
    }

    public /* synthetic */ void accept(int i6) {
        u3.K();
        throw null;
    }

    public /* synthetic */ void accept(long j6) {
        u3.L();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return j$.com.android.tools.r8.a.e(this, consumer);
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void end() {
    }

    @Override // j$.util.stream.k5
    public final void c(long j6) {
        this.f12861b = 0L;
    }
}
