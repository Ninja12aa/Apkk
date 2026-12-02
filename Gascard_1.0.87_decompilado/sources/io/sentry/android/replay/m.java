package io.sentry.android.replay;

import android.util.Log;
import java.io.Closeable;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9622H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Closeable f9623L;

    public /* synthetic */ m(Closeable closeable, int i6) {
        this.f9622H = i6;
        this.f9623L = closeable;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // java.lang.Runnable
    public final void run() {
        Field field;
        switch (this.f9622H) {
            case 0:
                ReplayIntegration.a((ReplayIntegration) this.f9623L);
                return;
            default:
                RootViewsSpy rootViewsSpy = (RootViewsSpy) this.f9623L;
                if (!rootViewsSpy.f9507H.get()) {
                    B1.c cVar = new B1.c(1, rootViewsSpy);
                    try {
                        Object value = x.f9774b.getValue();
                        if (value != null && (field = (Field) x.f9775c.getValue()) != null) {
                            Object obj = field.get(value);
                            G5.i.d("null cannot be cast to non-null type java.util.ArrayList<android.view.View>", obj);
                            field.set(value, cVar.invoke((ArrayList) obj));
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        Log.w("WindowManagerSpy", th);
                        return;
                    }
                }
                return;
        }
    }
}
