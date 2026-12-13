package u3;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.internal.base.zao;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class m extends zao {

    /* renamed from: a, reason: collision with root package name */
    public final Context f16556a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1287f f16557b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(C1287f c1287f, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        Objects.requireNonNull(c1287f);
        this.f16557b = c1287f;
        this.f16556a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i9 = message.what;
        if (i9 != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 39);
            sb.append("Don't know how to handle this message: ");
            sb.append(i9);
            Log.w("GoogleApiAvailability", sb.toString());
            return;
        }
        int i10 = g.f16543a;
        C1287f c1287f = this.f16557b;
        Context context = this.f16556a;
        int c3 = c1287f.c(context, i10);
        AtomicBoolean atomicBoolean = j.f16546a;
        if (c3 == 1 || c3 == 2 || c3 == 3 || c3 == 9) {
            Intent a2 = c1287f.a(c3, context, "n");
            c1287f.g(context, c3, a2 == null ? null : PendingIntent.getActivity(context, 0, a2, 201326592));
        }
    }
}
