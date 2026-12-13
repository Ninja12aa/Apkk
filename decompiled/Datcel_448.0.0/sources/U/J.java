package U;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class J {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static C0281f b(View view, C0281f c0281f) {
        ContentInfo c3 = c0281f.f6675a.c();
        Objects.requireNonNull(c3);
        ContentInfo performReceiveContent = view.performReceiveContent(c3);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == c3 ? c0281f : new C0281f(new E0.x(performReceiveContent));
    }
}
