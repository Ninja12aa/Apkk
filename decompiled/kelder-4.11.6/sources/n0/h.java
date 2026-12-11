package n0;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f11259a;

    /* renamed from: b, reason: collision with root package name */
    public final Configuration f11260b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11261c;

    public h(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f11259a = colorStateList;
        this.f11260b = configuration;
        this.f11261c = theme == null ? 0 : theme.hashCode();
    }
}
