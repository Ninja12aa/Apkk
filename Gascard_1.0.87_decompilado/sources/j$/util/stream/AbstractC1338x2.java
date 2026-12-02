package j$.util.stream;

import java.util.Objects;

/* renamed from: j$.util.stream.x2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1338x2 implements B2 {

    /* renamed from: a, reason: collision with root package name */
    public final D2 f11327a;

    public AbstractC1338x2(D2 d22) {
        Objects.requireNonNull(d22);
        this.f11327a = d22;
    }

    @Override // j$.util.stream.D2
    public void f(long j) {
        this.f11327a.f(j);
    }

    @Override // j$.util.stream.D2
    public void end() {
        this.f11327a.end();
    }

    @Override // j$.util.stream.D2
    public boolean h() {
        return this.f11327a.h();
    }
}
