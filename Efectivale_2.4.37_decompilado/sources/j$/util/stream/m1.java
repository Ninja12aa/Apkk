package j$.util.stream;

import java.util.function.Predicate;

/* loaded from: classes2.dex */
public final class m1 extends q1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r1 f12722c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Predicate f12723d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(r1 r1Var, Predicate predicate) {
        super(r1Var);
        this.f12722c = r1Var;
        this.f12723d = predicate;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.f12770a) {
            return;
        }
        boolean test = this.f12723d.test(obj);
        r1 r1Var = this.f12722c;
        if (test == r1Var.f12789a) {
            this.f12770a = true;
            this.f12771b = r1Var.f12790b;
        }
    }
}
