package s2;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m extends I2.e {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12792a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f12793b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m(e eVar, Context context) {
        super(r2, 0);
        Looper myLooper;
        this.f12793b = eVar;
        if (Looper.myLooper() == null) {
            myLooper = Looper.getMainLooper();
        } else {
            myLooper = Looper.myLooper();
        }
        this.f12792a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        PendingIntent activity;
        int i6 = message.what;
        if (i6 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i6);
            return;
        }
        int i7 = f.f12778a;
        e eVar = this.f12793b;
        Context context = this.f12792a;
        int c6 = eVar.c(context, i7);
        AtomicBoolean atomicBoolean = i.f12781a;
        if (c6 != 1 && c6 != 2 && c6 != 3 && c6 != 9) {
            return;
        }
        Intent b6 = eVar.b(c6, context, "n");
        if (b6 == null) {
            activity = null;
        } else {
            activity = PendingIntent.getActivity(context, 0, b6, 201326592);
        }
        eVar.g(context, c6, activity);
    }
}
