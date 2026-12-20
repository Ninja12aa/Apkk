package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Regex;
import p174kotlin.text.StringsKt;
import p174kotlin.text.StringsKt__StringsKt;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2633y3 implements F2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Map<String, CustomParameter> f25510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private MDFormComponent<?> f25511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private Q f25512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private List<? extends MDFormComponent<?>> f25513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private Object f25514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private Object f25515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final ArrayDeque<List<Boolean>> f25516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private List<Boolean> f25517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f25518i;

    /* JADX WARN: Multi-variable type inference failed */
    public C2633y3() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2633y3(@NotNull Map<String, ? extends CustomParameter> customParameters) {
        Intrinsics.checkNotNullParameter(customParameters, "customParameters");
        this.f25510a = customParameters;
        this.f25513d = EmptyList.f31207a;
        this.f25516g = new ArrayDeque<>();
        this.f25517h = new ArrayList();
        this.f25518i = true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C2633y3(Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            map = CollectorsInfrastructure.getInstance().getCustomParametersMap();
            Intrinsics.checkNotNullExpressionValue(map, "getCustomParametersMap(...)");
        }
        this(map);
    }

    private final void a(Function0<Boolean> function0) {
        Boolean boolInvoke = function0.invoke();
        boolInvoke.getClass();
        this.f25517h.add(boolInvoke);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(C2633y3 c2633y3) {
        Object obj = c2633y3.f25514e;
        String string = obj != null ? obj.toString() : null;
        Object obj2 = c2633y3.f25515f;
        String string2 = obj2 != null ? obj2.toString() : null;
        if (string == null || string2 == null) {
            return false;
        }
        return new Regex(string2).c(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(C2633y3 c2633y3) {
        Iterable iterable;
        Iterable iterableSplit$default;
        String string;
        Object obj = c2633y3.f25514e;
        if (obj instanceof List) {
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            iterable = (List) obj;
        } else {
            iterable = EmptyList.f31207a;
        }
        Object obj2 = c2633y3.f25515f;
        if (obj2 == null || (string = obj2.toString()) == null || (iterableSplit$default = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null)) == null) {
            iterableSplit$default = EmptyList.f31207a;
        }
        return !CollectionsKt.L(iterable, CollectionsKt.l0(iterableSplit$default)).isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(C2633y3 c2633y3) {
        String string;
        String string2;
        Object obj = c2633y3.f25514e;
        Double dE = null;
        Double dE2 = (obj == null || (string2 = obj.toString()) == null) ? null : p174kotlin.text.m.e(string2);
        Object obj2 = c2633y3.f25515f;
        if (obj2 != null && (string = obj2.toString()) != null) {
            dE = p174kotlin.text.m.e(string);
        }
        return (dE2 == null || dE == null || dE2.doubleValue() >= dE.doubleValue()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(C2633y3 c2633y3) {
        String strN;
        Object obj = c2633y3.f25514e;
        String string = null;
        List list = obj instanceof List ? (List) obj : null;
        if (list == null || (strN = CollectionsKt.N(list, ",", null, null, 0, null, 62)) == null) {
            Object obj2 = c2633y3.f25514e;
            if (obj2 != null) {
                string = obj2.toString();
            }
        } else {
            string = strN;
        }
        return true ^ (string == null || string.length() == 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(C2633y3 c2633y3) {
        String strN;
        Object obj = c2633y3.f25514e;
        String string = null;
        List list = obj instanceof List ? (List) obj : null;
        if (list == null || (strN = CollectionsKt.N(list, ",", null, null, 0, null, 62)) == null) {
            Object obj2 = c2633y3.f25514e;
            if (obj2 != null) {
                string = obj2.toString();
            }
        } else {
            string = strN;
        }
        return string == null || string.length() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(C2633y3 c2633y3) {
        String string;
        Object obj = c2633y3.f25514e;
        List list = obj instanceof List ? (List) obj : null;
        if (list == null || (string = CollectionsKt.N(list, ",", null, null, 0, null, 62)) == null) {
            Object obj2 = c2633y3.f25514e;
            string = obj2 != null ? obj2.toString() : null;
        }
        Object obj3 = c2633y3.f25515f;
        String string2 = obj3 != null ? obj3.toString() : null;
        if (string == null || string2 == null) {
            return false;
        }
        return string2.equalsIgnoreCase(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(C2633y3 c2633y3) {
        String string;
        Object obj = c2633y3.f25514e;
        List list = obj instanceof List ? (List) obj : null;
        if (list == null || (string = CollectionsKt.N(list, ",", null, null, 0, null, 62)) == null) {
            Object obj2 = c2633y3.f25514e;
            string = obj2 != null ? obj2.toString() : null;
        }
        Object obj3 = c2633y3.f25515f;
        String string2 = obj3 != null ? obj3.toString() : null;
        return (string == null || string.length() == 0 || string2 == null || string2.equalsIgnoreCase(string)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(C2633y3 c2633y3) {
        Object obj = c2633y3.f25514e;
        Object obj2 = c2633y3.f25515f;
        String string = obj2 != null ? obj2.toString() : null;
        if (obj == null || string == null) {
            return false;
        }
        if (!(obj instanceof List)) {
            return StringsKt.B(obj.toString(), string, true);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String string2 = next != null ? next.toString() : null;
            if (string2 != null) {
                arrayList.add(string2);
            }
        }
        List listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null);
        ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList2.add(StringsKt.X((String) it2.next()).toString());
        }
        if (arrayList2.isEmpty()) {
            return true;
        }
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj3 = arrayList2.get(i10);
            i10++;
            String str = (String) obj3;
            if (!arrayList.isEmpty()) {
                int size2 = arrayList.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj4 = arrayList.get(i11);
                    i11++;
                    if (p174kotlin.text.n.j((String) obj4, str, true)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(C2633y3 c2633y3) {
        String string;
        Object obj = c2633y3.f25514e;
        List list = obj instanceof List ? (List) obj : null;
        if (list == null || (string = CollectionsKt.N(list, ",", null, null, 0, null, 62)) == null) {
            Object obj2 = c2633y3.f25514e;
            string = obj2 != null ? obj2.toString() : null;
        }
        Object obj3 = c2633y3.f25515f;
        String string2 = obj3 != null ? obj3.toString() : null;
        return (string == null || string.length() == 0 || string2 == null || StringsKt.B(string, string2, true)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(C2633y3 c2633y3) {
        Object obj = c2633y3.f25514e;
        String string = obj != null ? obj.toString() : null;
        Object obj2 = c2633y3.f25515f;
        String string2 = obj2 != null ? obj2.toString() : null;
        if (string == null || string2 == null) {
            return false;
        }
        return p174kotlin.text.n.q(string, string2, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(C2633y3 c2633y3) {
        Object obj = c2633y3.f25514e;
        String string = obj != null ? obj.toString() : null;
        Object obj2 = c2633y3.f25515f;
        String string2 = obj2 != null ? obj2.toString() : null;
        if (string == null || string2 == null) {
            return false;
        }
        return p174kotlin.text.n.i(string, string2, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(C2633y3 c2633y3) {
        String string;
        String string2;
        Object obj = c2633y3.f25514e;
        Double dE = null;
        Double dE2 = (obj == null || (string2 = obj.toString()) == null) ? null : p174kotlin.text.m.e(string2);
        Object obj2 = c2633y3.f25515f;
        if (obj2 != null && (string = obj2.toString()) != null) {
            dE = p174kotlin.text.m.e(string);
        }
        return (dE2 == null || dE == null || dE2.doubleValue() <= dE.doubleValue()) ? false : true;
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull A3 node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.f25515f = node.a();
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull P node) {
        Object next;
        Intrinsics.checkNotNullParameter(node, "node");
        Iterator<T> it = this.f25513d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((MDFormComponent) next).getComponentId() != node.a().intValue());
        MDFormComponent mDFormComponent = (MDFormComponent) next;
        if (mDFormComponent != null) {
            this.f25514e = mDFormComponent.getSubmittedValue$MedalliaDigitalSDK_release();
            return;
        }
        J1.c("Could not find component with id " + node.a() + " in the provided components.");
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull AbstractC2500b1.a node) {
        boolean z10;
        Intrinsics.checkNotNullParameter(node, "node");
        if (this.f25518i) {
            List<Boolean> list = this.f25517h;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((Boolean) it.next()).booleanValue()) {
                            z10 = false;
                        }
                    }
                }
            }
            z10 = true;
        } else {
            z10 = false;
        }
        this.f25518i = z10;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull AbstractC2500b1.b node) {
        boolean z10;
        Intrinsics.checkNotNullParameter(node, "node");
        if (this.f25518i) {
            List<Boolean> list = this.f25517h;
            if ((list instanceof Collection) && list.isEmpty()) {
                z10 = false;
            } else {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((Boolean) it.next()).booleanValue()) {
                        z10 = true;
                    }
                }
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f25518i = z10;
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull C2506c1 node) {
        Intrinsics.checkNotNullParameter(node, "node");
        ArrayList arrayList = new ArrayList();
        this.f25517h = arrayList;
        this.f25516g.addFirst(arrayList);
        for (Q q10 : node.c()) {
            if (!(q10 instanceof C2550j3) && !(q10 instanceof C2506c1)) {
                J1.c("GroupRuleNode can only contain RuleNode or GroupRuleNode.");
                return;
            }
            q10.a(this);
        }
        this.f25517h = this.f25516g.removeFirst();
        node.d().a(this);
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull C2517e0 node) {
        Object objC;
        Intrinsics.checkNotNullParameter(node, "node");
        CustomParameter customParameter = this.f25510a.get(node.a());
        if (customParameter == null || (objC = customParameter.c()) == null) {
            return;
        }
        this.f25514e = objC;
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull C2550j3 node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (this.f25516g.isEmpty()) {
            J1.c("RuleNode should only be visited within a GroupRuleNode context.");
            return;
        }
        node.d().a(this);
        node.f().a(this);
        node.e().a(this);
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull AbstractC2556k3.a node) {
        Intrinsics.checkNotNullParameter(node, "node");
        a(new Q4(this, 1));
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull AbstractC2556k3.c node) {
        Intrinsics.checkNotNullParameter(node, "node");
        a(new Q4(this, 2));
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull AbstractC2556k3.d node) {
        Intrinsics.checkNotNullParameter(node, "node");
        a(new Q4(this, 0));
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull AbstractC2556k3.e node) {
        Intrinsics.checkNotNullParameter(node, "node");
        a(new P4(this, 2));
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull AbstractC2556k3.f node) {
        Intrinsics.checkNotNullParameter(node, "node");
        a(new O4(this, 1));
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull AbstractC2556k3.g node) {
        Intrinsics.checkNotNullParameter(node, "node");
        a(new P4(this, 1));
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull AbstractC2556k3.h node) {
        Intrinsics.checkNotNullParameter(node, "node");
        a(new Q4(this, 3));
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull AbstractC2556k3.i node) {
        Intrinsics.checkNotNullParameter(node, "node");
        a(new O4(this, 2));
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull AbstractC2556k3.j node) {
        Intrinsics.checkNotNullParameter(node, "node");
        a(new O4(this, 0));
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull AbstractC2556k3.k node) {
        Intrinsics.checkNotNullParameter(node, "node");
        a(new P4(this, 3));
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull AbstractC2556k3.l node) {
        Intrinsics.checkNotNullParameter(node, "node");
        a(new O4(this, 3));
    }

    @Override // com.medallia.digital.mobilesdk.F2
    public void a(@NotNull AbstractC2556k3.m node) {
        Intrinsics.checkNotNullParameter(node, "node");
        a(new P4(this, 0));
    }

    public final boolean a(@NotNull MDFormComponent<?> component, @NotNull List<? extends MDFormComponent<?>> allComponents) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(allComponents, "allComponents");
        this.f25518i = true;
        this.f25511b = component;
        ArrayList arrayList = new ArrayList();
        for (Object obj : allComponents) {
            MDFormComponent mDFormComponent = (MDFormComponent) obj;
            MDFormComponent<?> mDFormComponent2 = this.f25511b;
            if (mDFormComponent2 == null || mDFormComponent.getComponentId() != mDFormComponent2.getComponentId()) {
                arrayList.add(obj);
            }
        }
        this.f25513d = arrayList;
        MDFormComponent<?> mDFormComponent3 = this.f25511b;
        Q conditions$MedalliaDigitalSDK_release = mDFormComponent3 != null ? mDFormComponent3.getConditions$MedalliaDigitalSDK_release() : null;
        this.f25512c = conditions$MedalliaDigitalSDK_release;
        if (conditions$MedalliaDigitalSDK_release == null) {
            return this.f25518i;
        }
        conditions$MedalliaDigitalSDK_release.a(this);
        this.f25511b = null;
        this.f25513d = EmptyList.f31207a;
        this.f25512c = null;
        this.f25517h.clear();
        this.f25516g.clear();
        return this.f25518i;
    }
}
