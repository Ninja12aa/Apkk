package V3;

import O2.R5;
import a4.C0673b;
import a4.C0675d;
import a4.EnumC0674c;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class r extends S3.D {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f4639a;

    public r(LinkedHashMap linkedHashMap) {
        this.f4639a = linkedHashMap;
    }

    @Override // S3.D
    public final Object a(C0673b c0673b) {
        if (c0673b.R() == EnumC0674c.NULL) {
            c0673b.N();
            return null;
        }
        Object c6 = c();
        try {
            c0673b.d();
            while (c0673b.hasNext()) {
                q qVar = (q) this.f4639a.get(c0673b.M());
                if (qVar != null && qVar.f4631e) {
                    e(c6, c0673b, qVar);
                }
                c0673b.m();
            }
            c0673b.f();
            return d(c6);
        } catch (IllegalAccessException e5) {
            R5 r52 = X3.c.f5175a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e5);
        } catch (IllegalStateException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // S3.D
    public final void b(C0675d c0675d, Object obj) {
        if (obj == null) {
            c0675d.q();
            return;
        }
        c0675d.d();
        try {
            Iterator it = this.f4639a.values().iterator();
            while (it.hasNext()) {
                ((q) it.next()).a(c0675d, obj);
            }
            c0675d.f();
        } catch (IllegalAccessException e5) {
            R5 r52 = X3.c.f5175a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e5);
        }
    }

    public abstract Object c();

    public abstract Object d(Object obj);

    public abstract void e(Object obj, C0673b c0673b, q qVar);
}
