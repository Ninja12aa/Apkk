package K;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f4007a;

    /* renamed from: b, reason: collision with root package name */
    public final Configuration f4008b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4009c;

    public h(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f4007a = colorStateList;
        this.f4008b = configuration;
        this.f4009c = theme == null ? 0 : theme.hashCode();
    }
}
