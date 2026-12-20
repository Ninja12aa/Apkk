package y3;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import i2.d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public final class s1 implements u3.v, d3.k {

    /* renamed from: a, reason: collision with root package name */
    private final Context f36323a;

    /* renamed from: b, reason: collision with root package name */
    private final x3.l f36324b;

    /* renamed from: c, reason: collision with root package name */
    private final List f36325c;

    /* renamed from: d, reason: collision with root package name */
    private com.genexus.android.core.activities.z f36326d;

    /* renamed from: e, reason: collision with root package name */
    private b f36327e;

    public static final class a extends a3.h {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // a3.h, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            aa.k.f(activity, "activity");
            if (activity instanceof com.genexus.android.core.activities.z) {
                s1 s1Var = s1.this;
                com.genexus.android.core.activities.z zVar = (com.genexus.android.core.activities.z) activity;
                com.genexus.android.core.activities.b n10 = zVar.n();
                if (n10 != null) {
                    n10.V(s1Var);
                }
                s1Var.f36326d = zVar;
                b bVar = s1.this.f36327e;
                if (bVar != null) {
                    s1 s1Var2 = s1.this;
                    Object obj = s1Var2.f36326d;
                    aa.k.d(obj, "null cannot be cast to non-null type android.app.Activity");
                    s1Var2.v((Activity) obj, bVar.b(), bVar.c(), bVar.a());
                    s1Var2.f36327e = null;
                }
            }
        }
    }

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final String[] f36329a;

        /* renamed from: b, reason: collision with root package name */
        private final int f36330b;

        /* renamed from: c, reason: collision with root package name */
        private final i2.n f36331c;

        public b(String[] strArr, int i10, i2.n nVar) {
            aa.k.f(strArr, "permissions");
            aa.k.f(nVar, "callback");
            this.f36329a = strArr;
            this.f36330b = i10;
            this.f36331c = nVar;
        }

        public final i2.n a() {
            return this.f36331c;
        }

        public final String[] b() {
            return this.f36329a;
        }

        public final int c() {
            return this.f36330b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!aa.k.a(b.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            aa.k.d(obj, "null cannot be cast to non-null type com.genexus.android.core.common.PermissionsManager.PendingRequest");
            b bVar = (b) obj;
            return Arrays.equals(this.f36329a, bVar.f36329a) && this.f36330b == bVar.f36330b;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.f36329a) * 31) + this.f36330b;
        }

        public String toString() {
            return "PendingRequest(permissions=" + Arrays.toString(this.f36329a) + ", requestCode=" + this.f36330b + ", callback=" + this.f36331c + PolyshapeWriter.KEY_ARG_END;
        }
    }

    public s1(Context context) {
        aa.k.f(context, "context");
        this.f36323a = context;
        this.f36324b = new x3.l();
        this.f36325c = new ArrayList();
        u3.g0.f34456a.getLifecycle().d(new a());
    }

    private final int r() {
        int g10;
        do {
            g10 = ea.g.g(new ea.d(1, 65535), ca.c.f5887a);
        } while (this.f36325c.contains(Integer.valueOf(g10)));
        this.f36325c.add(Integer.valueOf(g10));
        return g10;
    }

    private final boolean s() {
        return a("android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    private final boolean t(int i10) {
        return i10 == 0;
    }

    private final void u(String[] strArr, i2.n nVar) {
        for (String str : strArr) {
            f(str, nVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(Activity activity, String[] strArr, int i10, i2.n nVar) {
        u(strArr, nVar);
        new d0.b(activity).o(strArr).r(i10).k(new Runnable() { // from class: y3.r1
            @Override // java.lang.Runnable
            public final void run() {
                s1.x();
            }
        }).d().l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x() {
    }

    private final boolean y() {
        return Build.VERSION.SDK_INT >= 30 && s();
    }

    @Override // u3.v
    public boolean a(String str) {
        if (!x3.v.d(str)) {
            return false;
        }
        try {
            w wVar = new w(this.f36323a);
            String packageName = this.f36323a.getPackageName();
            aa.k.e(packageName, "context.packageName");
            PackageInfo c10 = wVar.c(packageName, 4096L);
            if ((c10 != null ? c10.requestedPermissions : null) != null) {
                String[] strArr = c10.requestedPermissions;
                aa.k.e(strArr, "info.requestedPermissions");
                for (String str2 : strArr) {
                    if (aa.k.a(str2, str)) {
                        return true;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e10) {
            u3.g0.f34465j.w(e10);
        }
        return false;
    }

    @Override // u3.v
    public boolean b() {
        return q(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
    }

    @Override // u3.v
    public boolean c(Activity activity, String[] strArr) {
        aa.k.f(activity, "activity");
        aa.k.f(strArr, "permissions");
        for (String str : strArr) {
            if (androidx.core.app.b.j(activity, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // u3.v
    public boolean d(String[] strArr, int[] iArr) {
        aa.k.f(strArr, "permissions");
        aa.k.f(iArr, "grantResults");
        if (strArr.length == iArr.length && strArr.length <= 2) {
            int length = strArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                String str = strArr[i10];
                int i11 = iArr[i10];
                if (!aa.k.a(str, "android.permission.ACCESS_COARSE_LOCATION") && !aa.k.a(str, "android.permission.ACCESS_FINE_LOCATION")) {
                    return false;
                }
                if (i11 == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // u3.v
    public boolean e(String[] strArr) {
        aa.k.f(strArr, "permissions");
        for (String str : strArr) {
            if (androidx.core.content.a.checkSelfPermission(this.f36323a, str) != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // u3.v
    public void f(String str, i2.n nVar) {
        List l10;
        aa.k.f(str, "permission");
        aa.k.f(nVar, "callback");
        List list = (List) this.f36324b.get(str);
        if (list == null) {
            x3.l lVar = this.f36324b;
            l10 = o9.o.l(nVar);
            lVar.put(str, l10);
        } else {
            if (list.contains(nVar)) {
                return;
            }
            list.add(nVar);
        }
    }

    @Override // u3.v
    public boolean g(int[] iArr) {
        aa.k.f(iArr, "grantResults");
        for (int i10 : iArr) {
            if (!t(i10)) {
                return false;
            }
        }
        return true;
    }

    @Override // u3.v
    public boolean h(List list) {
        aa.k.f(list, "permissions");
        return (list.contains("android.permission.ACCESS_COARSE_LOCATION") || list.contains("android.permission.ACCESS_FINE_LOCATION")) && list.contains("android.permission.ACCESS_BACKGROUND_LOCATION") && y();
    }

    @Override // u3.v
    public void i(Activity activity, String str, i2.n nVar) {
        aa.k.f(str, "permission");
        aa.k.f(nVar, "callback");
        w(activity, new String[]{str}, nVar);
    }

    @Override // d3.k
    public boolean j(int i10, String[] strArr, int[] iArr) {
        aa.k.f(strArr, "permissions");
        aa.k.f(iArr, "grantResults");
        int i11 = 0;
        if (this.f36324b.isEmpty()) {
            return false;
        }
        int length = strArr.length;
        boolean z10 = false;
        int i12 = 0;
        while (i11 < length) {
            String str = strArr[i11];
            int i13 = i12 + 1;
            List<i2.n> list = (List) this.f36324b.get(str);
            if (list != null) {
                for (i2.n nVar : list) {
                    if (t(iArr[i12]) ? nVar.b(str) : nVar.e(str)) {
                        this.f36325c.remove(Integer.valueOf(i10));
                        z10 = true;
                    }
                }
            }
            this.f36324b.remove(str);
            i11++;
            i12 = i13;
        }
        return z10;
    }

    public boolean q(String[] strArr) {
        aa.k.f(strArr, "permissions");
        for (String str : strArr) {
            if (androidx.core.content.a.checkSelfPermission(this.f36323a, str) == 0) {
                return true;
            }
        }
        return false;
    }

    public void w(Activity activity, String[] strArr, i2.n nVar) {
        aa.k.f(strArr, "permissions");
        aa.k.f(nVar, "callback");
        int r10 = r();
        if (activity == null) {
            Object obj = this.f36326d;
            activity = obj instanceof Activity ? (Activity) obj : null;
        }
        if (activity != null) {
            v(activity, strArr, r10, nVar);
        } else {
            this.f36327e = new b(strArr, r10, nVar);
        }
    }
}
