package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.annotation.DoNotInline;
import c.i;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b extends ContextWrapper {

    /* renamed from: f, reason: collision with root package name */
    private static Configuration f848f;

    /* renamed from: a, reason: collision with root package name */
    private int f849a;

    /* renamed from: b, reason: collision with root package name */
    private Resources.Theme f850b;

    /* renamed from: c, reason: collision with root package name */
    private LayoutInflater f851c;

    /* renamed from: d, reason: collision with root package name */
    private Configuration f852d;

    /* renamed from: e, reason: collision with root package name */
    private Resources f853e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {
        @DoNotInline
        static Context a(b bVar, Configuration configuration) {
            return bVar.createConfigurationContext(configuration);
        }
    }

    public b(Context context, int i6) {
        super(context);
        this.f849a = i6;
    }

    private Resources b() {
        if (this.f853e == null) {
            Configuration configuration = this.f852d;
            if (configuration != null && (Build.VERSION.SDK_INT < 26 || !e(configuration))) {
                this.f853e = a.a(this, this.f852d).getResources();
            } else {
                this.f853e = super.getResources();
            }
        }
        return this.f853e;
    }

    private void d() {
        boolean z6;
        if (this.f850b == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            this.f850b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f850b.setTo(theme);
            }
        }
        f(this.f850b, this.f849a, z6);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f848f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f848f = configuration2;
        }
        return configuration.equals(f848f);
    }

    public void a(Configuration configuration) {
        if (this.f853e == null) {
            if (this.f852d == null) {
                this.f852d = new Configuration(configuration);
                return;
            }
            throw new IllegalStateException("Override configuration has already been set");
        }
        throw new IllegalStateException("getResources() or getAssets() has already been called");
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f849a;
    }

    protected void f(Resources.Theme theme, int i6, boolean z6) {
        theme.applyStyle(i6, true);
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
        if ("layout_inflater".equals(str)) {
            if (this.f851c == null) {
                this.f851c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
            }
            return this.f851c;
        }
        return getBaseContext().getSystemService(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f850b;
        if (theme != null) {
            return theme;
        }
        if (this.f849a == 0) {
            this.f849a = i.f5559d;
        }
        d();
        return this.f850b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i6) {
        if (this.f849a != i6) {
            this.f849a = i6;
            d();
        }
    }

    public b(Context context, Resources.Theme theme) {
        super(context);
        this.f850b = theme;
    }
}
