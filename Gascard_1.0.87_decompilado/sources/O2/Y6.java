package O2;

import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class Y6 {
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.Lazy] */
    public static final Window a(View view) {
        Field field;
        G5.i.f("<this>", view);
        Object obj = io.sentry.android.replay.C.f9495a;
        View rootView = view.getRootView();
        G5.i.e("getRootView(...)", rootView);
        Class cls = (Class) io.sentry.android.replay.C.f9495a.getValue();
        if (cls != null && cls.isInstance(rootView) && (field = (Field) io.sentry.android.replay.C.f9496b.getValue()) != null) {
            Object obj2 = field.get(rootView);
            G5.i.d("null cannot be cast to non-null type android.view.Window", obj2);
            return (Window) obj2;
        }
        return null;
    }
}
