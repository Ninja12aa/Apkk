package Q4;

import Q7.Z;
import Z4.p;
import Z4.r;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class b implements Z4.c {

    /* renamed from: b, reason: collision with root package name */
    public static final b f5435b = new b(1);

    /* renamed from: c, reason: collision with root package name */
    public static final b f5436c = new b(2);

    /* renamed from: d, reason: collision with root package name */
    public static final b f5437d = new b(3);

    /* renamed from: e, reason: collision with root package name */
    public static final b f5438e = new b(4);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5439a;

    public /* synthetic */ b(int i9) {
        this.f5439a = i9;
    }

    @Override // Z4.c
    public Object i(r rVar) {
        switch (this.f5439a) {
            case 1:
                Object f9 = rVar.f(new p(S4.a.class, Executor.class));
                kotlin.jvm.internal.k.e(f9, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f9);
            case 2:
                Object f10 = rVar.f(new p(S4.c.class, Executor.class));
                kotlin.jvm.internal.k.e(f10, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f10);
            case 3:
                Object f11 = rVar.f(new p(S4.b.class, Executor.class));
                kotlin.jvm.internal.k.e(f11, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f11);
            default:
                Object f12 = rVar.f(new p(S4.d.class, Executor.class));
                kotlin.jvm.internal.k.e(f12, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f12);
        }
    }
}
