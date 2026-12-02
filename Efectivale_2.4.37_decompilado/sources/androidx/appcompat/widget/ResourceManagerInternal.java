package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class ResourceManagerInternal {

    /* renamed from: i, reason: collision with root package name */
    private static ResourceManagerInternal f1288i;

    /* renamed from: a, reason: collision with root package name */
    private WeakHashMap f1290a;

    /* renamed from: b, reason: collision with root package name */
    private k.g f1291b;

    /* renamed from: c, reason: collision with root package name */
    private k.h f1292c;

    /* renamed from: d, reason: collision with root package name */
    private final WeakHashMap f1293d = new WeakHashMap(0);

    /* renamed from: e, reason: collision with root package name */
    private TypedValue f1294e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1295f;

    /* renamed from: g, reason: collision with root package name */
    private ResourceManagerHooks f1296g;

    /* renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f1287h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j, reason: collision with root package name */
    private static final c f1289j = new c(6);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface InflateDelegate {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @RestrictTo
    /* loaded from: classes.dex */
    public interface ResourceManagerHooks {
        boolean a(Context context, int i6, Drawable drawable);

        PorterDuff.Mode b(int i6);

        Drawable c(ResourceManagerInternal resourceManagerInternal, Context context, int i6);

        ColorStateList d(Context context, int i6);

        boolean e(Context context, int i6, Drawable drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a implements InflateDelegate {
        a() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return e.a.l(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e6) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e6);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b implements InflateDelegate {
        b() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.b.b(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e6) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e6);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c extends k.e {
        public c(int i6) {
            super(i6);
        }

        private static int j(int i6, PorterDuff.Mode mode) {
            return ((i6 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter k(int i6, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) c(Integer.valueOf(j(i6, mode)));
        }

        PorterDuffColorFilter l(int i6, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) d(Integer.valueOf(j(i6, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d implements InflateDelegate {
        d() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(null).newInstance(null);
                    f.c.c(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (Exception e6) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e6);
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e implements InflateDelegate {
        e() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.g.c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e6) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e6);
                return null;
            }
        }
    }

    private void a(String str, InflateDelegate inflateDelegate) {
        if (this.f1291b == null) {
            this.f1291b = new k.g();
        }
        this.f1291b.put(str, inflateDelegate);
    }

    private synchronized boolean b(Context context, long j6, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                k.d dVar = (k.d) this.f1293d.get(context);
                if (dVar == null) {
                    dVar = new k.d();
                    this.f1293d.put(context, dVar);
                }
                dVar.i(j6, new WeakReference(constantState));
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void c(Context context, int i6, ColorStateList colorStateList) {
        if (this.f1290a == null) {
            this.f1290a = new WeakHashMap();
        }
        k.h hVar = (k.h) this.f1290a.get(context);
        if (hVar == null) {
            hVar = new k.h();
            this.f1290a.put(context, hVar);
        }
        hVar.a(i6, colorStateList);
    }

    private void d(Context context) {
        if (!this.f1295f) {
            this.f1295f = true;
            Drawable j6 = j(context, f.d.f11745a);
            if (j6 != null && q(j6)) {
                return;
            }
            this.f1295f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long e(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    private Drawable f(Context context, int i6) {
        Drawable c7;
        if (this.f1294e == null) {
            this.f1294e = new TypedValue();
        }
        TypedValue typedValue = this.f1294e;
        context.getResources().getValue(i6, typedValue, true);
        long e6 = e(typedValue);
        Drawable i7 = i(context, e6);
        if (i7 != null) {
            return i7;
        }
        ResourceManagerHooks resourceManagerHooks = this.f1296g;
        if (resourceManagerHooks == null) {
            c7 = null;
        } else {
            c7 = resourceManagerHooks.c(this, context, i6);
        }
        if (c7 != null) {
            c7.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, e6, c7);
        }
        return c7;
    }

    private static PorterDuffColorFilter g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList != null && mode != null) {
            return l(colorStateList.getColorForState(iArr, 0), mode);
        }
        return null;
    }

    public static synchronized ResourceManagerInternal h() {
        ResourceManagerInternal resourceManagerInternal;
        synchronized (ResourceManagerInternal.class) {
            try {
                if (f1288i == null) {
                    ResourceManagerInternal resourceManagerInternal2 = new ResourceManagerInternal();
                    f1288i = resourceManagerInternal2;
                    p(resourceManagerInternal2);
                }
                resourceManagerInternal = f1288i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return resourceManagerInternal;
    }

    private synchronized Drawable i(Context context, long j6) {
        k.d dVar = (k.d) this.f1293d.get(context);
        if (dVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) dVar.e(j6);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            dVar.j(j6);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter l(int i6, PorterDuff.Mode mode) {
        PorterDuffColorFilter k6;
        synchronized (ResourceManagerInternal.class) {
            c cVar = f1289j;
            k6 = cVar.k(i6, mode);
            if (k6 == null) {
                k6 = new PorterDuffColorFilter(i6, mode);
                cVar.l(i6, mode, k6);
            }
        }
        return k6;
    }

    private ColorStateList n(Context context, int i6) {
        k.h hVar;
        WeakHashMap weakHashMap = this.f1290a;
        if (weakHashMap == null || (hVar = (k.h) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) hVar.e(i6);
    }

    private static void p(ResourceManagerInternal resourceManagerInternal) {
        if (Build.VERSION.SDK_INT < 24) {
            resourceManagerInternal.a("vector", new e());
            resourceManagerInternal.a("animated-vector", new b());
            resourceManagerInternal.a("animated-selector", new a());
            resourceManagerInternal.a("drawable", new d());
        }
    }

    private static boolean q(Drawable drawable) {
        if (!(drawable instanceof androidx.vectordrawable.graphics.drawable.g) && !"android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName())) {
            return false;
        }
        return true;
    }

    private Drawable r(Context context, int i6) {
        int next;
        k.g gVar = this.f1291b;
        if (gVar == null || gVar.isEmpty()) {
            return null;
        }
        k.h hVar = this.f1292c;
        if (hVar != null) {
            String str = (String) hVar.e(i6);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f1291b.get(str) == null)) {
                return null;
            }
        } else {
            this.f1292c = new k.h();
        }
        if (this.f1294e == null) {
            this.f1294e = new TypedValue();
        }
        TypedValue typedValue = this.f1294e;
        Resources resources = context.getResources();
        resources.getValue(i6, typedValue, true);
        long e6 = e(typedValue);
        Drawable i7 = i(context, e6);
        if (i7 != null) {
            return i7;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i6);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next == 2) {
                    String name = xml.getName();
                    this.f1292c.a(i6, name);
                    InflateDelegate inflateDelegate = (InflateDelegate) this.f1291b.get(name);
                    if (inflateDelegate != null) {
                        i7 = inflateDelegate.a(context, xml, asAttributeSet, context.getTheme());
                    }
                    if (i7 != null) {
                        i7.setChangingConfigurations(typedValue.changingConfigurations);
                        b(context, e6, i7);
                    }
                } else {
                    throw new XmlPullParserException("No start tag found");
                }
            } catch (Exception e7) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e7);
            }
        }
        if (i7 == null) {
            this.f1292c.a(i6, "appcompat_skip_skip");
        }
        return i7;
    }

    private Drawable v(Context context, int i6, boolean z6, Drawable drawable) {
        ColorStateList m6 = m(context, i6);
        if (m6 != null) {
            if (c0.a(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable r6 = androidx.core.graphics.drawable.a.r(drawable);
            androidx.core.graphics.drawable.a.o(r6, m6);
            PorterDuff.Mode o6 = o(i6);
            if (o6 != null) {
                androidx.core.graphics.drawable.a.p(r6, o6);
            }
            return r6;
        }
        ResourceManagerHooks resourceManagerHooks = this.f1296g;
        if ((resourceManagerHooks == null || !resourceManagerHooks.e(context, i6, drawable)) && !x(context, i6, drawable) && z6) {
            return null;
        }
        return drawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void w(Drawable drawable, n0 n0Var, int[] iArr) {
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        int[] state = drawable.getState();
        if (c0.a(drawable) && drawable.mutate() != drawable) {
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z6 = n0Var.f1583d;
        if (!z6 && !n0Var.f1582c) {
            drawable.clearColorFilter();
        } else {
            if (z6) {
                colorStateList = n0Var.f1580a;
            } else {
                colorStateList = null;
            }
            if (n0Var.f1582c) {
                mode = n0Var.f1581b;
            } else {
                mode = f1287h;
            }
            drawable.setColorFilter(g(colorStateList, mode, iArr));
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    public synchronized Drawable j(Context context, int i6) {
        return k(context, i6, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Drawable k(Context context, int i6, boolean z6) {
        Drawable r6;
        try {
            d(context);
            r6 = r(context, i6);
            if (r6 == null) {
                r6 = f(context, i6);
            }
            if (r6 == null) {
                r6 = ContextCompat.e(context, i6);
            }
            if (r6 != null) {
                r6 = v(context, i6, z6, r6);
            }
            if (r6 != null) {
                c0.b(r6);
            }
        } catch (Throwable th) {
            throw th;
        }
        return r6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized ColorStateList m(Context context, int i6) {
        ColorStateList n6;
        n6 = n(context, i6);
        if (n6 == null) {
            ResourceManagerHooks resourceManagerHooks = this.f1296g;
            if (resourceManagerHooks == null) {
                n6 = null;
            } else {
                n6 = resourceManagerHooks.d(context, i6);
            }
            if (n6 != null) {
                c(context, i6, n6);
            }
        }
        return n6;
    }

    PorterDuff.Mode o(int i6) {
        ResourceManagerHooks resourceManagerHooks = this.f1296g;
        if (resourceManagerHooks == null) {
            return null;
        }
        return resourceManagerHooks.b(i6);
    }

    public synchronized void s(Context context) {
        k.d dVar = (k.d) this.f1293d.get(context);
        if (dVar != null) {
            dVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Drawable t(Context context, z0 z0Var, int i6) {
        try {
            Drawable r6 = r(context, i6);
            if (r6 == null) {
                r6 = z0Var.a(i6);
            }
            if (r6 != null) {
                return v(context, i6, false, r6);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void u(ResourceManagerHooks resourceManagerHooks) {
        this.f1296g = resourceManagerHooks;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean x(Context context, int i6, Drawable drawable) {
        ResourceManagerHooks resourceManagerHooks = this.f1296g;
        if (resourceManagerHooks != null && resourceManagerHooks.a(context, i6, drawable)) {
            return true;
        }
        return false;
    }
}
