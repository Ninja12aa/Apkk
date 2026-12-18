package j$.util.function;

import j$.util.Objects;
import java.util.function.Function;

/* loaded from: classes2.dex */
public final /* synthetic */ class c implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12464a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function f12465b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function f12466c;

    public /* synthetic */ c(Function function, Function function2, int i6) {
        this.f12464a = i6;
        this.f12465b = function;
        this.f12466c = function2;
    }

    public final Function compose(Function function) {
        switch (this.f12464a) {
            case 0:
                Objects.requireNonNull(function);
                return new c(this, function, 1);
            default:
                Objects.requireNonNull(function);
                return new c(this, function, 1);
        }
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f12464a) {
            case 0:
                return this.f12466c.apply(this.f12465b.apply(obj));
            default:
                return this.f12465b.apply(this.f12466c.apply(obj));
        }
    }

    public final Function andThen(Function function) {
        switch (this.f12464a) {
            case 0:
                Objects.requireNonNull(function);
                return new c(this, function, 0);
            default:
                Objects.requireNonNull(function);
                return new c(this, function, 0);
        }
    }
}
