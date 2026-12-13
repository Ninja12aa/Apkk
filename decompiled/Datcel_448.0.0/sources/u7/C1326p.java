package u7;

import android.content.Context;
import android.hardware.display.DisplayManager;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: u7.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1326p {

    /* renamed from: a, reason: collision with root package name */
    public final C4.k f16692a;

    public C1326p(C4.k pigeonRegistrar, int i9) {
        switch (i9) {
            case 1:
                kotlin.jvm.internal.k.f(pigeonRegistrar, "pigeonRegistrar");
                this.f16692a = pigeonRegistrar;
                break;
            case 2:
                kotlin.jvm.internal.k.f(pigeonRegistrar, "pigeonRegistrar");
                this.f16692a = pigeonRegistrar;
                break;
            case 3:
                kotlin.jvm.internal.k.f(pigeonRegistrar, "pigeonRegistrar");
                this.f16692a = pigeonRegistrar;
                break;
            case 4:
                kotlin.jvm.internal.k.f(pigeonRegistrar, "pigeonRegistrar");
                this.f16692a = pigeonRegistrar;
                break;
            default:
                kotlin.jvm.internal.k.f(pigeonRegistrar, "pigeonRegistrar");
                this.f16692a = pigeonRegistrar;
                break;
        }
    }

    public Z a() {
        DisplayManager displayManager = (DisplayManager) ((Context) this.f16692a.f1099d).getSystemService("display");
        ArrayList P = p8.a.P(displayManager);
        Z z8 = new Z(this);
        ArrayList P5 = p8.a.P(displayManager);
        P5.removeAll(P);
        if (!P5.isEmpty()) {
            Iterator it = P5.iterator();
            while (it.hasNext()) {
                displayManager.unregisterDisplayListener((DisplayManager.DisplayListener) it.next());
                displayManager.registerDisplayListener(new Y0.w(P5, displayManager, 2), null);
            }
        }
        return z8;
    }
}
