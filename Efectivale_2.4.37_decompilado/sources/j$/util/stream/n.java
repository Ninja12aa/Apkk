package j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;

/* loaded from: classes2.dex */
public final /* synthetic */ class n implements BinaryOperator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12732a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BiConsumer f12733b;

    public /* synthetic */ n(BiConsumer biConsumer, int i6) {
        this.f12732a = i6;
        this.f12733b = biConsumer;
    }

    public final /* synthetic */ BiFunction andThen(Function function) {
        switch (this.f12732a) {
            case 0:
                return j$.com.android.tools.r8.a.d(this, function);
            case 1:
                return j$.com.android.tools.r8.a.d(this, function);
            default:
                return j$.com.android.tools.r8.a.d(this, function);
        }
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f12732a) {
            case 0:
                this.f12733b.accept(obj, obj2);
                return obj;
            case 1:
                this.f12733b.accept(obj, obj2);
                return obj;
            default:
                this.f12733b.accept(obj, obj2);
                return obj;
        }
    }
}
