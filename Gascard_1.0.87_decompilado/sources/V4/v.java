package V4;

import O2.AbstractC0381w7;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.Window;
import android.view.WindowInsets;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class v {
    public static void a(Context context, io.flutter.embedding.engine.renderer.k kVar) {
        List boundingRects;
        Window window;
        Activity b6 = AbstractC0381w7.b(context);
        WindowInsets windowInsets = null;
        if (b6 != null && (window = b6.getWindow()) != null) {
            windowInsets = window.getDecorView().getRootWindowInsets();
        }
        if (windowInsets == null) {
            boundingRects = Collections.EMPTY_LIST;
        } else {
            boundingRects = windowInsets.getBoundingRects(WindowInsets.Type.captionBar());
        }
        int i6 = kVar.f7776h;
        Iterator it = boundingRects.iterator();
        while (it.hasNext()) {
            i6 = Math.max(i6, ((Rect) it.next()).bottom);
        }
        kVar.f7776h = i6;
    }
}
