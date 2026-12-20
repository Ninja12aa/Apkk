package i2;

import android.app.Activity;
import i2.d0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f28968a;

    /* renamed from: b, reason: collision with root package name */
    private final String[] f28969b;

    /* renamed from: c, reason: collision with root package name */
    private final String[] f28970c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f28971d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f28972e;

    /* renamed from: f, reason: collision with root package name */
    private String f28973f;

    /* renamed from: g, reason: collision with root package name */
    private x3.s f28974g;

    /* renamed from: h, reason: collision with root package name */
    private x3.s f28975h;

    /* renamed from: i, reason: collision with root package name */
    private x3.b f28976i;

    public b0(Activity activity, String[] strArr, String[] strArr2) {
        aa.k.f(strArr2, "neededPermissions");
        this.f28968a = activity;
        this.f28969b = strArr;
        this.f28970c = strArr2;
        this.f28973f = "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0006, code lost:
    
        r5 = o9.k.v(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object c(String[] strArr, String[] strArr2, final x3.s sVar) {
        List v10;
        List arrayList;
        v10 = o9.k.v(strArr2);
        if (strArr == null || arrayList == null) {
            arrayList = new ArrayList(v10);
        }
        boolean h10 = u3.g0.f34478w.h(v10);
        if (h10) {
            v10.remove("android.permission.ACCESS_FINE_LOCATION");
            arrayList.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
        }
        x3.s sVar2 = h10 ? new x3.s() { // from class: i2.a0
            @Override // x3.s
            public final Object run() {
                Object d10;
                d10 = b0.d(b0.this, sVar);
                return d10;
            }
        } : null;
        if (sVar2 != null) {
            sVar = sVar2;
        }
        if (sVar2 == null) {
            sVar2 = this.f28975h;
        }
        d0.b j10 = new d0.b(this.f28968a).o((String[]) v10.toArray(new String[0])).m((String[]) arrayList.toArray(new String[0])).p(this.f28971d).q(this.f28973f).j(this.f28976i);
        if (sVar != null) {
            j10.l(sVar);
        }
        if (sVar2 != null) {
            j10.i(sVar2);
        }
        if (this.f28972e) {
            j10.c();
        }
        return j10.d().l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(b0 b0Var, x3.s sVar) {
        aa.k.f(b0Var, "this$0");
        return b0Var.c(null, new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION"}, sVar);
    }

    public final Object b() {
        return c(this.f28969b, this.f28970c, this.f28974g);
    }

    public final void e(boolean z10) {
        this.f28972e = z10;
    }

    public final void f(boolean z10) {
        this.f28971d = z10;
    }

    public final void g(x3.s sVar) {
        this.f28975h = sVar;
    }

    public final void h(x3.b bVar) {
        this.f28976i = bVar;
    }

    public final void i(String str) {
        aa.k.f(str, "<set-?>");
        this.f28973f = str;
    }

    public final void j(x3.s sVar) {
        this.f28974g = sVar;
    }
}
