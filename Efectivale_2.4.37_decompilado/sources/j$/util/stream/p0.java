package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes2.dex */
public abstract class p0 implements f8, g8 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12757a;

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
    public final /* synthetic */ void c(long j6) {
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ boolean e() {
        return false;
    }

    @Override // j$.util.stream.k5
    public final /* synthetic */ void end() {
    }

    public p0(boolean z6) {
        this.f12757a = z6;
    }

    @Override // j$.util.stream.f8
    public final int w() {
        if (this.f12757a) {
            return 0;
        }
        return z6.f12917r;
    }

    public final void a(u3 u3Var, j$.util.i1 i1Var) {
        if (this.f12757a) {
            new q0(u3Var, i1Var, this).invoke();
        } else {
            new r0(u3Var, i1Var, u3Var.F0(this)).invoke();
        }
    }
}
