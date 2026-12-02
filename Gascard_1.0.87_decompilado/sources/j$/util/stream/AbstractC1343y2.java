package j$.util.stream;

import java.util.Objects;

/* renamed from: j$.util.stream.y2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1343y2 implements C2 {

    /* renamed from: a, reason: collision with root package name */
    public final D2 f11336a;

    public AbstractC1343y2(D2 d22) {
        Objects.requireNonNull(d22);
        this.f11336a = d22;
    }

    @Override // j$.util.stream.D2
    public void f(long j) {
        this.f11336a.f(j);
    }

    @Override // j$.util.stream.D2
    public void end() {
        this.f11336a.end();
    }

    @Override // j$.util.stream.D2
    public boolean h() {
        return this.f11336a.h();
    }
}
