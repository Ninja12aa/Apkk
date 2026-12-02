package U3;

import S3.D;
import S3.E;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements E, Cloneable {

    /* renamed from: M, reason: collision with root package name */
    public static final i f4450M;

    /* renamed from: H, reason: collision with root package name */
    public List f4451H;

    /* renamed from: L, reason: collision with root package name */
    public List f4452L;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, U3.i] */
    static {
        ?? obj = new Object();
        List list = Collections.EMPTY_LIST;
        obj.f4451H = list;
        obj.f4452L = list;
        f4450M = obj;
    }

    public static boolean b(Class cls) {
        if (!Enum.class.isAssignableFrom(cls) && (cls.getModifiers() & 8) == 0) {
            if (cls.isAnonymousClass() || cls.isLocalClass()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(boolean z3) {
        List list;
        if (z3) {
            list = this.f4451H;
        } else {
            list = this.f4452L;
        }
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return;
        }
        it.next().getClass();
        throw new ClassCastException();
    }

    public final Object clone() {
        try {
            return (i) super.clone();
        } catch (CloneNotSupportedException e5) {
            throw new AssertionError(e5);
        }
    }

    @Override // S3.E
    public final D create(S3.l lVar, Z3.a aVar) {
        boolean z3;
        boolean z4;
        boolean b6 = b(aVar.f5347a);
        if (!b6) {
            a(true);
            z3 = false;
        } else {
            z3 = true;
        }
        if (!b6) {
            a(false);
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z3 && !z4) {
            return null;
        }
        return new h(this, z4, z3, lVar, aVar);
    }
}
