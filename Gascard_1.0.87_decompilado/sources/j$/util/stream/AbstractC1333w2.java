package j$.util.stream;

import java.util.Objects;

/* renamed from: j$.util.stream.w2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1333w2 implements A2 {

    /* renamed from: a, reason: collision with root package name */
    public final D2 f11312a;

    public AbstractC1333w2(D2 d22) {
        Objects.requireNonNull(d22);
        this.f11312a = d22;
    }

    @Override // j$.util.stream.D2
    public void f(long j) {
        this.f11312a.f(j);
    }

    @Override // j$.util.stream.D2
    public void end() {
        this.f11312a.end();
    }

    @Override // j$.util.stream.D2
    public boolean h() {
        return this.f11312a.h();
    }
}
