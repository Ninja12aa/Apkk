package B;

import android.hardware.display.DisplayManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G {

    /* renamed from: e, reason: collision with root package name */
    public static G f120e;

    /* renamed from: f, reason: collision with root package name */
    public static R4.l f121f;

    /* renamed from: a, reason: collision with root package name */
    public long f122a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f123b;

    /* renamed from: c, reason: collision with root package name */
    public Object f124c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f125d;

    public G(G g6) {
        this.f123b = Collections.unmodifiableList((ArrayList) g6.f123b);
        this.f124c = Collections.unmodifiableList((ArrayList) g6.f124c);
        this.f125d = Collections.unmodifiableList((ArrayList) g6.f125d);
        this.f122a = g6.f122a;
    }

    public static G a(DisplayManager displayManager, FlutterJNI flutterJNI) {
        if (f120e == null) {
            f120e = new G(flutterJNI);
        }
        if (f121f == null) {
            G g6 = f120e;
            Objects.requireNonNull(g6);
            R4.l lVar = new R4.l(g6, displayManager);
            f121f = lVar;
            displayManager.registerDisplayListener(lVar, null);
        }
        if (f120e.f122a == -1) {
            float refreshRate = displayManager.getDisplay(0).getRefreshRate();
            f120e.f122a = (long) (1.0E9d / refreshRate);
            flutterJNI.setRefreshRateFPS(refreshRate);
        }
        return f120e;
    }

    public G(FlutterJNI flutterJNI) {
        this.f122a = -1L;
        this.f124c = new io.flutter.view.v(this, 0L);
        this.f125d = new io.flutter.plugins.googlemaps.r(this);
        this.f123b = flutterJNI;
    }

    public G(q0 q0Var) {
        ArrayList arrayList = new ArrayList();
        this.f123b = arrayList;
        this.f124c = new ArrayList();
        this.f125d = new ArrayList();
        this.f122a = 5000L;
        arrayList.add(q0Var);
    }
}
