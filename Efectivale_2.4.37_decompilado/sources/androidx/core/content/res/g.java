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
import androidx.annotation.ColorRes;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.content.res.g;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f2708a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    private static final WeakHashMap f2709b = new WeakHashMap(0);

    /* renamed from: c, reason: collision with root package name */
    private static final Object f2710c = new Object();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a {
        @DoNotInline
        static Drawable a(Resources resources, int i6, Resources.Theme theme) {
            return resources.getDrawable(i6, theme);
        }

        @DoNotInline
        static Drawable b(Resources resources, int i6, int i7, Resources.Theme theme) {
            return resources.getDrawableForDensity(i6, i7, theme);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class b {
        @DoNotInline
        static int a(Resources resources, int i6, Resources.Theme theme) {
            return resources.getColor(i6, theme);
        }

        @NonNull
        @DoNotInline
        static ColorStateList b(@NonNull Resources resources, @ColorRes int i6, @Nullable Resources.Theme theme) {
            return resources.getColorStateList(i6, theme);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        final ColorStateList f2711a;

        /* renamed from: b, reason: collision with root package name */
        final Configuration f2712b;

        /* renamed from: c, reason: collision with root package name */
        final int f2713c;

        c(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            int hashCode;
            this.f2711a = colorStateList;
            this.f2712b = configuration;
            if (theme == null) {
                hashCode = 0;
            } else {
                hashCode = theme.hashCode();
            }
            this.f2713c = hashCode;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        final Resources f2714a;

        /* renamed from: b, reason: collision with root package name */
        final Resources.Theme f2715b;

        d(Resources resources, Resources.Theme theme) {
            this.f2714a = resources;
            this.f2715b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f2714a.equals(dVar.f2714a) && androidx.core.util.b.a(this.f2715b, dVar.f2715b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return androidx.core.util.b.b(this.f2714a, this.f2715b);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class e {
        public static Handler e(Handler handler) {
            if (handler == null) {
                return new Handler(Looper.getMainLooper());
            }
            return handler;
        }

        public final void c(final int i6, Handler handler) {
            e(handler).post(new Runnable() { // from class: androidx.core.content.res.i
                @Override // java.lang.Runnable
                public final void run() {
                    g.e.this.f(i6);
                }
            });
        }

        public final void d(final Typeface typeface, Handler handler) {
            e(handler).post(new Runnable() { // from class: androidx.core.content.res.h
                @Override // java.lang.Runnable
                public final void run() {
                    g.e.this.g(typeface);
                }
            });
        }

        public abstract void f(int i6);

        public abstract void g(Typeface typeface);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class f {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        static class a {

            /* renamed from: a, reason: collision with root package name */
            private static final Object f2716a = new Object();

            /* renamed from: b, reason: collision with root package name */
            private static Method f2717b;

            /* renamed from: c, reason: collision with root package name */
            private static boolean f2718c;

            static void a(Resources.Theme theme) {
                synchronized (f2716a) {
                    if (!f2718c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            f2717b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e6) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e6);
                        }
                        f2718c = true;
                    }
                    Method method = f2717b;
                    if (method != null) {
                        try {
                            method.invoke(theme, null);
                        } catch (IllegalAccessException | InvocationTargetException e7) {
                            Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e7);
                            f2717b = null;
                        }
                    }
                }
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        static class b {
            @DoNotInline
            static void a(@NonNull Resources.Theme theme) {
                theme.rebase();
            }
        }

        public static void a(Resources.Theme theme) {
            if (Build.VERSION.SDK_INT >= 29) {
                b.a(theme);
            } else {
                a.a(theme);
            }
        }
    }

    private static void a(d dVar, int i6, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f2710c) {
            try {
                WeakHashMap weakHashMap = f2709b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(dVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(dVar, sparseArray);
                }
                sparseArray.append(i6, new c(colorStateList, dVar.f2714a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
    
        if (r2.f2713c == r5.hashCode()) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ColorStateList b(d dVar, int i6) {
        c cVar;
        synchronized (f2710c) {
            try {
                SparseArray sparseArray = (SparseArray) f2709b.get(dVar);
                if (sparseArray != null && sparseArray.size() > 0 && (cVar = (c) sparseArray.get(i6)) != null) {
                    if (cVar.f2712b.equals(dVar.f2714a.getConfiguration())) {
                        Resources.Theme theme = dVar.f2715b;
                        if (theme == null) {
                            if (cVar.f2713c != 0) {
                            }
                            return cVar.f2711a;
                        }
                        if (theme != null) {
                        }
                    }
                    sparseArray.remove(i6);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface c(Context context, int i6) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i6, new TypedValue(), 0, null, null, false, true);
    }

    public static ColorStateList d(Resources resources, int i6, Resources.Theme theme) {
        d dVar = new d(resources, theme);
        ColorStateList b7 = b(dVar, i6);
        if (b7 != null) {
            return b7;
        }
        ColorStateList k6 = k(resources, i6, theme);
        if (k6 != null) {
            a(dVar, i6, k6, theme);
            return k6;
        }
        return b.b(resources, i6, theme);
    }

    public static Drawable e(Resources resources, int i6, Resources.Theme theme) {
        return a.a(resources, i6, theme);
    }

    public static Drawable f(Resources resources, int i6, int i7, Resources.Theme theme) {
        return a.b(resources, i6, i7, theme);
    }

    public static Typeface g(Context context, int i6) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i6, new TypedValue(), 0, null, null, false, false);
    }

    public static Typeface h(Context context, int i6, TypedValue typedValue, int i7, e eVar) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i6, typedValue, i7, eVar, null, true, false);
    }

    public static void i(Context context, int i6, e eVar, Handler handler) {
        androidx.core.util.f.f(eVar);
        if (context.isRestricted()) {
            eVar.c(-4, handler);
        } else {
            m(context, i6, new TypedValue(), 0, eVar, handler, false, false);
        }
    }

    private static TypedValue j() {
        ThreadLocal threadLocal = f2708a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            TypedValue typedValue2 = new TypedValue();
            threadLocal.set(typedValue2);
            return typedValue2;
        }
        return typedValue;
    }

    private static ColorStateList k(Resources resources, int i6, Resources.Theme theme) {
        if (l(resources, i6)) {
            return null;
        }
        try {
            return androidx.core.content.res.c.a(resources, resources.getXml(i6), theme);
        } catch (Exception e6) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e6);
            return null;
        }
    }

    private static boolean l(Resources resources, int i6) {
        TypedValue j6 = j();
        resources.getValue(i6, j6, true);
        int i7 = j6.type;
        if (i7 >= 28 && i7 <= 31) {
            return true;
        }
        return false;
    }

    private static Typeface m(Context context, int i6, TypedValue typedValue, int i7, e eVar, Handler handler, boolean z6, boolean z7) {
        Resources resources = context.getResources();
        resources.getValue(i6, typedValue, true);
        Typeface n6 = n(context, resources, typedValue, i6, i7, eVar, handler, z6, z7);
        if (n6 == null && eVar == null && !z7) {
            throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i6) + " could not be retrieved.");
        }
        return n6;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Typeface n(Context context, Resources resources, TypedValue typedValue, int i6, int i7, e eVar, Handler handler, boolean z6, boolean z7) {
        CharSequence charSequence = typedValue.string;
        if (charSequence != null) {
            String charSequence2 = charSequence.toString();
            if (!charSequence2.startsWith("res/")) {
                if (eVar != null) {
                    eVar.c(-3, handler);
                }
                return null;
            }
            Typeface f6 = androidx.core.graphics.i.f(resources, i6, charSequence2, typedValue.assetCookie, i7);
            if (f6 != null) {
                if (eVar != null) {
                    eVar.d(f6, handler);
                }
                return f6;
            }
            if (z7) {
                return null;
            }
            try {
                if (charSequence2.toLowerCase().endsWith(".xml")) {
                    FontResourcesParserCompat.FamilyResourceEntry b7 = FontResourcesParserCompat.b(resources.getXml(i6), resources);
                    if (b7 == null) {
                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                        if (eVar != null) {
                            eVar.c(-3, handler);
                        }
                        return null;
                    }
                    try {
                        return androidx.core.graphics.i.c(context, b7, resources, i6, charSequence2, typedValue.assetCookie, i7, eVar, handler, z6);
                    } catch (IOException e6) {
                        e = e6;
                        charSequence2 = charSequence2;
                        Log.e("ResourcesCompat", "Failed to read xml resource " + charSequence2, e);
                        if (eVar != null) {
                            eVar.c(-3, handler);
                        }
                        return null;
                    } catch (XmlPullParserException e7) {
                        e = e7;
                        charSequence2 = charSequence2;
                        Log.e("ResourcesCompat", "Failed to parse xml resource " + charSequence2, e);
                        if (eVar != null) {
                        }
                        return null;
                    }
                }
                Typeface d6 = androidx.core.graphics.i.d(context, resources, i6, charSequence2, typedValue.assetCookie, i7);
                if (eVar != null) {
                    if (d6 != null) {
                        eVar.d(d6, handler);
                        return d6;
                    }
                    eVar.c(-3, handler);
                }
                return d6;
            } catch (IOException e8) {
                e = e8;
            } catch (XmlPullParserException e9) {
                e = e9;
            }
        } else {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i6) + "\" (" + Integer.toHexString(i6) + ") is not a Font: " + typedValue);
        }
    }
}
