package j$.util.stream;

import java.util.function.Function;

/* renamed from: j$.util.stream.s2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1313s2 extends AbstractC1323u2 {

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f11264s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Function f11265t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1313s2(AbstractC1328v2 abstractC1328v2, int i6, Function function, int i7) {
        super(abstractC1328v2, i6);
        this.f11264s = i7;
        this.f11265t = function;
    }

    @Override // j$.util.stream.AbstractC1231c
    public final D2 X(int i6, D2 d22) {
        switch (this.f11264s) {
            case 0:
                return new C1301q(this, d22, 3);
            default:
                return new C1296p(this, d22);
        }
    }
}
