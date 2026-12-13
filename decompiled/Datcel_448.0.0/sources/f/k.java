package f;

import I.AbstractC0053b;
import a.AbstractC0345a;
import a7.C0363a;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import h.C0776a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import l0.AbstractActivityC0918A;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f11859a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f11860b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f11861c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f11862d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final transient LinkedHashMap f11863e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f11864f = new LinkedHashMap();

    /* renamed from: g, reason: collision with root package name */
    public final Bundle f11865g = new Bundle();

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0918A f11866h;

    public k(AbstractActivityC0918A abstractActivityC0918A) {
        this.f11866h = abstractActivityC0918A;
    }

    public final boolean a(int i9, int i10, Intent intent) {
        String str = (String) this.f11859a.get(Integer.valueOf(i9));
        if (str == null) {
            return false;
        }
        h.f fVar = (h.f) this.f11863e.get(str);
        if ((fVar != null ? fVar.f12313a : null) != null) {
            ArrayList arrayList = this.f11862d;
            if (arrayList.contains(str)) {
                fVar.f12313a.b(fVar.f12314b.x(intent, i10));
                arrayList.remove(str);
                return true;
            }
        }
        this.f11864f.remove(str);
        this.f11865g.putParcelable(str, new C0776a(intent, i10));
        return true;
    }

    public final void b(int i9, t2.c cVar, Object obj) {
        Bundle bundle;
        int i10;
        AbstractActivityC0918A abstractActivityC0918A = this.f11866h;
        C0363a p9 = cVar.p(abstractActivityC0918A, obj);
        if (p9 != null) {
            new Handler(Looper.getMainLooper()).post(new B2.f(this, i9, 2, p9));
            return;
        }
        Intent g2 = cVar.g(abstractActivityC0918A, obj);
        if (g2.getExtras() != null) {
            Bundle extras = g2.getExtras();
            kotlin.jvm.internal.k.c(extras);
            if (extras.getClassLoader() == null) {
                g2.setExtrasClassLoader(abstractActivityC0918A.getClassLoader());
            }
        }
        if (g2.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = g2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            g2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(g2.getAction())) {
            String[] stringArrayExtra = g2.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            AbstractC0053b.e(abstractActivityC0918A, stringArrayExtra, i9);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(g2.getAction())) {
            abstractActivityC0918A.startActivityForResult(g2, i9, bundle2);
            return;
        }
        h.i iVar = (h.i) g2.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            kotlin.jvm.internal.k.c(iVar);
            i10 = i9;
        } catch (IntentSender.SendIntentException e9) {
            e = e9;
            i10 = i9;
        }
        try {
            abstractActivityC0918A.startIntentSenderForResult(iVar.f12321a, i10, iVar.f12322b, iVar.f12323c, iVar.f12324d, 0, bundle2);
        } catch (IntentSender.SendIntentException e10) {
            e = e10;
            new Handler(Looper.getMainLooper()).post(new B2.f(this, i10, 3, e));
        }
    }

    public final h.h c(String key, t2.c cVar, h.b bVar) {
        kotlin.jvm.internal.k.f(key, "key");
        d(key);
        this.f11863e.put(key, new h.f(bVar, cVar));
        LinkedHashMap linkedHashMap = this.f11864f;
        if (linkedHashMap.containsKey(key)) {
            Object obj = linkedHashMap.get(key);
            linkedHashMap.remove(key);
            bVar.b(obj);
        }
        Bundle bundle = this.f11865g;
        C0776a c0776a = (C0776a) AbstractC0345a.k(bundle, key, C0776a.class);
        if (c0776a != null) {
            bundle.remove(key);
            bVar.b(cVar.x(c0776a.f12308b, c0776a.f12307a));
        }
        return new h.h(this, key, cVar, 1);
    }

    public final void d(String str) {
        LinkedHashMap linkedHashMap = this.f11860b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        L6.a aVar = new L6.a(2);
        Iterator it = new O7.a(new O7.c(1, new O7.j(aVar, 0), aVar)).iterator();
        while (it.hasNext()) {
            Number number = (Number) it.next();
            int intValue = number.intValue();
            LinkedHashMap linkedHashMap2 = this.f11859a;
            if (!linkedHashMap2.containsKey(Integer.valueOf(intValue))) {
                int intValue2 = number.intValue();
                linkedHashMap2.put(Integer.valueOf(intValue2), str);
                linkedHashMap.put(str, Integer.valueOf(intValue2));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void e(String key) {
        Integer num;
        kotlin.jvm.internal.k.f(key, "key");
        if (!this.f11862d.contains(key) && (num = (Integer) this.f11860b.remove(key)) != null) {
            this.f11859a.remove(num);
        }
        this.f11863e.remove(key);
        LinkedHashMap linkedHashMap = this.f11864f;
        if (linkedHashMap.containsKey(key)) {
            StringBuilder l = h.e.l("Dropping pending result for request ", key, ": ");
            l.append(linkedHashMap.get(key));
            Log.w("ActivityResultRegistry", l.toString());
            linkedHashMap.remove(key);
        }
        Bundle bundle = this.f11865g;
        if (bundle.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + ((C0776a) AbstractC0345a.k(bundle, key, C0776a.class)));
            bundle.remove(key);
        }
        LinkedHashMap linkedHashMap2 = this.f11861c;
        h.g gVar = (h.g) linkedHashMap2.get(key);
        if (gVar != null) {
            ArrayList arrayList = gVar.f12316b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                gVar.f12315a.b((androidx.lifecycle.r) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(key);
        }
    }
}
