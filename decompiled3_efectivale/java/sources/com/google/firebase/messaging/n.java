package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.gms.tasks.Continuation;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class n {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f11091c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static h1 f11092d;

    /* renamed from: a, reason: collision with root package name */
    private final Context f11093a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f11094b = m.f11090b;

    public n(Context context) {
        this.f11093a = context;
    }

    private static com.google.android.gms.tasks.c a(Context context, Intent intent) {
        return b(context, "com.google.firebase.MESSAGING_EVENT").c(intent).g(m.f11090b, new Continuation() { // from class: com.google.firebase.messaging.j
            @Override // com.google.android.gms.tasks.Continuation
            public final Object a(com.google.android.gms.tasks.c cVar) {
                return n.c(cVar);
            }
        });
    }

    private static h1 b(Context context, String str) {
        h1 h1Var;
        synchronized (f11091c) {
            try {
                if (f11092d == null) {
                    f11092d = new h1(context, "com.google.firebase.MESSAGING_EVENT");
                }
                h1Var = f11092d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return h1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Integer c(com.google.android.gms.tasks.c cVar) {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Integer e(com.google.android.gms.tasks.c cVar) {
        return 403;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ com.google.android.gms.tasks.c f(Context context, Intent intent, com.google.android.gms.tasks.c cVar) {
        if (a2.m.h() && ((Integer) cVar.j()).intValue() == 402) {
            return a(context, intent).g(m.f11090b, new Continuation() { // from class: com.google.firebase.messaging.k
                @Override // com.google.android.gms.tasks.Continuation
                public final Object a(com.google.android.gms.tasks.c cVar2) {
                    return n.e(cVar2);
                }
            });
        }
        return cVar;
    }

    public com.google.android.gms.tasks.c g(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return h(this.f11093a, intent);
    }

    public com.google.android.gms.tasks.c h(final Context context, final Intent intent) {
        boolean z6 = false;
        if (a2.m.h() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z6 = true;
        }
        int flags = intent.getFlags() & 268435456;
        if (z6 && flags == 0) {
            return a(context, intent);
        }
        return com.google.android.gms.tasks.f.c(this.f11094b, new Callable() { // from class: com.google.firebase.messaging.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer valueOf;
                valueOf = Integer.valueOf(s0.b().g(context, intent));
                return valueOf;
            }
        }).h(this.f11094b, new Continuation() { // from class: com.google.firebase.messaging.i
            @Override // com.google.android.gms.tasks.Continuation
            public final Object a(com.google.android.gms.tasks.c cVar) {
                return n.f(context, intent, cVar);
            }
        });
    }
}
