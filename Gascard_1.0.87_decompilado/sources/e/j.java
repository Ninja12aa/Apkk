package e;

import B.AbstractC0025m0;
import B0.H;
import B0.T;
import B0.Y;
import O2.AbstractC0202e7;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.InterfaceC0720s;
import c0.AbstractC0753b;
import g.C0997a;
import g.C1001e;
import g.InterfaceC0998b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f7204a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f7205b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f7206c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f7207d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final transient LinkedHashMap f7208e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f7209f = new LinkedHashMap();

    /* renamed from: g, reason: collision with root package name */
    public final Bundle f7210g = new Bundle();

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ H f7211h;

    public j(H h6) {
        this.f7211h = h6;
    }

    public final boolean a(int i6, int i7, Intent intent) {
        InterfaceC0998b interfaceC0998b;
        String str = (String) this.f7204a.get(Integer.valueOf(i6));
        if (str == null) {
            return false;
        }
        C1001e c1001e = (C1001e) this.f7208e.get(str);
        if (c1001e != null) {
            interfaceC0998b = c1001e.f7585a;
        } else {
            interfaceC0998b = null;
        }
        if (interfaceC0998b != null) {
            ArrayList arrayList = this.f7207d;
            if (arrayList.contains(str)) {
                c1001e.f7585a.p(c1001e.f7586b.a(intent, i7));
                arrayList.remove(str);
                return true;
            }
        }
        this.f7209f.remove(str);
        this.f7210g.putParcelable(str, new C0997a(intent, i7));
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x006e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i6, T t6, Object obj) {
        d2.c cVar;
        Intent intent;
        Bundle bundleExtra;
        Intent intent2;
        Intent intent3;
        Bundle bundle;
        int i7;
        int i8 = t6.f434a;
        H h6 = this.f7211h;
        switch (i8) {
            case 1:
                G5.i.f("input", (g.j) obj);
                cVar = null;
                break;
            case 2:
                String[] strArr = (String[]) obj;
                G5.i.f("input", strArr);
                if (strArr.length == 0) {
                    cVar = new d2.c(t5.q.f13079H);
                    break;
                } else {
                    for (String str : strArr) {
                        if (d0.c.a(h6, str) != 0) {
                            cVar = null;
                            break;
                        }
                    }
                    int c6 = t5.s.c(strArr.length);
                    if (c6 < 16) {
                        c6 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(c6);
                    for (String str2 : strArr) {
                        linkedHashMap.put(str2, Boolean.TRUE);
                    }
                    cVar = new d2.c(linkedHashMap);
                    break;
                }
            default:
                cVar = null;
                break;
        }
        if (cVar != null) {
            new Handler(Looper.getMainLooper()).post(new J0.a(this, i6, cVar, 1));
            return;
        }
        switch (t6.f434a) {
            case 0:
                g.i iVar = (g.i) obj;
                intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent4 = iVar.f7594L;
                if (intent4 != null && (bundleExtra = intent4.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent4.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent4.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        iVar = new g.i(iVar.f7593H, null, iVar.f7595M, iVar.f7596Q);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", iVar);
                if (Y.K(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                intent2 = intent;
                if (intent2.getExtras() != null) {
                    Bundle extras = intent2.getExtras();
                    G5.i.c(extras);
                    if (extras.getClassLoader() == null) {
                        intent2.setExtrasClassLoader(h6.getClassLoader());
                    }
                }
                if (intent2.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                    bundle = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                } else {
                    bundle = null;
                }
                Bundle bundle2 = bundle;
                if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intent2.getAction())) {
                    String[] stringArrayExtra = intent2.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    if (stringArrayExtra == null) {
                        stringArrayExtra = new String[0];
                    }
                    AbstractC0753b.d(h6, stringArrayExtra, i6);
                    return;
                }
                if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intent2.getAction())) {
                    g.i iVar2 = (g.i) intent2.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
                    try {
                        G5.i.c(iVar2);
                        i7 = i6;
                    } catch (IntentSender.SendIntentException e5) {
                        e = e5;
                        i7 = i6;
                    }
                    try {
                        h6.startIntentSenderForResult(iVar2.f7593H, i7, iVar2.f7594L, iVar2.f7595M, iVar2.f7596Q, 0, bundle2);
                        return;
                    } catch (IntentSender.SendIntentException e6) {
                        e = e6;
                        new Handler(Looper.getMainLooper()).post(new J0.a(this, i7, e, 2));
                        return;
                    }
                }
                h6.startActivityForResult(intent2, i6, bundle2);
                return;
            case 1:
                g.j jVar = (g.j) obj;
                G5.i.f("input", jVar);
                if (I.d.f()) {
                    intent = new Intent("android.provider.action.PICK_IMAGES");
                    intent.setType(I.d.e(jVar.f7597a));
                } else {
                    if (h6.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112) != null) {
                        ResolveInfo resolveActivity = h6.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
                        if (resolveActivity != null) {
                            ActivityInfo activityInfo = resolveActivity.activityInfo;
                            intent3 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
                            intent3.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                            intent3.setType(I.d.e(jVar.f7597a));
                        } else {
                            throw new IllegalStateException("Required value was null.");
                        }
                    } else if (h6.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 1114112) != null) {
                        ResolveInfo resolveActivity2 = h6.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 1114112);
                        if (resolveActivity2 != null) {
                            ActivityInfo activityInfo2 = resolveActivity2.activityInfo;
                            intent3 = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
                            intent3.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
                            intent3.setType(I.d.e(jVar.f7597a));
                        } else {
                            throw new IllegalStateException("Required value was null.");
                        }
                    } else {
                        intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                        intent.setType(I.d.e(jVar.f7597a));
                        if (intent.getType() == null) {
                            intent.setType("*/*");
                            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                        }
                    }
                    intent2 = intent3;
                    if (intent2.getExtras() != null) {
                    }
                    if (intent2.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                    }
                    Bundle bundle22 = bundle;
                    if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intent2.getAction())) {
                    }
                }
                intent2 = intent;
                if (intent2.getExtras() != null) {
                }
                if (intent2.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                }
                Bundle bundle222 = bundle;
                if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intent2.getAction())) {
                }
                break;
            case 2:
                String[] strArr2 = (String[]) obj;
                G5.i.f("input", strArr2);
                intent2 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr2);
                G5.i.e("Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)", intent2);
                if (intent2.getExtras() != null) {
                }
                if (intent2.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                }
                Bundle bundle2222 = bundle;
                if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intent2.getAction())) {
                }
                break;
            default:
                intent2 = (Intent) obj;
                G5.i.f("input", intent2);
                if (intent2.getExtras() != null) {
                }
                if (intent2.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                }
                Bundle bundle22222 = bundle;
                if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intent2.getAction())) {
                }
                break;
        }
    }

    public final g.g c(String str, T t6, InterfaceC0998b interfaceC0998b) {
        G5.i.f("key", str);
        d(str);
        this.f7208e.put(str, new C1001e(interfaceC0998b, t6));
        LinkedHashMap linkedHashMap = this.f7209f;
        if (linkedHashMap.containsKey(str)) {
            Object obj = linkedHashMap.get(str);
            linkedHashMap.remove(str);
            interfaceC0998b.p(obj);
        }
        Bundle bundle = this.f7210g;
        C0997a c0997a = (C0997a) AbstractC0202e7.a(bundle, str, C0997a.class);
        if (c0997a != null) {
            bundle.remove(str);
            interfaceC0998b.p(t6.a(c0997a.f7580L, c0997a.f7579H));
        }
        return new g.g(this, str, t6, 1);
    }

    public final void d(String str) {
        LinkedHashMap linkedHashMap = this.f7205b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        Iterator it = new N5.a(new C5.d(1, new N5.h(0))).iterator();
        while (it.hasNext()) {
            Number number = (Number) it.next();
            Integer valueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.f7204a;
            if (!linkedHashMap2.containsKey(valueOf)) {
                int intValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(intValue), str);
                linkedHashMap.put(str, Integer.valueOf(intValue));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void e(String str) {
        Integer num;
        G5.i.f("key", str);
        if (!this.f7207d.contains(str) && (num = (Integer) this.f7205b.remove(str)) != null) {
            this.f7204a.remove(num);
        }
        this.f7208e.remove(str);
        LinkedHashMap linkedHashMap = this.f7209f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder q6 = AbstractC0025m0.q("Dropping pending result for request ", str, ": ");
            q6.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", q6.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f7210g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((C0997a) AbstractC0202e7.a(bundle, str, C0997a.class)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f7206c;
        g.f fVar = (g.f) linkedHashMap2.get(str);
        if (fVar != null) {
            ArrayList arrayList = fVar.f7588b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                fVar.f7587a.b((InterfaceC0720s) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
