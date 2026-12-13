package v2;

import J2.N;
import U.InterfaceC0285j;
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
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.k;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q2.s;

/* renamed from: v2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1389e {

    /* renamed from: a, reason: collision with root package name */
    public static final C1389e f17102a = new C1389e();

    /* renamed from: b, reason: collision with root package name */
    public static WeakReference f17103b = new WeakReference(null);

    /* renamed from: c, reason: collision with root package name */
    public static Method f17104c;

    public static final ArrayList a(View view) {
        if (O2.a.b(C1389e.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof ViewGroup) {
                int childCount = ((ViewGroup) view).getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    arrayList.add(((ViewGroup) view).getChildAt(i9));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            O2.a.a(th, C1389e.class);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0063, code lost:
    
        if (r7.isInstance(r3) != false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008f A[Catch: all -> 0x0089, TryCatch #1 {all -> 0x0089, blocks: (B:6:0x000a, B:9:0x0016, B:11:0x001c, B:12:0x001e, B:15:0x006b, B:17:0x006f, B:19:0x0075, B:21:0x007b, B:22:0x008b, B:24:0x008f, B:27:0x007e, B:29:0x0082, B:31:0x0092, B:33:0x0096, B:36:0x009b, B:38:0x009f, B:40:0x00a3, B:42:0x00a7, B:44:0x00aa, B:46:0x00ae, B:82:0x0068, B:55:0x0027, B:59:0x0030, B:64:0x0046, B:67:0x004f, B:71:0x005f, B:33:0x005a, B:79:0x0040), top: B:5:0x000a, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x005f A[Catch: all -> 0x004d, TRY_LEAVE, TryCatch #2 {all -> 0x004d, blocks: (B:55:0x0027, B:59:0x0030, B:64:0x0046, B:67:0x004f, B:71:0x005f, B:33:0x005a, B:79:0x0040, B:75:0x003a), top: B:54:0x0027, outer: #1, inners: #4 }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int b(View view) {
        Class<?> cls;
        Class cls2;
        int i9;
        if (O2.a.b(C1389e.class)) {
            return 0;
        }
        try {
            k.f(view, "view");
            int i10 = view instanceof ImageView ? 2 : 0;
            if (view.isClickable()) {
                i10 |= 32;
            }
            boolean b9 = O2.a.b(C1389e.class);
            C1389e c1389e = f17102a;
            if (!b9) {
                try {
                    ViewParent parent = view.getParent();
                    if (!(parent instanceof AdapterView)) {
                        if (!O2.a.b(c1389e)) {
                            try {
                                cls = Class.forName("android.support.v4.view.NestedScrollingChild");
                            } catch (ClassNotFoundException unused) {
                            } catch (Throwable th) {
                                O2.a.a(th, c1389e);
                            }
                            if (cls != null || !cls.isInstance(parent)) {
                                cls2 = O2.a.b(c1389e) ? null : InterfaceC0285j.class;
                                if (cls2 != null) {
                                }
                            }
                        }
                        cls = null;
                        if (cls != null) {
                        }
                        if (O2.a.b(c1389e)) {
                        }
                        if (cls2 != null) {
                        }
                    }
                    i10 |= 512;
                } catch (Throwable th2) {
                    O2.a.a(th2, C1389e.class);
                }
            }
            if (!(view instanceof TextView)) {
                if (!(view instanceof Spinner) && !(view instanceof DatePicker)) {
                    return view instanceof RatingBar ? i10 | 65536 : view instanceof RadioGroup ? i10 | 16384 : ((view instanceof ViewGroup) && c1389e.l(view, (View) f17103b.get())) ? i10 | 64 : i10;
                }
                return i10 | 4096;
            }
            int i11 = i10 | 1025;
            if (view instanceof Button) {
                i11 = i10 | 1029;
                if (view instanceof Switch) {
                    i9 = i10 | 9221;
                } else if (view instanceof CheckBox) {
                    i9 = i10 | 33797;
                }
                return !(view instanceof EditText) ? i9 | 2048 : i9;
            }
            i9 = i11;
            if (!(view instanceof EditText)) {
            }
        } catch (Throwable th3) {
            O2.a.a(th3, C1389e.class);
            return 0;
        }
    }

    public static final JSONObject c(View view) {
        if (O2.a.b(C1389e.class)) {
            return null;
        }
        try {
            k.f(view, "view");
            if (view.getClass().getName().equals("com.facebook.react.ReactRootView")) {
                f17103b = new WeakReference(view);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                m(view, jSONObject);
                JSONArray jSONArray = new JSONArray();
                ArrayList a2 = a(view);
                int size = a2.size();
                for (int i9 = 0; i9 < size; i9++) {
                    jSONArray.put(c((View) a2.get(i9)));
                }
                jSONObject.put("childviews", jSONArray);
                return jSONObject;
            } catch (JSONException e9) {
                Log.e("v2.e", "Failed to create JSONObject for view.", e9);
                return jSONObject;
            }
        } catch (Throwable th) {
            O2.a.a(th, C1389e.class);
            return null;
        }
    }

    public static final View.OnClickListener e(View view) {
        Field declaredField;
        if (O2.a.b(C1389e.class)) {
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
            k.d(obj2, "null cannot be cast to non-null type android.view.View.OnClickListener");
            return (View.OnClickListener) obj2;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        } catch (Throwable th) {
            O2.a.a(th, C1389e.class);
            return null;
        }
    }

    public static final View.OnTouchListener f(View view) {
        Field declaredField;
        try {
            if (!O2.a.b(C1389e.class)) {
                try {
                    Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    if (declaredField2 != null) {
                        declaredField2.setAccessible(true);
                    }
                    Object obj = declaredField2.get(view);
                    if (obj != null && (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener")) != null) {
                        declaredField.setAccessible(true);
                        Object obj2 = declaredField.get(obj);
                        k.d(obj2, "null cannot be cast to non-null type android.view.View.OnTouchListener");
                        return (View.OnTouchListener) obj2;
                    }
                } catch (ClassNotFoundException unused) {
                    s sVar = s.f15565a;
                } catch (IllegalAccessException unused2) {
                    s sVar2 = s.f15565a;
                } catch (NoSuchFieldException unused3) {
                    s sVar3 = s.f15565a;
                }
            }
            return null;
        } catch (Throwable th) {
            O2.a.a(th, C1389e.class);
            return null;
        }
    }

    public static final String g(View view) {
        if (O2.a.b(C1389e.class)) {
            return null;
        }
        try {
            CharSequence hint = view instanceof EditText ? ((EditText) view).getHint() : view instanceof TextView ? ((TextView) view).getHint() : null;
            if (hint == null) {
                return StringUtils.EMPTY;
            }
            String obj = hint.toString();
            return obj == null ? StringUtils.EMPTY : obj;
        } catch (Throwable th) {
            O2.a.a(th, C1389e.class);
            return null;
        }
    }

    public static final ViewGroup h(View view) {
        if (!O2.a.b(C1389e.class)) {
            try {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    return (ViewGroup) parent;
                }
            } catch (Throwable th) {
                O2.a.a(th, C1389e.class);
                return null;
            }
        }
        return null;
    }

    public static final String i(View view) {
        CharSequence valueOf;
        Object selectedItem;
        if (O2.a.b(C1389e.class)) {
            return null;
        }
        try {
            if (view instanceof TextView) {
                valueOf = ((TextView) view).getText();
                if (view instanceof Switch) {
                    valueOf = ((Switch) view).isChecked() ? "1" : "0";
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
                k.e(currentHour, "view.currentHour");
                int intValue = currentHour.intValue();
                Integer currentMinute = ((TimePicker) view).getCurrentMinute();
                k.e(currentMinute, "view.currentMinute");
                valueOf = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(intValue), Integer.valueOf(currentMinute.intValue())}, 2));
            } else if (view instanceof RadioGroup) {
                int checkedRadioButtonId = ((RadioGroup) view).getCheckedRadioButtonId();
                int childCount = ((RadioGroup) view).getChildCount();
                for (int i9 = 0; i9 < childCount; i9++) {
                    View childAt = ((RadioGroup) view).getChildAt(i9);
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
            if (valueOf == null) {
                return StringUtils.EMPTY;
            }
            String obj = valueOf.toString();
            return obj == null ? StringUtils.EMPTY : obj;
        } catch (Throwable th) {
            O2.a.a(th, C1389e.class);
            return null;
        }
    }

    public static final void m(View view, JSONObject jSONObject) {
        if (O2.a.b(C1389e.class)) {
            return;
        }
        try {
            k.f(view, "view");
            try {
                String i9 = i(view);
                String g2 = g(view);
                Object tag = view.getTag();
                CharSequence contentDescription = view.getContentDescription();
                jSONObject.put("classname", view.getClass().getCanonicalName());
                jSONObject.put("classtypebitmask", b(view));
                jSONObject.put("id", view.getId());
                if (C1388d.b(view)) {
                    jSONObject.put("text", StringUtils.EMPTY);
                    jSONObject.put("is_user_input", true);
                } else {
                    jSONObject.put("text", N.e(N.N(i9)));
                }
                jSONObject.put("hint", N.e(N.N(g2)));
                if (tag != null) {
                    jSONObject.put("tag", N.e(N.N(tag.toString())));
                }
                if (contentDescription != null) {
                    jSONObject.put("description", N.e(N.N(contentDescription.toString())));
                }
                jSONObject.put("dimension", f17102a.d(view));
            } catch (JSONException unused) {
                s sVar = s.f15565a;
            }
        } catch (Throwable th) {
            O2.a.a(th, C1389e.class);
        }
    }

    public final JSONObject d(View view) {
        if (O2.a.b(this)) {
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
            } catch (JSONException e9) {
                Log.e("v2.e", "Failed to create JSONObject for dimension.", e9);
                return jSONObject;
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    public final View j(float[] fArr, View view) {
        if (!O2.a.b(this)) {
            try {
                k();
                Method method = f17104c;
                if (method != null && view != null) {
                    try {
                        Object invoke = method.invoke(null, fArr, view);
                        k.d(invoke, "null cannot be cast to non-null type android.view.View");
                        View view2 = (View) invoke;
                        if (view2.getId() > 0) {
                            Object parent = view2.getParent();
                            k.d(parent, "null cannot be cast to non-null type android.view.View");
                            return (View) parent;
                        }
                    } catch (IllegalAccessException unused) {
                        s sVar = s.f15565a;
                    } catch (InvocationTargetException unused2) {
                        s sVar2 = s.f15565a;
                    }
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final void k() {
        if (O2.a.b(this)) {
            return;
        }
        try {
            if (f17104c != null) {
                return;
            }
            try {
                Method declaredMethod = Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", float[].class, ViewGroup.class);
                f17104c = declaredMethod;
                if (declaredMethod == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                declaredMethod.setAccessible(true);
            } catch (ClassNotFoundException unused) {
                s sVar = s.f15565a;
            } catch (NoSuchMethodException unused2) {
                s sVar2 = s.f15565a;
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final boolean l(View view, View view2) {
        if (!O2.a.b(this)) {
            try {
                k.f(view, "view");
                if (view.getClass().getName().equals("com.facebook.react.views.view.ReactViewGroup")) {
                    float[] fArr = null;
                    if (!O2.a.b(this)) {
                        try {
                            view.getLocationOnScreen(new int[2]);
                            fArr = new float[]{r2[0], r2[1]};
                        } catch (Throwable th) {
                            O2.a.a(th, this);
                        }
                    }
                    View j9 = j(fArr, view2);
                    if (j9 != null) {
                        if (j9.getId() == view.getId()) {
                            return true;
                        }
                    }
                    return false;
                }
            } catch (Throwable th2) {
                O2.a.a(th2, this);
                return false;
            }
        }
        return false;
    }
}
