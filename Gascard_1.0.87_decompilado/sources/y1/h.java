package y1;

import G5.i;
import M1.T;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.protocol.User;
import io.sentry.rrweb.RRWebEvent;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import n0.InterfaceC1458e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f14132a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static WeakReference f14133b = new WeakReference(null);

    /* renamed from: c, reason: collision with root package name */
    public static Method f14134c;

    public static final ArrayList a(View view) {
        if (R1.a.b(h.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof ViewGroup) {
                int childCount = ((ViewGroup) view).getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    arrayList.add(((ViewGroup) view).getChildAt(i6));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            R1.a.a(th, h.class);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0064, code lost:
    
        if (n0.InterfaceC1458e.class.isInstance(r3) != false) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090 A[Catch: all -> 0x008a, TryCatch #2 {all -> 0x008a, blocks: (B:6:0x000a, B:9:0x0016, B:11:0x001c, B:12:0x001e, B:82:0x0069, B:15:0x006c, B:17:0x0070, B:19:0x0076, B:21:0x007c, B:22:0x008c, B:24:0x0090, B:27:0x007f, B:29:0x0083, B:31:0x0093, B:33:0x0097, B:36:0x009c, B:38:0x00a0, B:40:0x00a4, B:42:0x00a8, B:44:0x00ab, B:46:0x00af, B:55:0x0027, B:59:0x0030, B:64:0x0047, B:67:0x0050, B:30:0x005b, B:71:0x0060, B:79:0x0041), top: B:5:0x000a, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0060 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #3 {all -> 0x004e, blocks: (B:55:0x0027, B:59:0x0030, B:64:0x0047, B:67:0x0050, B:30:0x005b, B:71:0x0060, B:79:0x0041, B:75:0x003b), top: B:54:0x0027, outer: #2, inners: #4 }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int b(View view) {
        int i6;
        Class<?> cls;
        int i7;
        if (R1.a.b(h.class)) {
            return 0;
        }
        try {
            i.f("view", view);
            if (view instanceof ImageView) {
                i6 = 2;
            } else {
                i6 = 0;
            }
            if (view.isClickable()) {
                i6 |= 32;
            }
            boolean b6 = R1.a.b(h.class);
            h hVar = f14132a;
            if (!b6) {
                try {
                    ViewParent parent = view.getParent();
                    if (!(parent instanceof AdapterView)) {
                        if (!R1.a.b(hVar)) {
                            try {
                                cls = Class.forName("android.support.v4.view.NestedScrollingChild");
                            } catch (ClassNotFoundException unused) {
                            } catch (Throwable th) {
                                R1.a.a(th, hVar);
                            }
                            if (cls != null || !cls.isInstance(parent)) {
                                if (!R1.a.b(hVar)) {
                                }
                                if (InterfaceC1458e.class != 0) {
                                }
                            }
                        }
                        cls = null;
                        if (cls != null) {
                        }
                        if (!R1.a.b(hVar)) {
                        }
                        if (InterfaceC1458e.class != 0) {
                        }
                    }
                    i6 |= RecognitionOptions.UPC_A;
                } catch (Throwable th2) {
                    R1.a.a(th2, h.class);
                }
            }
            if (view instanceof TextView) {
                int i8 = i6 | 1025;
                if (view instanceof Button) {
                    i8 = i6 | 1029;
                    if (view instanceof Switch) {
                        i7 = i6 | 9221;
                    } else if (view instanceof CheckBox) {
                        i7 = i6 | 33797;
                    }
                    if (!(view instanceof EditText)) {
                        return i7 | RecognitionOptions.PDF417;
                    }
                    return i7;
                }
                i7 = i8;
                if (!(view instanceof EditText)) {
                }
            } else {
                if (!(view instanceof Spinner) && !(view instanceof DatePicker)) {
                    if (view instanceof RatingBar) {
                        return i6 | 65536;
                    }
                    if (view instanceof RadioGroup) {
                        return i6 | 16384;
                    }
                    if ((view instanceof ViewGroup) && hVar.l(view, (View) f14133b.get())) {
                        return i6 | 64;
                    }
                    return i6;
                }
                return i6 | RecognitionOptions.AZTEC;
            }
        } catch (Throwable th3) {
            R1.a.a(th3, h.class);
            return 0;
        }
    }

    public static final JSONObject c(View view) {
        if (R1.a.b(h.class)) {
            return null;
        }
        try {
            i.f("view", view);
            if (view.getClass().getName().equals("com.facebook.react.ReactRootView")) {
                f14133b = new WeakReference(view);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                m(view, jSONObject);
                JSONArray jSONArray = new JSONArray();
                ArrayList a6 = a(view);
                int size = a6.size();
                for (int i6 = 0; i6 < size; i6++) {
                    jSONArray.put(c((View) a6.get(i6)));
                }
                jSONObject.put("childviews", jSONArray);
                return jSONObject;
            } catch (JSONException e5) {
                Log.e("y1.h", "Failed to create JSONObject for view.", e5);
                return jSONObject;
            }
        } catch (Throwable th) {
            R1.a.a(th, h.class);
            return null;
        }
    }

    public static final View.OnClickListener e(View view) {
        Field declaredField;
        if (R1.a.b(h.class)) {
            return null;
        }
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            i.d("null cannot be cast to non-null type android.view.View.OnClickListener", obj2);
            return (View.OnClickListener) obj2;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        } catch (Throwable th) {
            R1.a.a(th, h.class);
            return null;
        }
    }

    public static final View.OnTouchListener f(View view) {
        Field declaredField;
        try {
            if (!R1.a.b(h.class)) {
                try {
                    Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    if (declaredField2 != null) {
                        declaredField2.setAccessible(true);
                    }
                    Object obj = declaredField2.get(view);
                    if (obj != null && (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener")) != null) {
                        declaredField.setAccessible(true);
                        Object obj2 = declaredField.get(obj);
                        i.d("null cannot be cast to non-null type android.view.View.OnTouchListener", obj2);
                        return (View.OnTouchListener) obj2;
                    }
                } catch (ClassNotFoundException unused) {
                    s sVar = s.f12996a;
                } catch (IllegalAccessException unused2) {
                    s sVar2 = s.f12996a;
                } catch (NoSuchFieldException unused3) {
                    s sVar3 = s.f12996a;
                }
            }
            return null;
        } catch (Throwable th) {
            R1.a.a(th, h.class);
            return null;
        }
    }

    public static final String g(View view) {
        CharSequence charSequence;
        if (R1.a.b(h.class)) {
            return null;
        }
        try {
            if (view instanceof EditText) {
                charSequence = ((EditText) view).getHint();
            } else if (view instanceof TextView) {
                charSequence = ((TextView) view).getHint();
            } else {
                charSequence = null;
            }
            if (charSequence != null) {
                String obj = charSequence.toString();
                if (obj != null) {
                    return obj;
                }
                return "";
            }
            return "";
        } catch (Throwable th) {
            R1.a.a(th, h.class);
            return null;
        }
    }

    public static final ViewGroup h(View view) {
        if (!R1.a.b(h.class)) {
            try {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    return (ViewGroup) parent;
                }
            } catch (Throwable th) {
                R1.a.a(th, h.class);
                return null;
            }
        }
        return null;
    }

    public static final String i(View view) {
        CharSequence valueOf;
        Object selectedItem;
        String str;
        if (R1.a.b(h.class)) {
            return null;
        }
        try {
            if (view instanceof TextView) {
                valueOf = ((TextView) view).getText();
                if (view instanceof Switch) {
                    if (((Switch) view).isChecked()) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    valueOf = str;
                }
            } else if (view instanceof Spinner) {
                if (((Spinner) view).getCount() > 0 && (selectedItem = ((Spinner) view).getSelectedItem()) != null) {
                    valueOf = selectedItem.toString();
                }
                valueOf = null;
            } else if (view instanceof DatePicker) {
                valueOf = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(((DatePicker) view).getYear()), Integer.valueOf(((DatePicker) view).getMonth()), Integer.valueOf(((DatePicker) view).getDayOfMonth())}, 3));
            } else if (view instanceof TimePicker) {
                Integer currentHour = ((TimePicker) view).getCurrentHour();
                i.e("view.currentHour", currentHour);
                int intValue = currentHour.intValue();
                Integer currentMinute = ((TimePicker) view).getCurrentMinute();
                i.e("view.currentMinute", currentMinute);
                valueOf = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(intValue), Integer.valueOf(currentMinute.intValue())}, 2));
            } else if (view instanceof RadioGroup) {
                int checkedRadioButtonId = ((RadioGroup) view).getCheckedRadioButtonId();
                int childCount = ((RadioGroup) view).getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = ((RadioGroup) view).getChildAt(i6);
                    if (childAt.getId() == checkedRadioButtonId && (childAt instanceof RadioButton)) {
                        valueOf = ((RadioButton) childAt).getText();
                        break;
                    }
                }
                valueOf = null;
            } else {
                if (view instanceof RatingBar) {
                    valueOf = String.valueOf(((RatingBar) view).getRating());
                }
                valueOf = null;
            }
            if (valueOf != null) {
                String obj = valueOf.toString();
                if (obj != null) {
                    return obj;
                }
                return "";
            }
            return "";
        } catch (Throwable th) {
            R1.a.a(th, h.class);
            return null;
        }
    }

    public static final void m(View view, JSONObject jSONObject) {
        if (!R1.a.b(h.class)) {
            try {
                i.f("view", view);
                try {
                    String i6 = i(view);
                    String g6 = g(view);
                    Object tag = view.getTag();
                    CharSequence contentDescription = view.getContentDescription();
                    jSONObject.put("classname", view.getClass().getCanonicalName());
                    jSONObject.put("classtypebitmask", b(view));
                    jSONObject.put(User.JsonKeys.ID, view.getId());
                    if (!g.b(view)) {
                        jSONObject.put("text", T.e(T.J(i6)));
                    } else {
                        jSONObject.put("text", "");
                        jSONObject.put("is_user_input", true);
                    }
                    jSONObject.put("hint", T.e(T.J(g6)));
                    if (tag != null) {
                        jSONObject.put(RRWebEvent.JsonKeys.TAG, T.e(T.J(tag.toString())));
                    }
                    if (contentDescription != null) {
                        jSONObject.put("description", T.e(T.J(contentDescription.toString())));
                    }
                    jSONObject.put("dimension", f14132a.d(view));
                } catch (JSONException unused) {
                    s sVar = s.f12996a;
                }
            } catch (Throwable th) {
                R1.a.a(th, h.class);
            }
        }
    }

    public final JSONObject d(View view) {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("top", view.getTop());
                jSONObject.put("left", view.getLeft());
                jSONObject.put("width", view.getWidth());
                jSONObject.put("height", view.getHeight());
                jSONObject.put("scrollx", view.getScrollX());
                jSONObject.put("scrolly", view.getScrollY());
                jSONObject.put("visibility", view.getVisibility());
                return jSONObject;
            } catch (JSONException e5) {
                Log.e("y1.h", "Failed to create JSONObject for dimension.", e5);
                return jSONObject;
            }
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    public final View j(float[] fArr, View view) {
        if (!R1.a.b(this)) {
            try {
                k();
                Method method = f14134c;
                if (method != null && view != null) {
                    try {
                        Object invoke = method.invoke(null, fArr, view);
                        i.d("null cannot be cast to non-null type android.view.View", invoke);
                        View view2 = (View) invoke;
                        if (view2.getId() > 0) {
                            Object parent = view2.getParent();
                            i.d("null cannot be cast to non-null type android.view.View", parent);
                            return (View) parent;
                        }
                    } catch (IllegalAccessException unused) {
                        s sVar = s.f12996a;
                    } catch (InvocationTargetException unused2) {
                        s sVar2 = s.f12996a;
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final void k() {
        if (!R1.a.b(this)) {
            try {
                if (f14134c == null) {
                    try {
                        Method declaredMethod = Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", float[].class, ViewGroup.class);
                        f14134c = declaredMethod;
                        if (declaredMethod != null) {
                            declaredMethod.setAccessible(true);
                            return;
                        }
                        throw new IllegalStateException("Required value was null.");
                    } catch (ClassNotFoundException unused) {
                        s sVar = s.f12996a;
                    } catch (NoSuchMethodException unused2) {
                        s sVar2 = s.f12996a;
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public final boolean l(View view, View view2) {
        if (R1.a.b(this)) {
            return false;
        }
        try {
            i.f("view", view);
            if (!view.getClass().getName().equals("com.facebook.react.views.view.ReactViewGroup")) {
                return false;
            }
            float[] fArr = null;
            if (!R1.a.b(this)) {
                try {
                    view.getLocationOnScreen(new int[2]);
                    fArr = new float[]{r4[0], r4[1]};
                } catch (Throwable th) {
                    R1.a.a(th, this);
                }
            }
            View j = j(fArr, view2);
            if (j == null) {
                return false;
            }
            if (j.getId() != view.getId()) {
                return false;
            }
            return true;
        } catch (Throwable th2) {
            R1.a.a(th2, this);
            return false;
        }
    }
}
