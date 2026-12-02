package j$.util.stream;

import java.util.function.BooleanSupplier;

/* loaded from: classes2.dex */
public final /* synthetic */ class F3 implements BooleanSupplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10942a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC1334w3 f10943b;

    public /* synthetic */ F3(AbstractC1334w3 abstractC1334w3, int i6) {
        this.f10942a = i6;
        this.f10943b = abstractC1334w3;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        switch (this.f10942a) {
            case 0:
                G3 g32 = (G3) this.f10943b;
                return g32.f11316d.tryAdvance(g32.f11317e);
            case 1:
                I3 i32 = (I3) this.f10943b;
                return i32.f11316d.tryAdvance(i32.f11317e);
            case 2:
                K3 k32 = (K3) this.f10943b;
                return k32.f11316d.tryAdvance(k32.f11317e);
            default:
                Z3 z3 = (Z3) this.f10943b;
                return z3.f11316d.tryAdvance(z3.f11317e);
        }
    }
}
