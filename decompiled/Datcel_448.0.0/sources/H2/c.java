package H2;

import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import v2.C1389e;
import y7.h;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f2826a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final List f2827b = h.K(Switch.class, Spinner.class, DatePicker.class, TimePicker.class, RadioGroup.class, RatingBar.class, EditText.class, AdapterView.class);

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r5.isClickable() == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        r1.add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        r5 = v2.C1389e.a(r5).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        if (r5.hasNext() == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        r1.addAll(a((android.view.View) r5.next()));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList a(View view) {
        if (O2.a.b(c.class)) {
            return null;
        }
        try {
            k.f(view, "view");
            ArrayList arrayList = new ArrayList();
            Iterator it = f2827b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((Class) it.next()).isInstance(view)) {
                    break;
                }
            }
            return arrayList;
        } catch (Throwable th) {
            O2.a.a(th, c.class);
            return null;
        }
    }

    public static final JSONObject b(View view, View view2) {
        if (O2.a.b(c.class)) {
            return null;
        }
        try {
            k.f(view, "view");
            JSONObject jSONObject = new JSONObject();
            if (view == view2) {
                try {
                    jSONObject.put("is_interacted", true);
                } catch (JSONException unused) {
                }
            }
            e(view, jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator it = C1389e.a(view).iterator();
            while (it.hasNext()) {
                jSONArray.put(b((View) it.next(), view2));
            }
            jSONObject.put("childviews", jSONArray);
            return jSONObject;
        } catch (Throwable th) {
            O2.a.a(th, c.class);
            return null;
        }
    }

    public static final String d(View hostView) {
        if (O2.a.b(c.class)) {
            return null;
        }
        try {
            k.f(hostView, "hostView");
            String i9 = C1389e.i(hostView);
            if (i9.length() > 0) {
                return i9;
            }
            String join = TextUtils.join(StringUtils.SPACE, f2826a.c(hostView));
            k.e(join, "join(\" \", childrenText)");
            return join;
        } catch (Throwable th) {
            O2.a.a(th, c.class);
            return null;
        }
    }

    public static final void e(View view, JSONObject jSONObject) {
        if (O2.a.b(c.class)) {
            return;
        }
        try {
            k.f(view, "view");
            try {
                String i9 = C1389e.i(view);
                String g2 = C1389e.g(view);
                jSONObject.put("classname", view.getClass().getSimpleName());
                jSONObject.put("classtypebitmask", C1389e.b(view));
                if (i9.length() > 0) {
                    jSONObject.put("text", i9);
                }
                if (g2.length() > 0) {
                    jSONObject.put("hint", g2);
                }
                if (view instanceof EditText) {
                    jSONObject.put("inputtype", ((EditText) view).getInputType());
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            O2.a.a(th, c.class);
        }
    }

    public final ArrayList c(View view) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = C1389e.a(view).iterator();
            while (it.hasNext()) {
                View view2 = (View) it.next();
                String i9 = C1389e.i(view2);
                if (i9.length() > 0) {
                    arrayList.add(i9);
                }
                arrayList.addAll(c(view2));
            }
            return arrayList;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }
}
