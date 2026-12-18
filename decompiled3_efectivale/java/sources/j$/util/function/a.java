package j$.util.function;

import java.util.Comparator;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;

/* loaded from: classes2.dex */
public final /* synthetic */ class a implements BinaryOperator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12460a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Comparator f12461b;

    public /* synthetic */ a(Comparator comparator, int i6) {
        this.f12460a = i6;
        this.f12461b = comparator;
    }

    public final /* synthetic */ BiFunction andThen(Function function) {
        switch (this.f12460a) {
            case 0:
                return j$.com.android.tools.r8.a.d(this, function);
            default:
                return j$.com.android.tools.r8.a.d(this, function);
        }
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f12460a) {
            case 0:
                return this.f12461b.compare(obj, obj2) >= 0 ? obj : obj2;
            default:
                return this.f12461b.compare(obj, obj2) <= 0 ? obj : obj2;
        }
    }
}
