package j$.util.function;

import j$.util.r;
import java.util.function.Predicate;

/* loaded from: classes2.dex */
public final /* synthetic */ class f implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12474a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Predicate f12475b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Predicate f12476c;

    public /* synthetic */ f(Predicate predicate, Predicate predicate2, int i6) {
        this.f12474a = i6;
        this.f12475b = predicate;
        this.f12476c = predicate2;
    }

    public final /* synthetic */ Predicate and(Predicate predicate) {
        switch (this.f12474a) {
            case 0:
                return j$.com.android.tools.r8.a.b(this, predicate);
            default:
                return j$.com.android.tools.r8.a.b(this, predicate);
        }
    }

    public final /* synthetic */ Predicate or(Predicate predicate) {
        switch (this.f12474a) {
            case 0:
                return j$.com.android.tools.r8.a.r(this, predicate);
            default:
                return j$.com.android.tools.r8.a.r(this, predicate);
        }
    }

    public final Predicate negate() {
        switch (this.f12474a) {
            case 0:
                return new r(1, this);
            default:
                return new r(1, this);
        }
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f12474a) {
            case 0:
                return this.f12475b.test(obj) && this.f12476c.test(obj);
            default:
                return this.f12475b.test(obj) || this.f12476c.test(obj);
        }
    }
}
