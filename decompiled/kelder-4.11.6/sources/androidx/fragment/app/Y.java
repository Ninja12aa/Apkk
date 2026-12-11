package androidx.fragment.app;

import android.util.Log;
import g.C1330a;
import g.InterfaceC1331b;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class Y implements InterfaceC1331b {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f5892S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ j0 f5893T;

    public /* synthetic */ Y(j0 j0Var, int i5) {
        this.f5892S = i5;
        this.f5893T = j0Var;
    }

    @Override // g.InterfaceC1331b
    public final void a(Object obj) {
        switch (this.f5892S) {
            case 0:
                Map map = (Map) obj;
                String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    iArr[i5] = ((Boolean) arrayList.get(i5)).booleanValue() ? 0 : -1;
                }
                j0 j0Var = this.f5893T;
                C0654f0 c0654f0 = (C0654f0) j0Var.f5959E.pollFirst();
                if (c0654f0 == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                    break;
                } else {
                    String str = c0654f0.f5941S;
                    H c6 = j0Var.f5972c.c(str);
                    if (c6 == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                        break;
                    } else {
                        c6.onRequestPermissionsResult(c0654f0.f5942T, strArr, iArr);
                        break;
                    }
                }
            case 1:
                C1330a c1330a = (C1330a) obj;
                j0 j0Var2 = this.f5893T;
                C0654f0 c0654f02 = (C0654f0) j0Var2.f5959E.pollLast();
                if (c0654f02 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                    break;
                } else {
                    r0 r0Var = j0Var2.f5972c;
                    String str2 = c0654f02.f5941S;
                    H c7 = r0Var.c(str2);
                    if (c7 == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                        break;
                    } else {
                        c7.onActivityResult(c0654f02.f5942T, c1330a.f8912S, c1330a.f8913T);
                        break;
                    }
                }
            default:
                C1330a c1330a2 = (C1330a) obj;
                j0 j0Var3 = this.f5893T;
                C0654f0 c0654f03 = (C0654f0) j0Var3.f5959E.pollFirst();
                if (c0654f03 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                    break;
                } else {
                    r0 r0Var2 = j0Var3.f5972c;
                    String str3 = c0654f03.f5941S;
                    H c8 = r0Var2.c(str3);
                    if (c8 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                        break;
                    } else {
                        c8.onActivityResult(c0654f03.f5942T, c1330a2.f8912S, c1330a2.f8913T);
                        break;
                    }
                }
        }
    }
}
