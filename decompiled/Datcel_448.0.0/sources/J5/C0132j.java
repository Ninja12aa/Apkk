package J5;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutorService;
import x.C1427e;

/* renamed from: J5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0132j {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f3924c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static Q f3925d;

    /* renamed from: a, reason: collision with root package name */
    public final Object f3926a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3927b;

    public C0132j(ExecutorService executorService) {
        this.f3927b = new C1427e(0);
        this.f3926a = executorService;
    }

    public static Task a(Context context, Intent intent, boolean z8) {
        Q q4;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (f3924c) {
            try {
                if (f3925d == null) {
                    f3925d = new Q(context);
                }
                q4 = f3925d;
            } finally {
            }
        }
        if (!z8) {
            return q4.b(intent).continueWith(new L1.b(0), new D4.B(16));
        }
        if (B.q().t(context)) {
            synchronized (N.f3881b) {
                try {
                    N.a(context);
                    boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                    if (!booleanExtra) {
                        N.f3882c.a(N.f3880a);
                    }
                    q4.b(intent).addOnCompleteListener(new M(intent, 0));
                } finally {
                }
            }
        } else {
            q4.b(intent);
        }
        return Tasks.forResult(-1);
    }

    public Task b(final Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        boolean d4 = B3.b.d();
        final Context context = (Context) this.f3926a;
        boolean z8 = d4 && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z9 = (intent.getFlags() & 268435456) != 0;
        if (z8 && !z9) {
            return a(context, intent, z9);
        }
        L1.b bVar = (L1.b) this.f3927b;
        return Tasks.call(bVar, new J2.A(1, context, intent)).continueWithTask(bVar, new Continuation() { // from class: J5.i
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return (B3.b.d() && ((Integer) task.getResult()).intValue() == 402) ? C0132j.a(context, intent, z9).continueWith(new L1.b(0), new D4.B(15)) : task;
            }
        });
    }

    public C0132j(Context context) {
        this.f3926a = context;
        this.f3927b = new L1.b(0);
    }
}
