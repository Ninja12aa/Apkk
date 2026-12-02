package j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;

/* renamed from: j$.util.stream.w, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1330w implements BinaryOperator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11310a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BiConsumer f11311b;

    public /* synthetic */ C1330w(BiConsumer biConsumer, int i6) {
        this.f11310a = i6;
        this.f11311b = biConsumer;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f11310a) {
            case 0:
                this.f11311b.accept(obj, obj2);
                return obj;
            case 1:
                this.f11311b.accept(obj, obj2);
                return obj;
            default:
                this.f11311b.accept(obj, obj2);
                return obj;
        }
    }
}
