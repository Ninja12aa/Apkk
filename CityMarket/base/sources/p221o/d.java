package p221o;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.citymarket.nuevaapp.R;

/* JADX INFO: compiled from: ContextThemeWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Configuration f33761f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f33763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f33764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Configuration f33765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f33766e;

    public d() {
        super(null);
    }

    public d(Context context, int i10) {
        super(context);
        this.f33762a = i10;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f33763b = theme;
    }

    public final void a(Configuration configuration) {
        if (this.f33766e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f33765d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f33765d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f33763b == null) {
            this.f33763b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f33763b.setTo(theme);
            }
        }
        this.f33763b.applyStyle(this.f33762a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f33766e == null) {
            Configuration configuration = this.f33765d;
            if (configuration == null) {
                this.f33766e = super.getResources();
            } else {
                if (f33761f == null) {
                    Configuration configuration2 = new Configuration();
                    configuration2.fontScale = 0.0f;
                    f33761f = configuration2;
                }
                if (configuration.equals(f33761f)) {
                    this.f33766e = super.getResources();
                } else {
                    this.f33766e = createConfigurationContext(this.f33765d).getResources();
                }
            }
        }
        return this.f33766e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f33764c == null) {
            this.f33764c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f33764c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f33763b;
        if (theme != null) {
            return theme;
        }
        if (this.f33762a == 0) {
            this.f33762a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f33763b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i10) {
        if (this.f33762a != i10) {
            this.f33762a = i10;
            b();
        }
    }
}
