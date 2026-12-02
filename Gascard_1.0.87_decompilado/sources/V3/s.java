package V3;

import B.AbstractC0025m0;
import a4.C0673b;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s extends r {

    /* renamed from: b, reason: collision with root package name */
    public final U3.p f4640b;

    public s(U3.p pVar, LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        this.f4640b = pVar;
    }

    @Override // V3.r
    public final Object c() {
        return this.f4640b.n();
    }

    @Override // V3.r
    public final void e(Object obj, C0673b c0673b, q qVar) {
        Field field = qVar.f4628b;
        Object a6 = qVar.f4635i.a(c0673b);
        if (a6 == null && qVar.f4637l) {
            return;
        }
        if (qVar.f4632f) {
            u.a(obj, field);
        } else if (qVar.f4638m) {
            throw new RuntimeException(AbstractC0025m0.C("Cannot set value of 'static final' ", X3.c.d(field, false)));
        }
        field.set(obj, a6);
    }

    @Override // V3.r
    public final Object d(Object obj) {
        return obj;
    }
}
