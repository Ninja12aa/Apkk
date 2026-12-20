package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.core.content.res.e;
import androidx.core.content.res.h;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f2770a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    private static final WeakHashMap f2771b = new WeakHashMap(0);

    /* renamed from: c, reason: collision with root package name */
    private static final Object f2772c = new Object();

    static class a {
        static Drawable a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getDrawable(i10, theme);
        }

        static Drawable b(Resources resources, int i10, int i11, Resources.Theme theme) {
            return resources.getDrawableForDensity(i10, i11, theme);
        }
    }

    static class b {
        static int a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getColor(i10, theme);
        }

        static ColorStateList b(Resources resources, int i10, Resources.Theme theme) {
            return resources.getColorStateList(i10, theme);
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        final ColorStateList f2773a;

        /* renamed from: b, reason: collision with root package name */
        final Configuration f2774b;

        /* renamed from: c, reason: collision with root package name */
        final int f2775c;

        c(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f2773a = colorStateList;
            this.f2774b = configuration;
            this.f2775c = theme == null ? 0 : theme.hashCode();
        }
    }

    private static final class d {

        /* renamed from: a, reason: collision with root package name */
        final Resources f2776a;

        /* renamed from: b, reason: collision with root package name */
        final Resources.Theme f2777b;

        d(Resources resources, Resources.Theme theme) {
            this.f2776a = resources;
            this.f2777b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f2776a.equals(dVar.f2776a) && androidx.core.util.c.a(this.f2777b, dVar.f2777b);
        }

        public int hashCode() {
            return androidx.core.util.c.b(this.f2776a, this.f2777b);
        }
    }

    public static abstract class e {
        public static Handler getHandler(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public final void callbackFailAsync(final int i10, Handler handler) {
            getHandler(handler).post(new Runnable() { // from class: androidx.core.content.res.j
                @Override // java.lang.Runnable
                public final void run() {
                    h.e.this.c(i10);
                }
            });
        }

        public final void callbackSuccessAsync(final Typeface typeface, Handler handler) {
            getHandler(handler).post(new Runnable() { // from class: androidx.core.content.res.i
                @Override // java.lang.Runnable
                public final void run() {
                    h.e.this.d(typeface);
                }
            });
        }

        /* renamed from: onFontRetrievalFailed, reason: merged with bridge method [inline-methods] */
        public abstract void c(int i10);

        /* renamed from: onFontRetrieved, reason: merged with bridge method [inline-methods] */
        public abstract void d(Typeface typeface);
    }

    public static final class f {

        static class a {

            /* renamed from: a, reason: collision with root package name */
            private static final Object f2778a = new Object();

            /* renamed from: b, reason: collision with root package name */
            private static Method f2779b;

            /* renamed from: c, reason: collision with root package name */
            private static boolean f2780c;

            static void a(Resources.Theme theme) {
                synchronized (f2778a) {
                    if (!f2780c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                            f2779b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e10) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e10);
                        }
                        f2780c = true;
                    }
                    Method method = f2779b;
                    if (method != null) {
                        try {
                            method.invoke(theme, new Object[0]);
                        } catch (IllegalAccessException | InvocationTargetException e11) {
                            Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e11);
                            f2779b = null;
                        }
                    }
                }
            }
        }

        static class b {
            static void a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        public static void a(Resources.Theme theme) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 29) {
                b.a(theme);
            } else if (i10 >= 23) {
                a.a(theme);
            }
        }
    }

    private static void a(d dVar, int i10, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f2772c) {
            try {
                WeakHashMap weakHashMap = f2771b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(dVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(dVar, sparseArray);
                }
                sparseArray.append(i10, new c(colorStateList, dVar.f2776a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
    
        if (r2.f2775c == r5.hashCode()) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ColorStateList b(d dVar, int i10) {
        c cVar;
        synchronized (f2772c) {
            try {
                SparseArray sparseArray = (SparseArray) f2771b.get(dVar);
                if (sparseArray != null && sparseArray.size() > 0 && (cVar = (c) sparseArray.get(i10)) != null) {
                    if (cVar.f2774b.equals(dVar.f2776a.getConfiguration())) {
                        Resources.Theme theme = dVar.f2777b;
                        if (theme == null) {
                            if (cVar.f2775c != 0) {
                            }
                            return cVar.f2773a;
                        }
                        if (theme != null) {
                        }
                    }
                    sparseArray.remove(i10);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface c(Context context, int i10) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i10, new TypedValue(), 0, null, null, false, true);
    }

    public static ColorStateList d(Resources resources, int i10, Resources.Theme theme) {
        d dVar = new d(resources, theme);
        ColorStateList b10 = b(dVar, i10);
        if (b10 != null) {
            return b10;
        }
        ColorStateList k10 = k(resources, i10, theme);
        if (k10 == null) {
            return Build.VERSION.SDK_INT >= 23 ? b.b(resources, i10, theme) : resources.getColorStateList(i10);
        }
        a(dVar, i10, k10, theme);
        return k10;
    }

    public static Drawable e(Resources resources, int i10, Resources.Theme theme) {
        return a.a(resources, i10, theme);
    }

    public static Drawable f(Resources resources, int i10, int i11, Resources.Theme theme) {
        return a.b(resources, i10, i11, theme);
    }

    public static Typeface g(Context context, int i10) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i10, new TypedValue(), 0, null, null, false, false);
    }

    public static Typeface h(Context context, int i10, TypedValue typedValue, int i11, e eVar) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i10, typedValue, i11, eVar, null, true, false);
    }

    public static void i(Context context, int i10, e eVar, Handler handler) {
        androidx.core.util.h.g(eVar);
        if (context.isRestricted()) {
            eVar.callbackFailAsync(-4, handler);
        } else {
            m(context, i10, new TypedValue(), 0, eVar, handler, false, false);
        }
    }

    private static TypedValue j() {
        ThreadLocal threadLocal = f2770a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    private static ColorStateList k(Resources resources, int i10, Resources.Theme theme) {
        if (l(resources, i10)) {
            return null;
        }
        try {
            return androidx.core.content.res.c.a(resources, resources.getXml(i10), theme);
        } catch (Exception e10) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e10);
            return null;
        }
    }

    private static boolean l(Resources resources, int i10) {
        TypedValue j10 = j();
        resources.getValue(i10, j10, true);
        int i11 = j10.type;
        return i11 >= 28 && i11 <= 31;
    }

    private static Typeface m(Context context, int i10, TypedValue typedValue, int i11, e eVar, Handler handler, boolean z10, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        Typeface n10 = n(context, resources, typedValue, i10, i11, eVar, handler, z10, z11);
        if (n10 != null || eVar != null || z11) {
            return n10;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i10) + " could not be retrieved.");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Typeface n(Context context, Resources resources, TypedValue typedValue, int i10, int i11, e eVar, Handler handler, boolean z10, boolean z11) {
        StringBuilder sb2;
        String str;
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i10) + "\" (" + Integer.toHexString(i10) + ") is not a Font: " + typedValue);
        }
        String charSequence2 = charSequence.toString();
        int i12 = 0;
        if (!charSequence2.startsWith("res/")) {
            if (eVar != null) {
                eVar.callbackFailAsync(-3, handler);
            }
            return null;
        }
        Typeface f10 = androidx.core.graphics.h.f(resources, i10, charSequence2, typedValue.assetCookie, i11);
        if (f10 != null) {
            if (eVar != null) {
                eVar.callbackSuccessAsync(f10, handler);
            }
            return f10;
        }
        if (z11) {
            return null;
        }
        try {
        } catch (IOException e10) {
            e = e10;
            i12 = -3;
        } catch (XmlPullParserException e11) {
            e = e11;
            i12 = -3;
        }
        try {
            if (!charSequence2.toLowerCase().endsWith(".xml")) {
                Typeface d10 = androidx.core.graphics.h.d(context, resources, i10, charSequence2, typedValue.assetCookie, i11);
                if (eVar != null) {
                    if (d10 != null) {
                        eVar.callbackSuccessAsync(d10, handler);
                    } else {
                        eVar.callbackFailAsync(-3, handler);
                    }
                }
                return d10;
            }
            e.b b10 = androidx.core.content.res.e.b(resources.getXml(i10), resources);
            if (b10 != null) {
                return androidx.core.graphics.h.c(context, b10, resources, i10, charSequence2, typedValue.assetCookie, i11, eVar, handler, z10);
            }
            Log.e("ResourcesCompat", "Failed to find font-family tag");
            if (eVar != null) {
                eVar.callbackFailAsync(-3, handler);
            }
            return null;
        } catch (IOException e12) {
            e = e12;
            sb2 = new StringBuilder();
            str = "Failed to read xml resource ";
            sb2.append(str);
            sb2.append(charSequence2);
            Log.e("ResourcesCompat", sb2.toString(), e);
            if (eVar != null) {
                return null;
            }
            eVar.callbackFailAsync(i12, handler);
            return null;
        } catch (XmlPullParserException e13) {
            e = e13;
            sb2 = new StringBuilder();
            str = "Failed to parse xml resource ";
            sb2.append(str);
            sb2.append(charSequence2);
            Log.e("ResourcesCompat", sb2.toString(), e);
            if (eVar != null) {
            }
        }
    }
}
