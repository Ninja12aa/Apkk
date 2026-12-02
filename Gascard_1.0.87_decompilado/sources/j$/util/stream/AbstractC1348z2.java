package j$.util.stream;

import java.util.Objects;

/* renamed from: j$.util.stream.z2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1348z2 implements D2 {

    /* renamed from: a, reason: collision with root package name */
    public final D2 f11343a;

    public AbstractC1348z2(D2 d22) {
        Objects.requireNonNull(d22);
        this.f11343a = d22;
    }

    @Override // j$.util.stream.D2
    public void f(long j) {
        this.f11343a.f(j);
    }

    @Override // j$.util.stream.D2
    public void end() {
        this.f11343a.end();
    }

    @Override // j$.util.stream.D2
    public boolean h() {
        return this.f11343a.h();
    }
}
