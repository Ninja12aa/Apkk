package K1;

import G5.i;
import O5.p;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import org.json.JSONObject;
import t1.s;
import y1.h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements View.OnClickListener {

    /* renamed from: X, reason: collision with root package name */
    public static final HashSet f1646X = new HashSet();

    /* renamed from: H, reason: collision with root package name */
    public final View.OnClickListener f1647H;

    /* renamed from: L, reason: collision with root package name */
    public final WeakReference f1648L;

    /* renamed from: M, reason: collision with root package name */
    public final WeakReference f1649M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f1650Q;

    public f(View view, View view2, String str) {
        this.f1647H = h.e(view);
        this.f1648L = new WeakReference(view2);
        this.f1649M = new WeakReference(view);
        String lowerCase = str.toLowerCase();
        i.e("this as java.lang.String).toLowerCase()", lowerCase);
        this.f1650Q = p.f(lowerCase, "activity", "");
    }

    public final void a() {
        if (!R1.a.b(this)) {
            try {
                View view = (View) this.f1648L.get();
                View view2 = (View) this.f1649M.get();
                if (view != null && view2 != null) {
                    try {
                        String d6 = c.d(view2);
                        String b6 = b.b(view2, d6);
                        if (b6 != null && !a.a(b6, d6)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("view", c.b(view, view2));
                            jSONObject.put("screenname", this.f1650Q);
                            try {
                                if (!R1.a.b(this)) {
                                    try {
                                        try {
                                            s.c().execute(new E1.i(jSONObject, d6, this, b6, 2));
                                        } catch (Throwable th) {
                                            th = th;
                                            try {
                                                R1.a.a(th, this);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                R1.a.a(th, this);
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Exception unused2) {
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (R1.a.b(this)) {
            return;
        }
        try {
            i.f("view", view);
            View.OnClickListener onClickListener = this.f1647H;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            a();
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }
}
