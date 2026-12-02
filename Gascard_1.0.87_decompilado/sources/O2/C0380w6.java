package O2;

import u4.AbstractC1814a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.w6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0380w6 implements B8 {

    /* renamed from: a, reason: collision with root package name */
    public EnumC0251j6 f3124a;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, n.H0] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, O2.w6] */
    @Override // O2.B8
    public M4.j a() {
        EnumC0241i6 enumC0241i6;
        ?? obj = new Object();
        if (AbstractC1814a.c()) {
            enumC0241i6 = EnumC0241i6.TYPE_THICK;
        } else {
            enumC0241i6 = EnumC0241i6.TYPE_THIN;
        }
        EnumC0251j6 enumC0251j6 = this.f3124a;
        obj.f11849M = enumC0241i6;
        ?? obj2 = new Object();
        obj2.f3124a = enumC0251j6;
        obj.f11851X = new C0390x6(obj2);
        return new M4.j((n.H0) obj, 0);
    }
}
