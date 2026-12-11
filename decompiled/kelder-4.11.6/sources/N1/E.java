package N1;

import B.C0009c0;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import io.flutter.plugin.common.EventChannel;
import java.util.ArrayList;
import w1.C1841a;

/* loaded from: classes.dex */
public final class E extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2581a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2582b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(C1841a buttonsHandler) {
        super(Looper.getMainLooper());
        kotlin.jvm.internal.l.f(buttonsHandler, "buttonsHandler");
        this.f2582b = buttonsHandler;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        C0009c0[] c0009c0Arr;
        switch (this.f2581a) {
            case 0:
                if (S1.a.b(this)) {
                    return;
                }
                try {
                    if (S1.a.b(this)) {
                        return;
                    }
                    try {
                        kotlin.jvm.internal.l.f(message, "message");
                        V1.j jVar = (V1.j) this.f2582b;
                        jVar.getClass();
                        if (message.what == jVar.f3456g) {
                            Bundle data = message.getData();
                            if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                                jVar.a(null);
                            } else {
                                jVar.a(data);
                            }
                            try {
                                jVar.f3450a.unbindService(jVar);
                                return;
                            } catch (IllegalArgumentException unused) {
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th) {
                        S1.a.a(this, th);
                        return;
                    }
                } catch (Throwable th2) {
                    S1.a.a(this, th2);
                    return;
                }
            case 1:
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                R0.b bVar = (R0.b) this.f2582b;
                while (true) {
                    synchronized (bVar.f2982b) {
                        try {
                            size = bVar.f2984d.size();
                            if (size <= 0) {
                                return;
                            }
                            c0009c0Arr = new C0009c0[size];
                            bVar.f2984d.toArray(c0009c0Arr);
                            bVar.f2984d.clear();
                        } finally {
                        }
                    }
                    for (int i5 = 0; i5 < size; i5++) {
                        C0009c0 c0009c0 = c0009c0Arr[i5];
                        int size2 = ((ArrayList) c0009c0.f193U).size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            R0.a aVar = (R0.a) ((ArrayList) c0009c0.f193U).get(i6);
                            if (!aVar.f2978d) {
                                aVar.f2976b.onReceive(bVar.f2981a, (Intent) c0009c0.f192T);
                            }
                        }
                    }
                }
            default:
                kotlin.jvm.internal.l.f(message, "message");
                int i7 = message.arg1;
                C1841a c1841a = (C1841a) this.f2582b;
                if (i7 == 0) {
                    EventChannel.EventSink eventSink = c1841a.f12379S;
                    if (eventSink != null) {
                        eventSink.success("VOLUME_DOWN");
                        return;
                    }
                    return;
                }
                if (i7 != 1) {
                    c1841a.getClass();
                    return;
                }
                EventChannel.EventSink eventSink2 = c1841a.f12379S;
                if (eventSink2 != null) {
                    eventSink2.success("VOLUME_UP");
                    return;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(R0.b bVar, Looper looper) {
        super(looper);
        this.f2582b = bVar;
    }

    public E(V1.j jVar) {
        this.f2582b = jVar;
    }
}
