package e3;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class g {
    public static Typeface a(Context context, Typeface typeface) {
        return b(context.getResources().getConfiguration(), typeface);
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0006, code lost:
    
        r0 = r2.fontWeightAdjustment;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface b(Configuration configuration, Typeface typeface) {
        int i6;
        int i7;
        if (Build.VERSION.SDK_INT >= 31 && i6 != Integer.MAX_VALUE && i6 != 0 && typeface != null) {
            int weight = typeface.getWeight();
            i7 = configuration.fontWeightAdjustment;
            return Typeface.create(typeface, q.a.b(weight + i7, 1, 1000), typeface.isItalic());
        }
        return null;
    }
}
