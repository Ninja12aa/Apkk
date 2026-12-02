package j$.util.stream;

import java.util.Comparator;

/* loaded from: classes2.dex */
public abstract class R2 extends AbstractC1348z2 {

    /* renamed from: b, reason: collision with root package name */
    public final Comparator f11035b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11036c;

    public R2(D2 d22, Comparator comparator) {
        super(d22);
        this.f11035b = comparator;
    }

    @Override // j$.util.stream.AbstractC1348z2, j$.util.stream.D2
    public final boolean h() {
        this.f11036c = true;
        return false;
    }
}
