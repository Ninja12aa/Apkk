package o;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import com.linn.datcel.R;

/* loaded from: classes.dex */
public final class c extends ContextWrapper {

    /* renamed from: f, reason: collision with root package name */
    public static Configuration f14437f;

    /* renamed from: a, reason: collision with root package name */
    public int f14438a;

    /* renamed from: b, reason: collision with root package name */
    public Resources.Theme f14439b;

    /* renamed from: c, reason: collision with root package name */
    public LayoutInflater f14440c;

    /* renamed from: d, reason: collision with root package name */
    public Configuration f14441d;

    /* renamed from: e, reason: collision with root package name */
    public Resources f14442e;

    public c(Context context, int i9) {
        super(context);
        this.f14438a = i9;
    }

    public final void a(Configuration configuration) {
        if (this.f14442e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f14441d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f14441d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f14439b == null) {
            this.f14439b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f14439b.setTo(theme);
            }
        }
        this.f14439b.applyStyle(this.f14438a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if (r0.equals(o.c.f14437f) != false) goto L15;
     */
    @Override // android.content.ContextWrapper, android.content.Context
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Resources getResources() {
        if (this.f14442e == null) {
            Configuration configuration = this.f14441d;
            if (configuration != null) {
                if (Build.VERSION.SDK_INT >= 26) {
                    if (f14437f == null) {
                        Configuration configuration2 = new Configuration();
                        configuration2.fontScale = 0.0f;
                        f14437f = configuration2;
                    }
                }
                this.f14442e = createConfigurationContext(this.f14441d).getResources();
            }
            this.f14442e = super.getResources();
        }
        return this.f14442e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f14440c == null) {
            this.f14440c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f14440c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f14439b;
        if (theme != null) {
            return theme;
        }
        if (this.f14438a == 0) {
            this.f14438a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f14439b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i9) {
        if (this.f14438a != i9) {
            this.f14438a = i9;
            b();
        }
    }
}
