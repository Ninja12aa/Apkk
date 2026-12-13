package H2;

import J2.N;
import P7.p;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import kotlin.jvm.internal.k;
import org.apache.tika.utils.StringUtils;
import org.json.JSONObject;
import v2.C1389e;

/* loaded from: classes.dex */
public final class f implements View.OnClickListener {

    /* renamed from: e, reason: collision with root package name */
    public static final HashSet f2836e = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final View.OnClickListener f2837a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f2838b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f2839c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2840d;

    public f(View view, View view2, String str) {
        this.f2837a = C1389e.e(view);
        this.f2838b = new WeakReference(view2);
        this.f2839c = new WeakReference(view);
        String lowerCase = str.toLowerCase();
        k.e(lowerCase, "this as java.lang.String).toLowerCase()");
        this.f2840d = p.C(lowerCase, "activity", StringUtils.EMPTY);
    }

    public final void a() {
        if (O2.a.b(this)) {
            return;
        }
        try {
            View view = (View) this.f2838b.get();
            View view2 = (View) this.f2839c.get();
            if (view == null || view2 == null) {
                return;
            }
            try {
                String d4 = c.d(view2);
                String b9 = b.b(view2, d4);
                if (b9 != null && !a.a(b9, d4)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("view", c.b(view, view2));
                    jSONObject.put("screenname", this.f2840d);
                    if (O2.a.b(this)) {
                        return;
                    }
                    try {
                        N.L(new A6.k(jSONObject, d4, this, b9));
                    } catch (Throwable th) {
                        O2.a.a(th, this);
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            O2.a.a(th2, this);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            k.f(view, "view");
            View.OnClickListener onClickListener = this.f2837a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            a();
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
