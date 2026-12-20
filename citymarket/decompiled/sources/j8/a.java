package j8;

import aa.k;
import android.content.Context;
import android.view.Display;
import com.google.firebase.messaging.Constants;
import k8.a;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final Display f29750a;

    public a(Context context) {
        Display b10;
        k.g(context, "context");
        b10 = b.b(context);
        this.f29750a = b10;
    }

    public k8.a a() {
        Display display = this.f29750a;
        k.b(display, Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
        int rotation = display.getRotation();
        if (rotation != 0) {
            if (rotation == 1) {
                return a.AbstractC0242a.C0243a.f30177b;
            }
            if (rotation == 2) {
                return a.b.C0245b.f30180b;
            }
            if (rotation == 3) {
                return a.AbstractC0242a.b.f30178b;
            }
        }
        return a.b.C0244a.f30179b;
    }
}
