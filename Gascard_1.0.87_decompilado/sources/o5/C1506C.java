package o5;

import O2.J7;
import P5.AbstractC0603x;
import android.content.Context;
import android.util.Log;
import c5.InterfaceC0783a;
import g5.InterfaceC1012f;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.sentry.C1174q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import s0.InterfaceC1650h;
import s5.C1686n;
import t5.AbstractC1729h;
import w5.EnumC1877a;
import x5.AbstractC1903c;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1506C implements InterfaceC0783a, InterfaceC1517f {

    /* renamed from: H, reason: collision with root package name */
    public Context f12233H;

    /* renamed from: L, reason: collision with root package name */
    public e3.m f12234L;

    /* renamed from: M, reason: collision with root package name */
    public final N2.u f12235M = new Object();

    public static final Object g(C1506C c1506c, String str, String str2, AbstractC1907g abstractC1907g) {
        v0.c cVar = new v0.c(str);
        Context context = c1506c.f12233H;
        if (context != null) {
            Object g6 = ((C1174q) AbstractC1507D.a(context)).g(new v0.b(new C1521j(cVar, str2, null), null, 1), abstractC1907g);
            if (g6 == EnumC1877a.COROUTINE_SUSPENDED) {
                return g6;
            }
            return C1686n.f12852a;
        }
        G5.i.i("context");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00c8, code lost:
    
        if (r13 == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ca, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
    
        if (r13 == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00c8 -> B:11:0x00cb). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object h(C1506C c1506c, List list, AbstractC1903c abstractC1903c) {
        C1528q c1528q;
        int i6;
        Set set;
        Map linkedHashMap;
        Set set2;
        Map map;
        Set set3;
        int i7;
        Iterator it;
        Object c6;
        if (abstractC1903c instanceof C1528q) {
            c1528q = (C1528q) abstractC1903c;
            int i8 = c1528q.f12292d0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c1528q.f12292d0 = i8 - Integer.MIN_VALUE;
                Object obj = c1528q.f12290b0;
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                i6 = c1528q.f12292d0;
                if (i6 == 0) {
                    if (i6 != 1) {
                        if (i6 == 2) {
                            i7 = c1528q.f12289a0;
                            v0.c cVar = c1528q.f12288Z;
                            it = c1528q.f12287Y;
                            map = c1528q.f12286X;
                            set3 = c1528q.f12285Q;
                            J7.b(obj);
                            if (AbstractC1507D.b(cVar.f13689a, obj, set3) && (c6 = AbstractC1507D.c(obj, c1506c.f12235M)) != null) {
                                map.put(cVar.f13689a, c6);
                            }
                            if (!it.hasNext()) {
                                cVar = (v0.c) it.next();
                                c1528q.f12285Q = set3;
                                c1528q.f12286X = map;
                                c1528q.f12287Y = it;
                                c1528q.f12288Z = cVar;
                                c1528q.f12289a0 = i7;
                                c1528q.f12292d0 = 2;
                                Context context = c1506c.f12233H;
                                if (context != null) {
                                    obj = S5.t.c(new C1524m(((InterfaceC1650h) ((C1174q) AbstractC1507D.a(context)).f10241H).M(), cVar, 3), c1528q);
                                } else {
                                    G5.i.i("context");
                                    throw null;
                                }
                            } else {
                                return map;
                            }
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        linkedHashMap = c1528q.f12286X;
                        set = c1528q.f12285Q;
                        J7.b(obj);
                    }
                } else {
                    J7.b(obj);
                    if (list != null) {
                        set = AbstractC1729h.A(list);
                    } else {
                        set = null;
                    }
                    linkedHashMap = new LinkedHashMap();
                    c1528q.f12285Q = set;
                    c1528q.f12286X = linkedHashMap;
                    c1528q.f12292d0 = 1;
                    Context context2 = c1506c.f12233H;
                    if (context2 != null) {
                        obj = S5.t.c(new io.flutter.plugin.editing.a(10, ((InterfaceC1650h) ((C1174q) AbstractC1507D.a(context2)).f10241H).M()), c1528q);
                    } else {
                        G5.i.i("context");
                        throw null;
                    }
                }
                set2 = (Set) obj;
                if (set2 == null) {
                    map = linkedHashMap;
                    set3 = set;
                    i7 = 0;
                    it = set2.iterator();
                    if (!it.hasNext()) {
                    }
                } else {
                    return linkedHashMap;
                }
            }
        }
        c1528q = new C1528q(c1506c, abstractC1903c);
        Object obj2 = c1528q.f12290b0;
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = c1528q.f12292d0;
        if (i6 == 0) {
        }
        set2 = (Set) obj2;
        if (set2 == null) {
        }
    }

    @Override // o5.InterfaceC1517f
    public final C1511H a(String str, C1518g c1518g) {
        String s6 = s(str, c1518g);
        if (s6 == null) {
            return null;
        }
        if (O5.p.g(s6, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
            return new C1511H(s6, EnumC1509F.JSON_ENCODED);
        }
        if (O5.p.g(s6, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
            return new C1511H(null, EnumC1509F.PLATFORM_ENCODED);
        }
        return new C1511H(null, EnumC1509F.UNEXPECTED_STRING);
    }

    @Override // o5.InterfaceC1517f
    public final void b(List list, C1518g c1518g) {
        AbstractC0603x.k(new C1520i(this, list, null, 0));
    }

    @Override // o5.InterfaceC1517f
    public final void c(String str, double d6, C1518g c1518g) {
        AbstractC0603x.k(new z(str, this, d6, null));
    }

    @Override // o5.InterfaceC1517f
    public final void d(String str, String str2, C1518g c1518g) {
        AbstractC0603x.k(new x(this, str, str2, null, 1));
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    @Override // o5.InterfaceC1517f
    public final Long e(String str, C1518g c1518g) {
        ?? obj = new Object();
        AbstractC0603x.k(new C1525n(str, this, obj, null, 2));
        return (Long) obj.f11428H;
    }

    @Override // o5.InterfaceC1517f
    public final void f(String str, long j, C1518g c1518g) {
        AbstractC0603x.k(new C1505B(str, this, j, null));
    }

    @Override // o5.InterfaceC1517f
    public final List i(List list, C1518g c1518g) {
        return AbstractC1729h.x(((Map) AbstractC0603x.k(new C1520i(this, list, null, 2))).keySet());
    }

    @Override // o5.InterfaceC1517f
    public final void j(String str, String str2, C1518g c1518g) {
        AbstractC0603x.k(new x(this, str, str2, null, 2));
    }

    @Override // o5.InterfaceC1517f
    public final Map l(List list, C1518g c1518g) {
        return (Map) AbstractC0603x.k(new C1520i(this, list, null, 1));
    }

    @Override // o5.InterfaceC1517f
    public final void m(String str, List list, C1518g c1518g) {
        AbstractC0603x.k(new x(this, str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu".concat(this.f12235M.b(list)), null, 0));
    }

    @Override // o5.InterfaceC1517f
    public final void o(String str, boolean z3, C1518g c1518g) {
        AbstractC0603x.k(new w(str, this, z3, null));
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        G5.i.f("binding", flutterPlugin$FlutterPluginBinding);
        InterfaceC1012f interfaceC1012f = flutterPlugin$FlutterPluginBinding.f7746b;
        G5.i.e("getBinaryMessenger(...)", interfaceC1012f);
        Context context = flutterPlugin$FlutterPluginBinding.f7745a;
        G5.i.e("getApplicationContext(...)", context);
        this.f12233H = context;
        try {
            InterfaceC1517f.f12251U.getClass();
            C1516e.b(interfaceC1012f, this, "data_store");
            this.f12234L = new e3.m(interfaceC1012f, context, this.f12235M);
        } catch (Exception e5) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e5);
        }
        new C1512a().onAttachedToEngine(flutterPlugin$FlutterPluginBinding);
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        G5.i.f("binding", flutterPlugin$FlutterPluginBinding);
        InterfaceC1012f interfaceC1012f = flutterPlugin$FlutterPluginBinding.f7746b;
        G5.i.e("getBinaryMessenger(...)", interfaceC1012f);
        InterfaceC1517f.f12251U.getClass();
        C1516e.b(interfaceC1012f, null, "data_store");
        e3.m mVar = this.f12234L;
        if (mVar != null) {
            C1516e.b((InterfaceC1012f) mVar.f7337M, null, "shared_preferences");
        }
        this.f12234L = null;
    }

    @Override // o5.InterfaceC1517f
    public final ArrayList p(String str, C1518g c1518g) {
        List list;
        String s6 = s(str, c1518g);
        if (s6 != null && !O5.p.g(s6, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!") && O5.p.g(s6, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") && (list = (List) AbstractC1507D.c(s6, this.f12235M)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof String) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    @Override // o5.InterfaceC1517f
    public final Double q(String str, C1518g c1518g) {
        ?? obj = new Object();
        AbstractC0603x.k(new C1525n(str, this, obj, null, 1));
        return (Double) obj.f11428H;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    @Override // o5.InterfaceC1517f
    public final Boolean r(String str, C1518g c1518g) {
        ?? obj = new Object();
        AbstractC0603x.k(new C1525n(str, this, obj, null, 0));
        return (Boolean) obj.f11428H;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    @Override // o5.InterfaceC1517f
    public final String s(String str, C1518g c1518g) {
        ?? obj = new Object();
        AbstractC0603x.k(new C1525n(str, this, obj, null, 3));
        return (String) obj.f11428H;
    }
}
