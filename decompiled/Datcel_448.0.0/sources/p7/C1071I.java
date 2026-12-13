package p7;

import a1.C0355g;
import android.content.Context;
import android.util.Log;
import c0.InterfaceC0494h;
import f0.C0714d;
import f0.C0718h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o4.C1035e;
import x7.C1502k;

/* renamed from: p7.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1071I implements V6.b, InterfaceC1082f {

    /* renamed from: a, reason: collision with root package name */
    public Context f15006a;

    /* renamed from: b, reason: collision with root package name */
    public C1035e f15007b;

    /* renamed from: c, reason: collision with root package name */
    public final C0355g f15008c = new C0355g(29);

    public static final Object p(C1071I c1071i, String str, String str2, B7.i iVar) {
        c1071i.getClass();
        C0714d c0714d = new C0714d(str);
        Context context = c1071i.f15006a;
        if (context != null) {
            Object c3 = AbstractC1072J.a(context).c(new C0718h(new C1086j(c0714d, str2, null), null), iVar);
            return c3 == A7.a.f168a ? c3 : C1502k.f17666a;
        }
        kotlin.jvm.internal.k.k("context");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00c7, code lost:
    
        if (r13 == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00c9, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0081, code lost:
    
        if (r13 == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00c7 -> B:11:0x00ca). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object q(C1071I c1071i, List list, B7.c cVar) {
        u uVar;
        int i9;
        Set g02;
        Map linkedHashMap;
        Set set;
        Map map;
        Set set2;
        int i10;
        Iterator it;
        Object c3;
        c1071i.getClass();
        if (cVar instanceof u) {
            uVar = (u) cVar;
            int i11 = uVar.f15084u;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                uVar.f15084u = i11 - Integer.MIN_VALUE;
                Object obj = uVar.f15082f;
                A7.a aVar = A7.a.f168a;
                i9 = uVar.f15084u;
                if (i9 != 0) {
                    p8.a.B(obj);
                    g02 = list != null ? y7.g.g0(list) : null;
                    linkedHashMap = new LinkedHashMap();
                    uVar.f15077a = g02;
                    uVar.f15078b = linkedHashMap;
                    uVar.f15084u = 1;
                    Context context = c1071i.f15006a;
                    if (context == null) {
                        kotlin.jvm.internal.k.k("context");
                        throw null;
                    }
                    obj = T7.t.c(new androidx.lifecycle.G(((InterfaceC0494h) AbstractC1072J.a(context).f9048b).getData(), 24), uVar);
                } else if (i9 == 1) {
                    linkedHashMap = uVar.f15078b;
                    g02 = uVar.f15077a;
                    p8.a.B(obj);
                } else {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = uVar.f15081e;
                    C0714d c0714d = uVar.f15080d;
                    it = uVar.f15079c;
                    map = uVar.f15078b;
                    set2 = uVar.f15077a;
                    p8.a.B(obj);
                    if (AbstractC1072J.b(c0714d.f11921a, obj, set2) && (c3 = AbstractC1072J.c(obj, c1071i.f15008c)) != null) {
                        map.put(c0714d.f11921a, c3);
                    }
                    if (it.hasNext()) {
                        return map;
                    }
                    c0714d = (C0714d) it.next();
                    uVar.f15077a = set2;
                    uVar.f15078b = map;
                    uVar.f15079c = it;
                    uVar.f15080d = c0714d;
                    uVar.f15081e = i10;
                    uVar.f15084u = 2;
                    Context context2 = c1071i.f15006a;
                    if (context2 == null) {
                        kotlin.jvm.internal.k.k("context");
                        throw null;
                    }
                    obj = T7.t.c(new C1090n(((InterfaceC0494h) AbstractC1072J.a(context2).f9048b).getData(), c0714d, 3), uVar);
                }
                set = (Set) obj;
                if (set != null) {
                    return linkedHashMap;
                }
                map = linkedHashMap;
                set2 = g02;
                i10 = 0;
                it = set.iterator();
                if (it.hasNext()) {
                }
            }
        }
        uVar = new u(c1071i, cVar);
        Object obj2 = uVar.f15082f;
        A7.a aVar2 = A7.a.f168a;
        i9 = uVar.f15084u;
        if (i9 != 0) {
        }
        set = (Set) obj2;
        if (set != null) {
        }
    }

    @Override // p7.InterfaceC1082f
    public final void a(String str, List list, C1083g c1083g) {
        Q7.E.t(new C1064B(this, str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu".concat(this.f15008c.c(list)), null));
    }

    @Override // p7.InterfaceC1082f
    public final List b(List list, C1083g c1083g) {
        return y7.g.c0(((Map) Q7.E.t(new t(this, list, null))).keySet());
    }

    @Override // p7.InterfaceC1082f
    public final Map c(List list, C1083g c1083g) {
        return (Map) Q7.E.t(new C1087k(this, list, null));
    }

    @Override // p7.InterfaceC1082f
    public final void d(String str, String str2, C1083g c1083g) {
        Q7.E.t(new C1070H(this, str, str2, null));
    }

    @Override // p7.InterfaceC1082f
    public final void e(String str, boolean z8, C1083g c1083g) {
        Q7.E.t(new C1063A(str, this, z8, null));
    }

    @Override // p7.InterfaceC1082f
    public final Boolean f(String str, C1083g c1083g) {
        kotlin.jvm.internal.r rVar = new kotlin.jvm.internal.r();
        Q7.E.t(new C1091o(str, this, rVar, null));
        return (Boolean) rVar.f13730a;
    }

    @Override // p7.InterfaceC1082f
    public final String g(String str, C1083g c1083g) {
        kotlin.jvm.internal.r rVar = new kotlin.jvm.internal.r();
        Q7.E.t(new w(str, this, rVar, null));
        return (String) rVar.f13730a;
    }

    @Override // p7.InterfaceC1082f
    public final ArrayList h(String str, C1083g c1083g) {
        List list;
        String g2 = g(str, c1083g);
        if (g2 == null || P7.p.D(g2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!") || !P7.p.D(g2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") || (list = (List) AbstractC1072J.c(g2, this.f15008c)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof String) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p7.InterfaceC1082f
    public final void i(String str, long j9, C1083g c1083g) {
        Q7.E.t(new C1069G(str, this, j9, null));
    }

    @Override // p7.InterfaceC1082f
    public final void j(String str, String str2, C1083g c1083g) {
        Q7.E.t(new C1067E(this, str, str2, null));
    }

    @Override // p7.InterfaceC1082f
    public final Double k(String str, C1083g c1083g) {
        kotlin.jvm.internal.r rVar = new kotlin.jvm.internal.r();
        Q7.E.t(new C1093q(str, this, rVar, null));
        return (Double) rVar.f13730a;
    }

    @Override // p7.InterfaceC1082f
    public final C1076N l(String str, C1083g c1083g) {
        String g2 = g(str, c1083g);
        if (g2 != null) {
            return P7.p.D(g2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!") ? new C1076N(g2, EnumC1074L.f15013d) : P7.p.D(g2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") ? new C1076N(null, EnumC1074L.f15012c) : new C1076N(null, EnumC1074L.f15014e);
        }
        return null;
    }

    @Override // p7.InterfaceC1082f
    public final void m(String str, double d4, C1083g c1083g) {
        Q7.E.t(new C1066D(str, this, d4, null));
    }

    @Override // p7.InterfaceC1082f
    public final Long n(String str, C1083g c1083g) {
        kotlin.jvm.internal.r rVar = new kotlin.jvm.internal.r();
        Q7.E.t(new s(str, this, rVar, null));
        return (Long) rVar.f13730a;
    }

    @Override // p7.InterfaceC1082f
    public final void o(List list, C1083g c1083g) {
        Q7.E.t(new C1085i(this, list, null));
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a binding) {
        kotlin.jvm.internal.k.f(binding, "binding");
        Z6.f fVar = binding.f7108c;
        kotlin.jvm.internal.k.e(fVar, "getBinaryMessenger(...)");
        Context context = binding.f7106a;
        kotlin.jvm.internal.k.e(context, "getApplicationContext(...)");
        this.f15006a = context;
        try {
            InterfaceC1082f.f15030q.getClass();
            C1081e.b(fVar, this, "data_store");
            this.f15007b = new C1035e(fVar, context, this.f15008c);
        } catch (Exception e9) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e9);
        }
        new C1077a().onAttachedToEngine(binding);
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a binding) {
        kotlin.jvm.internal.k.f(binding, "binding");
        Z6.f fVar = binding.f7108c;
        kotlin.jvm.internal.k.e(fVar, "getBinaryMessenger(...)");
        InterfaceC1082f.f15030q.getClass();
        C1081e.b(fVar, null, "data_store");
        C1035e c1035e = this.f15007b;
        if (c1035e != null) {
            C1081e.b((Z6.f) c1035e.f14637a, null, "shared_preferences");
        }
        this.f15007b = null;
    }
}
