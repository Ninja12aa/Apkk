package I5;

import Q7.Z;
import S4.b;
import S4.d;
import Z4.c;
import Z4.p;
import Z4.r;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: b, reason: collision with root package name */
    public static final a f3254b = new a(0);

    /* renamed from: c, reason: collision with root package name */
    public static final a f3255c = new a(1);

    /* renamed from: d, reason: collision with root package name */
    public static final a f3256d = new a(2);

    /* renamed from: e, reason: collision with root package name */
    public static final a f3257e = new a(3);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3258a;

    public /* synthetic */ a(int i9) {
        this.f3258a = i9;
    }

    @Override // Z4.c
    public final Object i(r rVar) {
        switch (this.f3258a) {
            case 0:
                Object f9 = rVar.f(new p(S4.a.class, Executor.class));
                k.e(f9, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f9);
            case 1:
                Object f10 = rVar.f(new p(S4.c.class, Executor.class));
                k.e(f10, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f10);
            case 2:
                Object f11 = rVar.f(new p(b.class, Executor.class));
                k.e(f11, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f11);
            default:
                Object f12 = rVar.f(new p(d.class, Executor.class));
                k.e(f12, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f12);
        }
    }
}
