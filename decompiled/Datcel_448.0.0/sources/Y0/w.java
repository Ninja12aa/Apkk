package Y0;

import android.hardware.display.DisplayManager;
import g5.C0765h;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class w implements DisplayManager.DisplayListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7781a;

    /* renamed from: b, reason: collision with root package name */
    public final DisplayManager f7782b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7783c;

    public /* synthetic */ w(Object obj, DisplayManager displayManager, int i9) {
        this.f7781a = i9;
        this.f7783c = obj;
        this.f7782b = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i9) {
        switch (this.f7781a) {
            case 0:
            case 1:
                break;
            default:
                Iterator it = ((ArrayList) this.f7783c).iterator();
                while (it.hasNext()) {
                    ((DisplayManager.DisplayListener) it.next()).onDisplayAdded(i9);
                }
                break;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i9) {
        switch (this.f7781a) {
            case 0:
                if (i9 == 0) {
                    y.a((y) this.f7783c, this.f7782b.getDisplay(0));
                    break;
                }
                break;
            case 1:
                if (i9 == 0) {
                    float refreshRate = this.f7782b.getDisplay(0).getRefreshRate();
                    C0765h c0765h = (C0765h) this.f7783c;
                    c0765h.f12200c = (long) (1.0E9d / refreshRate);
                    ((FlutterJNI) c0765h.f12199b).setRefreshRateFPS(refreshRate);
                    break;
                }
                break;
            default:
                if (this.f7782b.getDisplay(i9) != null) {
                    Iterator it = ((ArrayList) this.f7783c).iterator();
                    while (it.hasNext()) {
                        ((DisplayManager.DisplayListener) it.next()).onDisplayChanged(i9);
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i9) {
        switch (this.f7781a) {
            case 0:
            case 1:
                break;
            default:
                Iterator it = ((ArrayList) this.f7783c).iterator();
                while (it.hasNext()) {
                    ((DisplayManager.DisplayListener) it.next()).onDisplayRemoved(i9);
                }
                break;
        }
    }

    private final void a(int i9) {
    }

    private final void b(int i9) {
    }

    private final void c(int i9) {
    }

    private final void d(int i9) {
    }
}
