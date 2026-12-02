package F0;

import G5.i;
import N2.q;
import O2.C8;
import P2.N4;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Binder;
import android.os.Process;
import android.util.Base64;
import android.view.View;
import j0.C1357e;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import v2.C1846h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f939a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f940b;

    public /* synthetic */ b(int i6, Object obj) {
        this.f939a = i6;
        this.f940b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f939a) {
            case 0:
                a aVar = (a) this.f940b;
                AtomicBoolean atomicBoolean = aVar.f936M;
                aVar.f937Q.set(true);
                try {
                    Process.setThreadPriority(10);
                    try {
                        aVar.f938X.d();
                    } catch (C1357e e5) {
                        if (!atomicBoolean.get()) {
                            throw e5;
                        }
                    }
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        atomicBoolean.set(true);
                        throw th;
                    } finally {
                        aVar.a(null);
                    }
                }
            case 1:
                ((Runnable) this.f940b).run();
                return null;
            case 2:
                q qVar = (q) this.f940b;
                qVar.getClass();
                return C1846h.f13782c.a(qVar.f2240a);
            case 3:
                C8 c8 = (C8) this.f940b;
                c8.getClass();
                return C1846h.f13782c.a(c8.f2340g);
            case 4:
                N4 n42 = (N4) this.f940b;
                n42.getClass();
                return C1846h.f13782c.a(n42.f3449g);
            default:
                View view = (View) ((WeakReference) this.f940b).get();
                if (view != null && view.getWidth() != 0 && view.getHeight() != 0) {
                    Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                    i.e("createBitmap(view.width,…t, Bitmap.Config.RGB_565)", createBitmap);
                    view.draw(new Canvas(createBitmap));
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    createBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
                    String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    i.e("encodeToString(outputStr…eArray(), Base64.NO_WRAP)", encodeToString);
                    return encodeToString;
                }
                return "";
        }
    }

    public b(View view) {
        this.f939a = 5;
        this.f940b = new WeakReference(view);
    }
}
