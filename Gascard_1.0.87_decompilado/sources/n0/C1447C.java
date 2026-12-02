package n0;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import f0.C0929b;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n0.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1447C extends AbstractC1452H {

    /* renamed from: c, reason: collision with root package name */
    public static Field f12036c = null;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f12037d = false;

    /* renamed from: e, reason: collision with root package name */
    public static Constructor f12038e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f12039f = false;

    /* renamed from: a, reason: collision with root package name */
    public WindowInsets f12040a;

    /* renamed from: b, reason: collision with root package name */
    public C0929b f12041b;

    public C1447C() {
        this.f12040a = e();
    }

    private static WindowInsets e() {
        if (!f12037d) {
            try {
                f12036c = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e5);
            }
            f12037d = true;
        }
        Field field = f12036c;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e6) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e6);
            }
        }
        if (!f12039f) {
            try {
                f12038e = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e7) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e7);
            }
            f12039f = true;
        }
        Constructor constructor = f12038e;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e8) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e8);
            }
        }
        return null;
    }

    @Override // n0.AbstractC1452H
    public T b() {
        a();
        T c6 = T.c(null, this.f12040a);
        P p6 = c6.f12062a;
        p6.o(null);
        p6.q(this.f12041b);
        return c6;
    }

    @Override // n0.AbstractC1452H
    public void c(C0929b c0929b) {
        this.f12041b = c0929b;
    }

    @Override // n0.AbstractC1452H
    public void d(C0929b c0929b) {
        WindowInsets windowInsets = this.f12040a;
        if (windowInsets != null) {
            this.f12040a = windowInsets.replaceSystemWindowInsets(c0929b.f7367a, c0929b.f7368b, c0929b.f7369c, c0929b.f7370d);
        }
    }

    public C1447C(T t6) {
        super(t6);
        this.f12040a = t6.b();
    }
}
