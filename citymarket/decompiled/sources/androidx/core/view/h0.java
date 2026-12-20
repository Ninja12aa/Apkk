package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.PointerIcon;

/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    private final PointerIcon f3065a;

    static class a {
        static PointerIcon a(Bitmap bitmap, float f10, float f11) {
            return PointerIcon.create(bitmap, f10, f11);
        }

        static PointerIcon b(Context context, int i10) {
            return PointerIcon.getSystemIcon(context, i10);
        }

        static PointerIcon c(Resources resources, int i10) {
            return PointerIcon.load(resources, i10);
        }
    }

    private h0(PointerIcon pointerIcon) {
        this.f3065a = pointerIcon;
    }

    public static h0 b(Context context, int i10) {
        return Build.VERSION.SDK_INT >= 24 ? new h0(a.b(context, i10)) : new h0(null);
    }

    public Object a() {
        return this.f3065a;
    }
}
