package K1;

import G5.i;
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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t5.AbstractC1730i;
import y1.h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f1636a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final List f1637b = AbstractC1730i.d(Switch.class, Spinner.class, DatePicker.class, TimePicker.class, RadioGroup.class, RatingBar.class, EditText.class, AdapterView.class);

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r5.isClickable() == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        r1.add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        r5 = y1.h.a(r5).iterator();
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
        if (R1.a.b(c.class)) {
            return null;
        }
        try {
            i.f("view", view);
            ArrayList arrayList = new ArrayList();
            Iterator it = f1637b.iterator();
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
            R1.a.a(th, c.class);
            return null;
        }
    }

    public static final JSONObject b(View view, View view2) {
        if (R1.a.b(c.class)) {
            return null;
        }
        try {
            i.f("view", view);
            JSONObject jSONObject = new JSONObject();
            if (view == view2) {
                try {
                    jSONObject.put("is_interacted", true);
                } catch (JSONException unused) {
                }
            }
            e(view, jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator it = h.a(view).iterator();
            while (it.hasNext()) {
                jSONArray.put(b((View) it.next(), view2));
            }
            jSONObject.put("childviews", jSONArray);
            return jSONObject;
        } catch (Throwable th) {
            R1.a.a(th, c.class);
            return null;
        }
    }

    public static final String d(View view) {
        if (R1.a.b(c.class)) {
            return null;
        }
        try {
            i.f("hostView", view);
            String i6 = h.i(view);
            if (i6.length() > 0) {
                return i6;
            }
            String join = TextUtils.join(" ", f1636a.c(view));
            i.e("join(\" \", childrenText)", join);
            return join;
        } catch (Throwable th) {
            R1.a.a(th, c.class);
            return null;
        }
    }

    public static final void e(View view, JSONObject jSONObject) {
        if (!R1.a.b(c.class)) {
            try {
                i.f("view", view);
                try {
                    String i6 = h.i(view);
                    String g6 = h.g(view);
                    jSONObject.put("classname", view.getClass().getSimpleName());
                    jSONObject.put("classtypebitmask", h.b(view));
                    if (i6.length() > 0) {
                        jSONObject.put("text", i6);
                    }
                    if (g6.length() > 0) {
                        jSONObject.put("hint", g6);
                    }
                    if (view instanceof EditText) {
                        jSONObject.put("inputtype", ((EditText) view).getInputType());
                    }
                } catch (JSONException unused) {
                }
            } catch (Throwable th) {
                R1.a.a(th, c.class);
            }
        }
    }

    public final ArrayList c(View view) {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = h.a(view).iterator();
            while (it.hasNext()) {
                View view2 = (View) it.next();
                String i6 = h.i(view2);
                if (i6.length() > 0) {
                    arrayList.add(i6);
                }
                arrayList.addAll(c(view2));
            }
            return arrayList;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }
}
