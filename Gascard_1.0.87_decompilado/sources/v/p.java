package v;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final io.sentry.util.q f13676a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayMap f13677b = new ArrayMap(4);

    public p(io.sentry.util.q qVar) {
        this.f13676a = qVar;
    }

    public static p a(Context context, Handler handler) {
        io.sentry.util.q qVar;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            qVar = new io.sentry.util.q(context, (t) null);
        } else if (i6 >= 29) {
            qVar = new io.sentry.util.q(context, (t) null);
        } else if (i6 >= 28) {
            qVar = new io.sentry.util.q(context, (t) null);
        } else {
            qVar = new io.sentry.util.q(context, new t(handler));
        }
        return new p(qVar);
    }

    public final i b(String str) {
        i iVar;
        synchronized (this.f13677b) {
            iVar = (i) this.f13677b.get(str);
            if (iVar == null) {
                try {
                    i iVar2 = new i(this.f13676a.s(str), str);
                    this.f13677b.put(str, iVar2);
                    iVar = iVar2;
                } catch (AssertionError e5) {
                    throw new C1821a(e5.getMessage(), e5);
                }
            }
        }
        return iVar;
    }

    public final String[] c() {
        io.sentry.util.q qVar = this.f13676a;
        qVar.getClass();
        try {
            return ((CameraManager) qVar.f10417L).getCameraIdList();
        } catch (CameraAccessException e5) {
            throw new C1821a(e5);
        }
    }
}
