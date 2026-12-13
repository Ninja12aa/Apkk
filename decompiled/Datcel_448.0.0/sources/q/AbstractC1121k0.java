package q;

import android.graphics.drawable.Drawable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: q.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1121k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f15326a;

    /* renamed from: b, reason: collision with root package name */
    public static final Method f15327b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f15328c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f15329d;

    /* renamed from: e, reason: collision with root package name */
    public static final Field f15330e;

    /* renamed from: f, reason: collision with root package name */
    public static final Field f15331f;

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    static {
        Method method;
        Field field;
        Field field2;
        Field field3;
        Field field4;
        boolean z8;
        Class<?> cls;
        try {
            cls = Class.forName("android.graphics.Insets");
            method = Drawable.class.getMethod("getOpticalInsets", new Class[0]);
            try {
                field = cls.getField("left");
            } catch (ClassNotFoundException unused) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z8 = false;
                if (z8) {
                }
            } catch (NoSuchFieldException unused2) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z8 = false;
                if (z8) {
                }
            } catch (NoSuchMethodException unused3) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z8 = false;
                if (z8) {
                }
            }
        } catch (ClassNotFoundException unused4) {
            method = null;
            field = null;
        } catch (NoSuchFieldException unused5) {
            method = null;
            field = null;
        } catch (NoSuchMethodException unused6) {
            method = null;
            field = null;
        }
        try {
            field2 = cls.getField("top");
            try {
                field3 = cls.getField("right");
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused7) {
                field3 = null;
            }
            try {
                field4 = cls.getField("bottom");
                z8 = true;
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused8) {
                field4 = null;
                z8 = false;
                if (z8) {
                }
            }
        } catch (ClassNotFoundException unused9) {
            field2 = null;
            field3 = field2;
            field4 = null;
            z8 = false;
            if (z8) {
            }
        } catch (NoSuchFieldException unused10) {
            field2 = null;
            field3 = field2;
            field4 = null;
            z8 = false;
            if (z8) {
            }
        } catch (NoSuchMethodException unused11) {
            field2 = null;
            field3 = field2;
            field4 = null;
            z8 = false;
            if (z8) {
            }
        }
        if (z8) {
            f15327b = null;
            f15328c = null;
            f15329d = null;
            f15330e = null;
            f15331f = null;
            f15326a = false;
            return;
        }
        f15327b = method;
        f15328c = field;
        f15329d = field2;
        f15330e = field3;
        f15331f = field4;
        f15326a = true;
    }
}
