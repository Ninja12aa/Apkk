package O3;

import B.C0036y;
import O2.AbstractC0291n6;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import b3.InterfaceC0734a;
import c0.C0764m;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0421i {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f3233c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static M f3234d;

    /* renamed from: a, reason: collision with root package name */
    public final Object f3235a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3236b;

    public C0421i(ExecutorService executorService) {
        this.f3236b = new Y.k(0);
        this.f3235a = executorService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    public static b3.o a(Context context, Intent intent, boolean z3) {
        M m6;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (f3233c) {
            try {
                if (f3234d == null) {
                    f3234d = new M(context);
                }
                m6 = f3234d;
            } finally {
            }
        }
        if (z3) {
            if (y.v().y(context)) {
                synchronized (J.f3192b) {
                    try {
                        J.a(context);
                        boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                        if (!booleanExtra) {
                            J.f3193c.a(J.f3191a);
                        }
                        m6.b(intent).h(new C0036y(6, intent));
                    } finally {
                    }
                }
            } else {
                m6.b(intent);
            }
            return AbstractC0291n6.e(-1);
        }
        return m6.b(intent).k(new Object(), new B1.a(13));
    }

    public b3.o b(final Intent intent) {
        boolean z3;
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        final boolean z4 = false;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        final Context context = (Context) this.f3235a;
        J0.d dVar = (J0.d) this.f3236b;
        if (C2.b.a() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((intent.getFlags() & 268435456) != 0) {
            z4 = true;
        }
        if (z3 && !z4) {
            return a(context, intent, z4);
        }
        return AbstractC0291n6.c(dVar, new M1.G(context, 1, intent)).l(dVar, new InterfaceC0734a() { // from class: O3.h
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [java.util.concurrent.Executor, java.lang.Object] */
            @Override // b3.InterfaceC0734a
            public final Object i(b3.i iVar) {
                if (C2.b.a() && ((Integer) iVar.d()).intValue() == 402) {
                    return C0421i.a(context, intent, z4).k(new Object(), new B1.a(12));
                }
                return iVar;
            }
        });
    }

    public C0421i(Context context) {
        this.f3235a = context;
        this.f3236b = new Object();
    }

    public C0421i(C0764m c0764m, String str) {
        this.f3235a = c0764m;
        this.f3236b = str;
    }
}
