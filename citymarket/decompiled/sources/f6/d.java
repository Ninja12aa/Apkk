package f6;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.genexus.android.qrscanner.QRScannerActivity;
import g3.q;
import ha.r;
import i2.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: f, reason: collision with root package name */
    public static final a f27809f = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final String[] f27810g = {"android.permission.CAMERA"};

    /* renamed from: a, reason: collision with root package name */
    private final String f27811a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f27812b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f27813c;

    /* renamed from: d, reason: collision with root package name */
    private final List f27814d;

    /* renamed from: e, reason: collision with root package name */
    private final Intent f27815e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public d(Context context, k3.m mVar) {
        String k10;
        CharSequence G0;
        aa.k.f(context, "context");
        String k11 = mVar != null ? mVar.k("@ScannerOperationMode") : null;
        this.f27811a = k11;
        boolean z10 = v.d(k11) && aa.k.a(k11, "ContinuousRead");
        this.f27812b = z10;
        boolean R = mVar != null ? mVar.R("@ScannerBeep") : false;
        this.f27813c = R;
        ArrayList arrayList = new ArrayList();
        this.f27814d = arrayList;
        this.f27815e = QRScannerActivity.f7763p.a(context, z10, R, f(arrayList));
        if (mVar == null || (k10 = mVar.k("@ScannerBarcodeTypes")) == null) {
            return;
        }
        String[] I = g0.f34473r.I(k10, ",");
        aa.k.e(I, "Strings.split(it, \",\")");
        for (String str : I) {
            List list = this.f27814d;
            aa.k.e(str, "type");
            G0 = r.G0(str);
            list.add(G0.toString());
        }
    }

    private final r3.l f(List list) {
        r3.l lVar = new r3.l(q.a.STRING);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            lVar.add((String) it.next());
        }
        return lVar;
    }

    public final List a() {
        return this.f27814d;
    }

    public final boolean b() {
        return this.f27813c;
    }

    public final Intent c() {
        return this.f27815e;
    }

    public final boolean d() {
        return this.f27812b;
    }

    public final d0 e(Activity activity, Runnable runnable, Runnable runnable2) {
        aa.k.f(activity, "activity");
        aa.k.f(runnable, "onSuccess");
        d0 d10 = new d0.b(activity).o(f27810g).r(25232).c().k(runnable).h(runnable2).d();
        aa.k.e(d10, "Builder<Void>(activity)\n…ure)\n            .build()");
        return d10;
    }
}
