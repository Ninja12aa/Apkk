package k;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;
import q.C1095B;
import q.C1130p;
import q.C1132q;
import q.Z;
import x.C1432j;

/* renamed from: k.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0883C {

    /* renamed from: b, reason: collision with root package name */
    public static final Class[] f13471b = {Context.class, AttributeSet.class};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f13472c = {R.attr.onClick};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f13473d = {R.attr.accessibilityHeading};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f13474e = {R.attr.accessibilityPaneTitle};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f13475f = {R.attr.screenReaderFocusable};

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f13476g = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: h, reason: collision with root package name */
    public static final C1432j f13477h = new C1432j(0);

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f13478a = new Object[2];

    public C1130p a(Context context, AttributeSet attributeSet) {
        return new C1130p(context, attributeSet);
    }

    public C1132q b(Context context, AttributeSet attributeSet) {
        return new C1132q(context, attributeSet, com.linn.datcel.R.attr.buttonStyle);
    }

    public q.r c(Context context, AttributeSet attributeSet) {
        return new q.r(context, attributeSet, com.linn.datcel.R.attr.checkboxStyle);
    }

    public C1095B d(Context context, AttributeSet attributeSet) {
        return new C1095B(context, attributeSet);
    }

    public Z e(Context context, AttributeSet attributeSet) {
        return new Z(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String concat;
        C1432j c1432j = f13477h;
        Constructor constructor = (Constructor) c1432j.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    concat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                concat = str;
            }
            constructor = Class.forName(concat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f13471b);
            c1432j.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f13478a);
    }
}
