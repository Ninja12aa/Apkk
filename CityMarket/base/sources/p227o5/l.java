package p227o5;

import F5.h;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"HandlerLeak"})
public final class l extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3128e f33917b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(C3128e c3128e, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        Objects.requireNonNull(c3128e);
        this.f33917b = c3128e;
        this.f33916a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 1) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 39);
            sb2.append("Don't know how to handle this message: ");
            sb2.append(i10);
            Log.w("GoogleApiAvailability", sb2.toString());
            return;
        }
        int i11 = C3129f.f33902a;
        C3128e c3128e = this.f33917b;
        Context context = this.f33916a;
        int iC = c3128e.c(context, i11);
        AtomicBoolean atomicBoolean = C3132i.f33906a;
        if (iC == 1 || iC == 2 || iC == 3 || iC == 9) {
            Intent intentB = c3128e.b(context, iC, "n");
            c3128e.g(context, iC, intentB == null ? null : PendingIntent.getActivity(context, 0, intentB, 201326592));
        }
    }
}
