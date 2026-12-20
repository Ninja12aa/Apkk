package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;

/* loaded from: classes.dex */
public class d extends ContextWrapper {

    /* renamed from: f, reason: collision with root package name */
    private static Configuration f1218f;

    /* renamed from: a, reason: collision with root package name */
    private int f1219a;

    /* renamed from: b, reason: collision with root package name */
    private Resources.Theme f1220b;

    /* renamed from: c, reason: collision with root package name */
    private LayoutInflater f1221c;

    /* renamed from: d, reason: collision with root package name */
    private Configuration f1222d;

    /* renamed from: e, reason: collision with root package name */
    private Resources f1223e;

    static class a {
        static Context a(d dVar, Configuration configuration) {
            return dVar.createConfigurationContext(configuration);
        }
    }

    public d(Context context, int i10) {
        super(context);
        this.f1219a = i10;
    }

    private Resources b() {
        if (this.f1223e == null) {
            Configuration configuration = this.f1222d;
            this.f1223e = (configuration == null || (Build.VERSION.SDK_INT >= 26 && e(configuration))) ? super.getResources() : a.a(this, this.f1222d).getResources();
        }
        return this.f1223e;
    }

    private void d() {
        boolean z10 = this.f1220b == null;
        if (z10) {
            this.f1220b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f1220b.setTo(theme);
            }
        }
        f(this.f1220b, this.f1219a, z10);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f1218f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f1218f = configuration2;
        }
        return configuration.equals(f1218f);
    }

    public void a(Configuration configuration) {
        if (this.f1223e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f1222d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f1222d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f1219a;
    }

    protected void f(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f1221c == null) {
            this.f1221c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f1221c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1220b;
        if (theme != null) {
            return theme;
        }
        if (this.f1219a == 0) {
            this.f1219a = f.i.f27597f;
        }
        d();
        return this.f1220b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        if (this.f1219a != i10) {
            this.f1219a = i10;
            d();
        }
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f1220b = theme;
    }
}
