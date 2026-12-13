package f;

import android.os.Bundle;
import g.InterfaceC0727b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import l0.AbstractActivityC0918A;
import l0.C0967z;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements InterfaceC0727b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11852a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0918A f11853b;

    public /* synthetic */ h(AbstractActivityC0918A abstractActivityC0918A, int i9) {
        this.f11852a = i9;
        this.f11853b = abstractActivityC0918A;
    }

    @Override // g.InterfaceC0727b
    public final void a(l it) {
        switch (this.f11852a) {
            case 0:
                kotlin.jvm.internal.k.f(it, "it");
                AbstractActivityC0918A abstractActivityC0918A = this.f11853b;
                Bundle c3 = ((O1.e) abstractActivityC0918A.f11874d.f3032d).c("android:support:activity-result");
                if (c3 != null) {
                    k kVar = abstractActivityC0918A.f11878u;
                    kVar.getClass();
                    ArrayList<Integer> integerArrayList = c3.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = c3.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ArrayList<String> stringArrayList2 = c3.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        if (stringArrayList2 != null) {
                            kVar.f11862d.addAll(stringArrayList2);
                        }
                        Bundle bundle = c3.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        Bundle bundle2 = kVar.f11865g;
                        if (bundle != null) {
                            bundle2.putAll(bundle);
                        }
                        int size = stringArrayList.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            String str = stringArrayList.get(i9);
                            LinkedHashMap linkedHashMap = kVar.f11860b;
                            boolean containsKey = linkedHashMap.containsKey(str);
                            LinkedHashMap linkedHashMap2 = kVar.f11859a;
                            if (containsKey) {
                                Integer num = (Integer) linkedHashMap.remove(str);
                                if (!bundle2.containsKey(str)) {
                                    kotlin.jvm.internal.v.a(linkedHashMap2);
                                    linkedHashMap2.remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i9);
                            kotlin.jvm.internal.k.e(num2, "get(...)");
                            int intValue = num2.intValue();
                            String str2 = stringArrayList.get(i9);
                            kotlin.jvm.internal.k.e(str2, "get(...)");
                            String str3 = str2;
                            linkedHashMap2.put(Integer.valueOf(intValue), str3);
                            linkedHashMap.put(str3, Integer.valueOf(intValue));
                        }
                        break;
                    }
                }
                break;
            default:
                C0967z c0967z = (C0967z) this.f11853b.f13732F.f8065b;
                c0967z.f14016e.b(c0967z, c0967z, null);
                break;
        }
    }
}
