package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.b0;
import androidx.appcompat.widget.m0;
import androidx.appcompat.widget.w;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class l {

    /* renamed from: b, reason: collision with root package name */
    private static final Class[] f759b = {Context.class, AttributeSet.class};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f760c = {R.attr.onClick};

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f761d = {R.attr.accessibilityHeading};

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f762e = {R.attr.accessibilityPaneTitle};

    /* renamed from: f, reason: collision with root package name */
    private static final int[] f763f = {R.attr.screenReaderFocusable};

    /* renamed from: g, reason: collision with root package name */
    private static final String[] f764g = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: h, reason: collision with root package name */
    private static final k.g f765h = new k.g();

    /* renamed from: a, reason: collision with root package name */
    private final Object[] f766a = new Object[2];

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        private final View f767b;

        /* renamed from: e, reason: collision with root package name */
        private final String f768e;

        /* renamed from: f, reason: collision with root package name */
        private Method f769f;

        /* renamed from: g, reason: collision with root package name */
        private Context f770g;

        public a(View view, String str) {
            this.f767b = view;
            this.f768e = str;
        }

        private void a(Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f768e, View.class)) != null) {
                        this.f769f = method;
                        this.f770g = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                if (context instanceof ContextWrapper) {
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    context = null;
                }
            }
            int id = this.f767b.getId();
            if (id == -1) {
                str = "";
            } else {
                str = " with id '" + this.f767b.getContext().getResources().getResourceEntryName(id) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f768e + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f767b.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f769f == null) {
                a(this.f767b.getContext());
            }
            try {
                this.f769f.invoke(this.f770g, view);
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e6);
            } catch (InvocationTargetException e7) {
                throw new IllegalStateException("Could not execute method for android:onClick", e7);
            }
        }
    }

    private void a(Context context, View view, AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT > 28) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f761d);
        if (obtainStyledAttributes.hasValue(0)) {
            ViewCompat.q0(view, obtainStyledAttributes.getBoolean(0, false));
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f762e);
        if (obtainStyledAttributes2.hasValue(0)) {
            ViewCompat.s0(view, obtainStyledAttributes2.getString(0));
        }
        obtainStyledAttributes2.recycle();
        TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f763f);
        if (obtainStyledAttributes3.hasValue(0)) {
            ViewCompat.E0(view, obtainStyledAttributes3.getBoolean(0, false));
        }
        obtainStyledAttributes3.recycle();
    }

    private void b(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && ViewCompat.P(view)) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f760c);
            String string = obtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new a(view, string));
            }
            obtainStyledAttributes.recycle();
        }
    }

    private View s(Context context, String str, String str2) {
        String str3;
        k.g gVar = f765h;
        Constructor constructor = (Constructor) gVar.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f759b);
            gVar.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f766a);
    }

    private View t(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f766a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 == str.indexOf(46)) {
                int i6 = 0;
                while (true) {
                    String[] strArr = f764g;
                    if (i6 >= strArr.length) {
                        return null;
                    }
                    View s6 = s(context, str, strArr[i6]);
                    if (s6 != null) {
                        return s6;
                    }
                    i6++;
                }
            } else {
                return s(context, str, null);
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.f766a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    private static Context u(Context context, AttributeSet attributeSet, boolean z6, boolean z7) {
        int i6;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.j.f5654s3, 0, 0);
        if (z6) {
            i6 = obtainStyledAttributes.getResourceId(c.j.f5659t3, 0);
        } else {
            i6 = 0;
        }
        if (z7 && i6 == 0 && (i6 = obtainStyledAttributes.getResourceId(c.j.f5664u3, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        if (i6 != 0 && (!(context instanceof androidx.appcompat.view.b) || ((androidx.appcompat.view.b) context).c() != i6)) {
            return new androidx.appcompat.view.b(context, i6);
        }
        return context;
    }

    private void v(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    protected androidx.appcompat.widget.c c(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.c(context, attributeSet);
    }

    protected androidx.appcompat.widget.e d(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.e(context, attributeSet);
    }

    protected androidx.appcompat.widget.f e(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.f(context, attributeSet);
    }

    protected androidx.appcompat.widget.g f(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.g(context, attributeSet);
    }

    protected androidx.appcompat.widget.k g(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.k(context, attributeSet);
    }

    protected androidx.appcompat.widget.o h(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.o(context, attributeSet);
    }

    protected AppCompatImageView i(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    protected androidx.appcompat.widget.q j(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.q(context, attributeSet);
    }

    protected androidx.appcompat.widget.t k(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.t(context, attributeSet);
    }

    protected androidx.appcompat.widget.u l(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.u(context, attributeSet);
    }

    protected w m(Context context, AttributeSet attributeSet) {
        return new w(context, attributeSet);
    }

    protected AppCompatSpinner n(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    protected AppCompatTextView o(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    protected b0 p(Context context, AttributeSet attributeSet) {
        return new b0(context, attributeSet);
    }

    protected View q(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    public final View r(View view, String str, Context context, AttributeSet attributeSet, boolean z6, boolean z7, boolean z8, boolean z9) {
        Context context2;
        View l6;
        if (z6 && view != null) {
            context2 = view.getContext();
        } else {
            context2 = context;
        }
        if (z7 || z8) {
            context2 = u(context2, attributeSet, z7, z8);
        }
        if (z9) {
            context2 = m0.b(context2);
        }
        str.getClass();
        char c7 = 65535;
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    c7 = 0;
                    break;
                }
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    c7 = 1;
                    break;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    c7 = 2;
                    break;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    c7 = 3;
                    break;
                }
                break;
            case -937446323:
                if (str.equals("ImageButton")) {
                    c7 = 4;
                    break;
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    c7 = 5;
                    break;
                }
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    c7 = 6;
                    break;
                }
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    c7 = 7;
                    break;
                }
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    c7 = '\b';
                    break;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    c7 = '\t';
                    break;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    c7 = '\n';
                    break;
                }
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    c7 = 11;
                    break;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    c7 = '\f';
                    break;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    c7 = '\r';
                    break;
                }
                break;
        }
        switch (c7) {
            case 0:
                l6 = l(context2, attributeSet);
                v(l6, str);
                break;
            case 1:
                l6 = f(context2, attributeSet);
                v(l6, str);
                break;
            case 2:
                l6 = j(context2, attributeSet);
                v(l6, str);
                break;
            case 3:
                l6 = o(context2, attributeSet);
                v(l6, str);
                break;
            case 4:
                l6 = h(context2, attributeSet);
                v(l6, str);
                break;
            case 5:
                l6 = m(context2, attributeSet);
                v(l6, str);
                break;
            case 6:
                l6 = n(context2, attributeSet);
                v(l6, str);
                break;
            case 7:
                l6 = k(context2, attributeSet);
                v(l6, str);
                break;
            case '\b':
                l6 = p(context2, attributeSet);
                v(l6, str);
                break;
            case '\t':
                l6 = i(context2, attributeSet);
                v(l6, str);
                break;
            case '\n':
                l6 = c(context2, attributeSet);
                v(l6, str);
                break;
            case 11:
                l6 = e(context2, attributeSet);
                v(l6, str);
                break;
            case '\f':
                l6 = g(context2, attributeSet);
                v(l6, str);
                break;
            case '\r':
                l6 = d(context2, attributeSet);
                v(l6, str);
                break;
            default:
                l6 = q(context2, str, attributeSet);
                break;
        }
        if (l6 == null && context != context2) {
            l6 = t(context2, str, attributeSet);
        }
        if (l6 != null) {
            b(l6, attributeSet);
            a(context2, l6, attributeSet);
        }
        return l6;
    }
}
