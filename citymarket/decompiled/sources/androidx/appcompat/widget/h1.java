package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class h1 extends ContextWrapper {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f1846c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static ArrayList f1847d;

    /* renamed from: a, reason: collision with root package name */
    private final Resources f1848a;

    /* renamed from: b, reason: collision with root package name */
    private final Resources.Theme f1849b;

    private h1(Context context) {
        super(context);
        if (!t1.c()) {
            this.f1848a = new j1(this, context.getResources());
            this.f1849b = null;
            return;
        }
        t1 t1Var = new t1(this, context.getResources());
        this.f1848a = t1Var;
        Resources.Theme newTheme = t1Var.newTheme();
        this.f1849b = newTheme;
        newTheme.setTo(context.getTheme());
    }

    private static boolean a(Context context) {
        if ((context instanceof h1) || (context.getResources() instanceof j1) || (context.getResources() instanceof t1)) {
            return false;
        }
        return t1.c();
    }

    public static Context b(Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f1846c) {
            try {
                ArrayList arrayList = f1847d;
                if (arrayList == null) {
                    f1847d = new ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference weakReference = (WeakReference) f1847d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f1847d.remove(size);
                        }
                    }
                    for (int size2 = f1847d.size() - 1; size2 >= 0; size2--) {
                        WeakReference weakReference2 = (WeakReference) f1847d.get(size2);
                        h1 h1Var = weakReference2 != null ? (h1) weakReference2.get() : null;
                        if (h1Var != null && h1Var.getBaseContext() == context) {
                            return h1Var;
                        }
                    }
                }
                h1 h1Var2 = new h1(context);
                f1847d.add(new WeakReference(h1Var2));
                return h1Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f1848a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f1848a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1849b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        Resources.Theme theme = this.f1849b;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}
