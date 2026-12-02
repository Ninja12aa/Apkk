package G0;

import G5.i;
import M1.L;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1033a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1034b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Looper looper) {
        super(looper);
        this.f1034b = cVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        io.sentry.internal.debugmeta.b[] bVarArr;
        switch (this.f1033a) {
            case 0:
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                c cVar = (c) this.f1034b;
                while (true) {
                    synchronized (cVar.f1042b) {
                        try {
                            size = cVar.f1044d.size();
                            if (size <= 0) {
                                return;
                            }
                            bVarArr = new io.sentry.internal.debugmeta.b[size];
                            cVar.f1044d.toArray(bVarArr);
                            cVar.f1044d.clear();
                        } finally {
                        }
                    }
                    for (int i6 = 0; i6 < size; i6++) {
                        io.sentry.internal.debugmeta.b bVar = bVarArr[i6];
                        int size2 = ((ArrayList) bVar.f9934M).size();
                        for (int i7 = 0; i7 < size2; i7++) {
                            b bVar2 = (b) ((ArrayList) bVar.f9934M).get(i7);
                            if (!bVar2.f1038d) {
                                bVar2.f1036b.onReceive(cVar.f1041a, (Intent) bVar.f9933L);
                            }
                        }
                    }
                }
            default:
                if (!R1.a.b(this)) {
                    try {
                        i.f("message", message);
                        L l4 = (L) this.f1034b;
                        if (message.what == l4.f2016g) {
                            Bundle data = message.getData();
                            if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                                l4.a(null);
                            } else {
                                l4.a(data);
                            }
                            try {
                                l4.f2010a.unbindService(l4);
                            } catch (IllegalArgumentException unused) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        R1.a.a(th, this);
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public a(L l4) {
        this.f1034b = l4;
    }
}
