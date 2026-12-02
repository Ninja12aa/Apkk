package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class m0 extends ContextWrapper {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f1576c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static ArrayList f1577d;

    /* renamed from: a, reason: collision with root package name */
    private final Resources f1578a;

    /* renamed from: b, reason: collision with root package name */
    private final Resources.Theme f1579b;

    private m0(Context context) {
        super(context);
        if (z0.c()) {
            z0 z0Var = new z0(this, context.getResources());
            this.f1578a = z0Var;
            Resources.Theme newTheme = z0Var.newTheme();
            this.f1579b = newTheme;
            newTheme.setTo(context.getTheme());
            return;
        }
        this.f1578a = new o0(this, context.getResources());
        this.f1579b = null;
    }

    private static boolean a(Context context) {
        if ((context instanceof m0) || (context.getResources() instanceof o0) || (context.getResources() instanceof z0) || !z0.c()) {
            return false;
        }
        return true;
    }

    public static Context b(Context context) {
        m0 m0Var;
        if (a(context)) {
            synchronized (f1576c) {
                try {
                    ArrayList arrayList = f1577d;
                    if (arrayList == null) {
                        f1577d = new ArrayList();
                    } else {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            WeakReference weakReference = (WeakReference) f1577d.get(size);
                            if (weakReference == null || weakReference.get() == null) {
                                f1577d.remove(size);
                            }
                        }
                        for (int size2 = f1577d.size() - 1; size2 >= 0; size2--) {
                            WeakReference weakReference2 = (WeakReference) f1577d.get(size2);
                            if (weakReference2 != null) {
                                m0Var = (m0) weakReference2.get();
                            } else {
                                m0Var = null;
                            }
                            if (m0Var != null && m0Var.getBaseContext() == context) {
                                return m0Var;
                            }
                        }
                    }
                    m0 m0Var2 = new m0(context);
                    f1577d.add(new WeakReference(m0Var2));
                    return m0Var2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return context;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f1578a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f1578a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1579b;
        if (theme == null) {
            return super.getTheme();
        }
        return theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i6) {
        Resources.Theme theme = this.f1579b;
        if (theme == null) {
            super.setTheme(i6);
        } else {
            theme.applyStyle(i6, true);
        }
    }
}
