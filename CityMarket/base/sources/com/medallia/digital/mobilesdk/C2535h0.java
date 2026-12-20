package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2535h0 implements InterfaceC2533g4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f24792c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C2535h0 f24790a = new C2535h0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final ArrayList<CustomParameter> f24791b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static List<? extends C2523f0> f24793d = new ArrayList();

    private C2535h0() {
    }

    private final void a(CustomParameter customParameter) {
        CustomParameter customParameter2;
        ArrayList<CustomParameter> arrayList = f24791b;
        int size = arrayList.size();
        int i10 = 0;
        do {
            if (i10 >= size) {
                customParameter2 = null;
                break;
            } else {
                customParameter2 = arrayList.get(i10);
                i10++;
            }
        } while (!Intrinsics.a(customParameter2.b(), customParameter.b()));
        CustomParameter customParameter3 = customParameter2;
        if (customParameter3 != null) {
            customParameter3.a(customParameter.c());
        } else {
            f24791b.add(customParameter);
        }
    }

    private final void a(AbstractC2545i4 abstractC2545i4) {
        if (abstractC2545i4 instanceof AbstractC2545i4.b) {
            CustomParameter customParameter = (CustomParameter) CollectionsKt.firstOrNull(f24791b);
            if (customParameter != null) {
                AnalyticsBridge.getInstance().reportSetCustomParameterEvent(customParameter.b());
                return;
            }
            return;
        }
        if (!(abstractC2545i4 instanceof AbstractC2545i4.c) && !Intrinsics.a(abstractC2545i4, AbstractC2545i4.a.f24869a)) {
            throw new NoWhenBranchMatchedException();
        }
        ArrayList<CustomParameter> arrayList = f24791b;
        int iC = p174kotlin.collections.H.c(p174kotlin.collections.q.m(arrayList, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            CustomParameter customParameter2 = arrayList.get(i10);
            i10++;
            CustomParameter customParameter3 = customParameter2;
            Pair pair = new Pair(customParameter3.b(), customParameter3.c());
            linkedHashMap.put(pair.f31174a, pair.f31175b);
        }
        AnalyticsBridge.getInstance().reportSetCustomParametersEvent(linkedHashMap, Intrinsics.a(abstractC2545i4, AbstractC2545i4.a.f24869a));
    }

    private final void a(String str, Object obj) {
        J1.c("Custom Parameter '" + str + "' with the value '" + obj + "' was already set in this session.");
    }

    private final void a(String str, String str2) {
        J1.c(androidx.camera.camera2.pipe.internal.j.n("Custom Parameter '", str, "' of type '", str2, "' is not attached to any form in the Command Center and cannot be set. Please make sure the parameter is attached to a form and try again."));
    }

    private final CustomParameter b(String str, Object obj) {
        CustomParameter customParameter = new CustomParameter();
        if (!customParameter.a(str)) {
            J1.c("name can't be empty");
            return null;
        }
        if (!customParameter.a(obj)) {
            J1.c("Object is not a valid type(String, int, long, double, float, bool)");
            return null;
        }
        if (!f24792c || b(customParameter)) {
            return customParameter;
        }
        String strB = customParameter.b();
        Intrinsics.checkNotNullExpressionValue(strB, "getName(...)");
        String displayString = customParameter.a().toDisplayString();
        Intrinsics.checkNotNullExpressionValue(displayString, "toDisplayString(...)");
        a(strB, displayString);
        return null;
    }

    @NotNull
    public static final C2535h0 b() {
        return f24790a;
    }

    private final boolean b(CustomParameter customParameter) {
        Object next;
        Iterator<T> it = f24793d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C2523f0 c2523f0 = (C2523f0) next;
            if (Intrinsics.a(c2523f0.a(), customParameter.b()) && c2523f0.a(customParameter)) {
                break;
            }
        }
        return ((C2523f0) next) != null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0063  */
    private final void c() {
        boolean z10;
        HashMap<String, CustomParameter> customParametersMap;
        Iterator<CustomParameter> it = f24791b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            CustomParameter next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            CustomParameter customParameter = next;
            CollectorsInfrastructure collectorsInfrastructure = CollectorsInfrastructure.getInstance();
            boolean z11 = true;
            if (collectorsInfrastructure == null || (customParametersMap = collectorsInfrastructure.getCustomParametersMap()) == null || !customParametersMap.containsKey(customParameter.b())) {
                z10 = false;
            } else {
                CustomParameter customParameter2 = customParametersMap.get(customParameter.b());
                if (Intrinsics.a(customParameter.c(), customParameter2 != null ? customParameter2.c() : null)) {
                    C2535h0 c2535h0 = f24790a;
                    String strB = customParameter.b();
                    Intrinsics.checkNotNullExpressionValue(strB, "getName(...)");
                    c2535h0.a(strB, customParameter.c());
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (!f24792c || b(customParameter)) {
                z11 = z10;
            } else {
                String strB2 = customParameter.b();
                Intrinsics.checkNotNullExpressionValue(strB2, "getName(...)");
                String displayString = customParameter.a().toDisplayString();
                Intrinsics.checkNotNullExpressionValue(displayString, "toDisplayString(...)");
                a(strB2, displayString);
            }
            if (z11) {
                it.remove();
            }
        }
    }

    private final void d() {
        ArrayList<CustomParameter> arrayList = f24791b;
        StringBuilder sb2 = new StringBuilder(p183l7.i.h("Set ", arrayList.size(), " custom parameters successfully\n"));
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append(f24791b.get(i10).e());
            sb2.append("\n");
        }
        J1.e(sb2.toString());
    }

    public final void a() {
        if (CollectorsInfrastructure.getInstance() != null && CollectorsInfrastructure.getInstance().isInitialized()) {
            CollectorsInfrastructure.getInstance().customParametersCollector.j();
            J1.e("Cleared custom parameters");
        }
        if (C2638z3.b().a(C2638z3.a.CUSTOM_PARAMETERS)) {
            J1.e("Cleared custom parameters from storage");
        } else {
            J1.c("Failed to clear custom parameters - storage is not initiated");
        }
    }

    public final void a(@Nullable String str, @Nullable Object obj, boolean z10) {
        CustomParameter customParameterB = b(str, obj);
        if (customParameterB != null) {
            C2535h0 c2535h0 = f24790a;
            c2535h0.a(customParameterB);
            c2535h0.a(z10, AbstractC2545i4.b.f24870a);
        }
    }

    public final void a(@Nullable HashMap<String, Object> map, boolean z10) {
        if (map == null || map.isEmpty()) {
            J1.c("Hashmap is not valid");
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            CustomParameter customParameterB = b(entry.getKey(), entry.getValue());
            if (customParameterB != null) {
                f24790a.a(customParameterB);
            }
        }
        a(z10, AbstractC2545i4.c.f24871a);
    }

    public final void a(boolean z10, @NotNull AbstractC2545i4 caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        ArrayList<CustomParameter> arrayList = f24791b;
        if (arrayList.isEmpty() || CollectorsInfrastructure.getInstance() == null || !CollectorsInfrastructure.getInstance().isInitialized() || !z10) {
            return;
        }
        c();
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator<CustomParameter> it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            CustomParameter next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            CollectorsInfrastructure.getInstance().customParametersCollector.a(next);
        }
        a(caller);
        d();
        f24791b.clear();
    }

    public final void a(boolean z10, @NotNull List<? extends C2523f0> attachedCustomParams) {
        Intrinsics.checkNotNullParameter(attachedCustomParams, "attachedCustomParams");
        f24792c = z10;
        f24793d = attachedCustomParams;
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        J1.a("CustomParameters");
        a();
        f24791b.clear();
    }
}
