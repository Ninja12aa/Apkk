package p253q;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: DrawableUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f34605a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f34606b = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Rect f34607c = new Rect();

    /* JADX INFO: compiled from: DrawableUtils.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final boolean f34608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f34609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Field f34610c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Field f34611d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Field f34612e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Field f34613f;

        /* JADX WARN: Code duplicated, block: B:25:0x004a  */
        /* JADX WARN: Code duplicated, block: B:26:0x0057  */
        static {
            Method method;
            Field field;
            Field field2;
            Field field3;
            Field field4;
            boolean z10;
            try {
                Class<?> cls = Class.forName("android.graphics.Insets");
                method = Drawable.class.getMethod("getOpticalInsets", null);
                try {
                    field = cls.getField("left");
                    try {
                        field2 = cls.getField("top");
                        try {
                            field3 = cls.getField("right");
                            try {
                                field4 = cls.getField("bottom");
                                z10 = true;
                            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                                field4 = null;
                                z10 = false;
                            }
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                            field3 = null;
                        }
                    } catch (ClassNotFoundException unused3) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            f34609b = method;
                            f34610c = field;
                            f34611d = field2;
                            f34612e = field3;
                            f34613f = field4;
                            f34608a = true;
                            return;
                        }
                        f34609b = null;
                        f34610c = null;
                        f34611d = null;
                        f34612e = null;
                        f34613f = null;
                        f34608a = false;
                    } catch (NoSuchFieldException unused4) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            f34609b = method;
                            f34610c = field;
                            f34611d = field2;
                            f34612e = field3;
                            f34613f = field4;
                            f34608a = true;
                            return;
                        }
                        f34609b = null;
                        f34610c = null;
                        f34611d = null;
                        f34612e = null;
                        f34613f = null;
                        f34608a = false;
                    } catch (NoSuchMethodException unused5) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z10 = false;
                        if (z10) {
                            f34609b = method;
                            f34610c = field;
                            f34611d = field2;
                            f34612e = field3;
                            f34613f = field4;
                            f34608a = true;
                            return;
                        }
                        f34609b = null;
                        f34610c = null;
                        f34611d = null;
                        f34612e = null;
                        f34613f = null;
                        f34608a = false;
                    }
                } catch (ClassNotFoundException unused6) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f34609b = method;
                        f34610c = field;
                        f34611d = field2;
                        f34612e = field3;
                        f34613f = field4;
                        f34608a = true;
                        return;
                    }
                    f34609b = null;
                    f34610c = null;
                    f34611d = null;
                    f34612e = null;
                    f34613f = null;
                    f34608a = false;
                } catch (NoSuchFieldException unused7) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f34609b = method;
                        f34610c = field;
                        f34611d = field2;
                        f34612e = field3;
                        f34613f = field4;
                        f34608a = true;
                        return;
                    }
                    f34609b = null;
                    f34610c = null;
                    f34611d = null;
                    f34612e = null;
                    f34613f = null;
                    f34608a = false;
                } catch (NoSuchMethodException unused8) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                        f34609b = method;
                        f34610c = field;
                        f34611d = field2;
                        f34612e = field3;
                        f34613f = field4;
                        f34608a = true;
                        return;
                    }
                    f34609b = null;
                    f34610c = null;
                    f34611d = null;
                    f34612e = null;
                    f34613f = null;
                    f34608a = false;
                }
            } catch (ClassNotFoundException unused9) {
                method = null;
                field = null;
            } catch (NoSuchFieldException unused10) {
                method = null;
                field = null;
            } catch (NoSuchMethodException unused11) {
                method = null;
                field = null;
            }
            if (z10) {
                f34609b = method;
                f34610c = field;
                f34611d = field2;
                f34612e = field3;
                f34613f = field4;
                f34608a = true;
                return;
            }
            f34609b = null;
            f34610c = null;
            f34611d = null;
            f34612e = null;
            f34613f = null;
            f34608a = false;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: DrawableUtils.java */
    public static class b {
        private b() {
        }

        public static Insets a(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    private J() {
    }

    public static void a(@NonNull Drawable drawable) {
        String name = drawable.getClass().getName();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || i10 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f34605a);
        } else {
            drawable.setState(f34606b);
        }
        drawable.setState(state);
    }

    @NonNull
    public static Rect b(@NonNull Drawable drawable) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            Insets insetsA = b.a(drawable);
            return new Rect(insetsA.left, insetsA.top, insetsA.right, insetsA.bottom);
        }
        Drawable drawableB = p334v0.a.b(drawable);
        if (i10 >= 29) {
            boolean z10 = a.f34608a;
        } else if (a.f34608a) {
            try {
                Object objInvoke = a.f34609b.invoke(drawableB, null);
                if (objInvoke != null) {
                    return new Rect(a.f34610c.getInt(objInvoke), a.f34611d.getInt(objInvoke), a.f34612e.getInt(objInvoke), a.f34613f.getInt(objInvoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return f34607c;
    }

    public static PorterDuff.Mode c(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
