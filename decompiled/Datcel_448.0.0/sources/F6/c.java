package F6;

import C4.k;
import I7.l;
import android.app.Activity;
import android.content.IntentSender;
import android.util.Log;
import android.webkit.JsPromptResult;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Set;
import o4.C1031a;
import o4.C1034d;
import o4.C1043m;
import u7.C1304L;
import u7.C1310S;
import x7.C1496e;
import x7.C1502k;
import y7.i;
import y7.s;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2252a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2253b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2254c;

    public /* synthetic */ c(int i9, Object obj, Object obj2) {
        this.f2252a = i9;
        this.f2253b = obj;
        this.f2254c = obj2;
    }

    @Override // I7.l
    public final Object invoke(Object obj) {
        h hVar;
        Integer num;
        switch (this.f2252a) {
            case 0:
                Activity activity = (Activity) this.f2254c;
                C1031a c1031a = (C1031a) obj;
                if (c1031a.f14615c == 3 && (num = (hVar = (h) this.f2253b).f2270t) != null && num.intValue() == 1) {
                    try {
                        if (hVar.f2272v != null) {
                            C1034d.c(c1031a, activity, C1043m.a(1));
                        }
                    } catch (IntentSender.SendIntentException e9) {
                        Log.e("in_app_update", "Could not start update flow", e9);
                    }
                }
                return C1502k.f17666a;
            case 1:
                C1031a c1031a2 = (C1031a) obj;
                ((h) this.f2253b).f2271u = c1031a2;
                C1496e c1496e = new C1496e("updateAvailability", Integer.valueOf(c1031a2.f14615c));
                C1496e c1496e2 = new C1496e("immediateAllowed", Boolean.valueOf(c1031a2.b(C1043m.a(1)) != null));
                Set<Integer> a2 = c1031a2.a(C1043m.a(1));
                ArrayList arrayList = new ArrayList(i.L(a2));
                for (Integer num2 : a2) {
                    num2.getClass();
                    arrayList.add(num2);
                }
                C1496e c1496e3 = new C1496e("immediateAllowedPreconditions", y7.g.c0(arrayList));
                C1496e c1496e4 = new C1496e("flexibleAllowed", Boolean.valueOf(c1031a2.b(C1043m.a(0)) != null));
                Set<Integer> a4 = c1031a2.a(C1043m.a(0));
                ArrayList arrayList2 = new ArrayList(i.L(a4));
                for (Integer num3 : a4) {
                    num3.getClass();
                    arrayList2.add(num3);
                }
                ((Y6.i) this.f2254c).c(s.F(c1496e, c1496e2, c1496e3, c1496e4, new C1496e("flexibleAllowedPreconditions", y7.g.c0(arrayList2)), new C1496e("availableVersionCode", Integer.valueOf(c1031a2.f14614b)), new C1496e("installStatus", Integer.valueOf(c1031a2.f14616d)), new C1496e("packageName", c1031a2.f14613a), new C1496e("clientVersionStalenessDays", c1031a2.f14617e), new C1496e("updatePriority", Integer.valueOf(c1031a2.f14618f))));
                return C1502k.f17666a;
            default:
                C1304L c1304l = (C1304L) obj;
                C1310S c1310s = (C1310S) this.f2253b;
                if (c1304l.f16597d) {
                    k kVar = c1310s.f16618b.f16684a;
                    Throwable th = c1304l.f16596c;
                    Objects.requireNonNull(th);
                    kVar.getClass();
                    k.r(th);
                    return null;
                }
                String str = (String) c1304l.f16595b;
                JsPromptResult jsPromptResult = (JsPromptResult) this.f2254c;
                if (str != null) {
                    jsPromptResult.confirm(str);
                    return null;
                }
                jsPromptResult.cancel();
                return null;
        }
    }
}
