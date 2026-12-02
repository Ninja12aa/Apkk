package B0;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class F {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f397a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f398b;

    public /* synthetic */ F(H h6, int i6) {
        this.f397a = i6;
        this.f398b = h6;
    }

    public final void a(e.l lVar) {
        switch (this.f397a) {
            case 0:
                G g6 = (G) this.f398b.f404l0.f24L;
                g6.f402Y.b(g6, g6, null);
                return;
            default:
                G5.i.f("it", lVar);
                H h6 = this.f398b;
                Bundle a6 = ((M0.e) h6.f7217Q.f237M).a("android:support:activity-result");
                if (a6 != null) {
                    e.j jVar = h6.f7221a0;
                    LinkedHashMap linkedHashMap = jVar.f7205b;
                    LinkedHashMap linkedHashMap2 = jVar.f7204a;
                    Bundle bundle = jVar.f7210g;
                    ArrayList<Integer> integerArrayList = a6.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = a6.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ArrayList<String> stringArrayList2 = a6.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        if (stringArrayList2 != null) {
                            jVar.f7207d.addAll(stringArrayList2);
                        }
                        Bundle bundle2 = a6.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        if (bundle2 != null) {
                            bundle.putAll(bundle2);
                        }
                        int size = stringArrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            String str = stringArrayList.get(i6);
                            if (linkedHashMap.containsKey(str)) {
                                Integer num = (Integer) linkedHashMap.remove(str);
                                if (!bundle.containsKey(str)) {
                                    G5.t.a(linkedHashMap2);
                                    linkedHashMap2.remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i6);
                            G5.i.e("rcs[i]", num2);
                            int intValue = num2.intValue();
                            String str2 = stringArrayList.get(i6);
                            G5.i.e("keys[i]", str2);
                            String str3 = str2;
                            linkedHashMap2.put(Integer.valueOf(intValue), str3);
                            jVar.f7205b.put(str3, Integer.valueOf(intValue));
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
