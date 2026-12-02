package V3;

import a4.C0673b;
import a4.C0675d;
import a4.EnumC0674c;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0624b extends S3.D {

    /* renamed from: d, reason: collision with root package name */
    public static final C0623a f4595d = new C0623a(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4596a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4597b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4598c;

    public C0624b(S3.l lVar, S3.D d6, Class cls) {
        this.f4597b = new k(lVar, d6, cls);
        this.f4598c = cls;
    }

    @Override // S3.D
    public final Object a(C0673b c0673b) {
        switch (this.f4596a) {
            case 0:
                Class cls = (Class) this.f4598c;
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                c0673b.J();
                while (c0673b.hasNext()) {
                    arrayList.add(((S3.D) ((k) this.f4597b).f4616c).a(c0673b));
                }
                c0673b.F();
                int size = arrayList.size();
                if (cls.isPrimitive()) {
                    Object newInstance = Array.newInstance((Class<?>) cls, size);
                    for (int i6 = 0; i6 < size; i6++) {
                        Array.set(newInstance, i6, arrayList.get(i6));
                    }
                    return newInstance;
                }
                return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
            case 1:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                Collection collection = (Collection) ((U3.p) this.f4598c).n();
                c0673b.J();
                while (c0673b.hasNext()) {
                    collection.add(((S3.D) ((k) this.f4597b).f4616c).a(c0673b));
                }
                c0673b.F();
                return collection;
            default:
                Class cls2 = (Class) this.f4598c;
                Object a6 = ((y) this.f4597b).f4660M.a(c0673b);
                if (a6 != null && !cls2.isInstance(a6)) {
                    throw new RuntimeException("Expected a " + cls2.getName() + " but was " + a6.getClass().getName() + "; at path " + c0673b.t());
                }
                return a6;
        }
    }

    @Override // S3.D
    public final void b(C0675d c0675d, Object obj) {
        switch (this.f4596a) {
            case 0:
                if (obj == null) {
                    c0675d.q();
                    return;
                }
                c0675d.J();
                int length = Array.getLength(obj);
                for (int i6 = 0; i6 < length; i6++) {
                    ((k) this.f4597b).b(c0675d, Array.get(obj, i6));
                }
                c0675d.F();
                return;
            case 1:
                Collection collection = (Collection) obj;
                if (collection == null) {
                    c0675d.q();
                    return;
                }
                c0675d.J();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    ((k) this.f4597b).b(c0675d, it.next());
                }
                c0675d.F();
                return;
            default:
                ((y) this.f4597b).f4660M.b(c0675d, obj);
                return;
        }
    }

    public C0624b(S3.l lVar, Type type, S3.D d6, U3.p pVar) {
        this.f4597b = new k(lVar, d6, type);
        this.f4598c = pVar;
    }

    public C0624b(y yVar, Class cls) {
        this.f4597b = yVar;
        this.f4598c = cls;
    }
}
