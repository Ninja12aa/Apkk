package e7;

import X4.AbstractC0315o;
import Y4.C0329g;
import Y4.C0331i;
import java.util.HashMap;
import java.util.Map;

/* renamed from: e7.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0700l implements InterfaceC0688A, InterfaceC0708u {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f11801a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f11802b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f11803c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f11804d = new HashMap();

    public static C0331i c(C0702n c0702n) {
        AbstractC0315o a2 = C0699k.a(c0702n);
        if (a2 == null) {
            throw new H5.a("No user is signed in");
        }
        HashMap hashMap = f11801a;
        if (hashMap.get(c0702n.f11806a) == null) {
            hashMap.put(c0702n.f11806a, new HashMap());
        }
        Map map = (Map) hashMap.get(c0702n.f11806a);
        C0329g c0329g = (C0329g) a2;
        if (map.get(c0329g.f7966b.f7952a) == null) {
            map.put(c0329g.f7966b.f7952a, new C0331i(c0329g));
        }
        return (C0331i) map.get(c0329g.f7966b.f7952a);
    }
}
