package t0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static volatile boolean f14648a = true;

    public static Drawable a(Context context, int i6, Resources.Theme theme) {
        return c(context, context, i6, theme);
    }

    public static Drawable b(Context context, Context context2, int i6) {
        return c(context, context2, i6, null);
    }

    private static Drawable c(Context context, Context context2, int i6, Resources.Theme theme) {
        try {
            if (f14648a) {
                return e(context2, i6, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e6) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                return ContextCompat.e(context2, i6);
            }
            throw e6;
        } catch (NoClassDefFoundError unused2) {
            f14648a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return d(context2, i6, theme);
    }

    private static Drawable d(Context context, int i6, Resources.Theme theme) {
        return androidx.core.content.res.g.e(context.getResources(), i6, theme);
    }

    private static Drawable e(Context context, int i6, Resources.Theme theme) {
        if (theme != null) {
            androidx.appcompat.view.b bVar = new androidx.appcompat.view.b(context, theme);
            bVar.a(theme.getResources().getConfiguration());
            context = bVar;
        }
        return d.a.b(context, i6);
    }
}
