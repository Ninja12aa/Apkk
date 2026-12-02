package j$.util.stream;

import java.util.function.Predicate;

/* loaded from: classes2.dex */
public final class D0 extends H0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I0 f10924c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Predicate f10925d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(I0 i02, Predicate predicate) {
        super(i02);
        this.f10924c = i02;
        this.f10925d = predicate;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.f10950a) {
            return;
        }
        boolean test = this.f10925d.test(obj);
        I0 i02 = this.f10924c;
        if (test == i02.f10959a) {
            this.f10950a = true;
            this.f10951b = i02.f10960b;
        }
    }
}
