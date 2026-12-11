package C2;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

/* loaded from: classes.dex */
public final class m extends R2.f {

    /* renamed from: a, reason: collision with root package name */
    public final Context f835a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f836b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(f fVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 0);
        Objects.requireNonNull(fVar);
        this.f836b = fVar;
        this.f835a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i5 = message.what;
        if (i5 != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 39);
            sb.append("Don't know how to handle this message: ");
            sb.append(i5);
            Log.w("GoogleApiAvailability", sb.toString());
            return;
        }
        int i6 = g.f821a;
        f fVar = this.f836b;
        Context context = this.f835a;
        int c6 = fVar.c(context, i6);
        int i7 = i.f828e;
        if (c6 == 1 || c6 == 2 || c6 == 3 || c6 == 9) {
            Intent b2 = fVar.b(c6, context, "n");
            fVar.g(context, c6, b2 == null ? null : PendingIntent.getActivity(context, 0, b2, 201326592));
        }
    }
}
