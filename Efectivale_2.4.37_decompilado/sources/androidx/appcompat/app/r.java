package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import androidx.annotation.DoNotInline;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class r {

    /* renamed from: a, reason: collision with root package name */
    private static Field f778a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f779b;

    /* renamed from: c, reason: collision with root package name */
    private static Class f780c;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f781d;

    /* renamed from: e, reason: collision with root package name */
    private static Field f782e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f783f;

    /* renamed from: g, reason: collision with root package name */
    private static Field f784g;

    /* renamed from: h, reason: collision with root package name */
    private static boolean f785h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {
        @DoNotInline
        static void a(LongSparseArray longSparseArray) {
            longSparseArray.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Resources resources) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 28) {
            return;
        }
        if (i6 >= 24) {
            c(resources);
        } else {
            b(resources);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void b(Resources resources) {
        Object obj;
        if (!f779b) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f778a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e6) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e6);
            }
            f779b = true;
        }
        Field field = f778a;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e7) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e7);
            }
            if (obj != null) {
                return;
            }
            d(obj);
            return;
        }
        obj = null;
        if (obj != null) {
        }
    }

    private static void c(Resources resources) {
        Object obj;
        if (!f785h) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f784g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e6) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e6);
            }
            f785h = true;
        }
        Field field = f784g;
        if (field != null) {
            Object obj2 = null;
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException e7) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e7);
                obj = null;
            }
            if (obj != null) {
                if (!f779b) {
                    try {
                        Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                        f778a = declaredField2;
                        declaredField2.setAccessible(true);
                    } catch (NoSuchFieldException e8) {
                        Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e8);
                    }
                    f779b = true;
                }
                Field field2 = f778a;
                if (field2 != null) {
                    try {
                        obj2 = field2.get(obj);
                    } catch (IllegalAccessException e9) {
                        Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e9);
                    }
                }
                if (obj2 != null) {
                    d(obj2);
                }
            }
        }
    }

    private static void d(Object obj) {
        LongSparseArray longSparseArray;
        if (!f781d) {
            try {
                f780c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e6) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e6);
            }
            f781d = true;
        }
        Class cls = f780c;
        if (cls != null) {
            if (!f783f) {
                try {
                    Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                    f782e = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException e7) {
                    Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e7);
                }
                f783f = true;
            }
            Field field = f782e;
            if (field != null) {
                try {
                    longSparseArray = (LongSparseArray) field.get(obj);
                } catch (IllegalAccessException e8) {
                    Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e8);
                    longSparseArray = null;
                }
                if (longSparseArray != null) {
                    a.a(longSparseArray);
                }
            }
        }
    }
}
