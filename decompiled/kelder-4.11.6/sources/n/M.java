package n;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f11066a;

    /* renamed from: b, reason: collision with root package name */
    public static final Method f11067b;

    /* renamed from: c, reason: collision with root package name */
    public static final Method f11068c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f11069d;

    static {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Class cls3 = Float.TYPE;
            Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
            f11066a = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
            f11067b = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
            f11068c = declaredMethod3;
            declaredMethod3.setAccessible(true);
            f11069d = true;
        } catch (NoSuchMethodException e6) {
            e6.printStackTrace();
        }
    }
}
