package O2;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class S4 implements A3.d {

    /* renamed from: a, reason: collision with root package name */
    public static final S4 f2616a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final A3.c f2617b = new A3.c("xMin", AbstractC0025m0.u(AbstractC0025m0.s(InterfaceC0344t0.class, new C0315q0(1, EnumC0334s0.zza))));

    /* renamed from: c, reason: collision with root package name */
    public static final A3.c f2618c = new A3.c("yMin", AbstractC0025m0.u(AbstractC0025m0.s(InterfaceC0344t0.class, new C0315q0(2, EnumC0334s0.zza))));

    /* renamed from: d, reason: collision with root package name */
    public static final A3.c f2619d = new A3.c("xMax", AbstractC0025m0.u(AbstractC0025m0.s(InterfaceC0344t0.class, new C0315q0(3, EnumC0334s0.zza))));

    /* renamed from: e, reason: collision with root package name */
    public static final A3.c f2620e = new A3.c("yMax", AbstractC0025m0.u(AbstractC0025m0.s(InterfaceC0344t0.class, new C0315q0(4, EnumC0334s0.zza))));

    /* renamed from: f, reason: collision with root package name */
    public static final A3.c f2621f = new A3.c("confidenceScore", AbstractC0025m0.u(AbstractC0025m0.s(InterfaceC0344t0.class, new C0315q0(5, EnumC0334s0.zza))));

    @Override // A3.a
    public final void a(Object obj, Object obj2) {
        R7 r7 = (R7) obj;
        A3.e eVar = (A3.e) obj2;
        eVar.a(f2617b, r7.f2590a);
        eVar.a(f2618c, r7.f2591b);
        eVar.a(f2619d, r7.f2592c);
        eVar.a(f2620e, r7.f2593d);
        eVar.a(f2621f, r7.f2594e);
    }
}
