package com.google.android.gms.internal.measurement;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;
import com.google.common.util.concurrent.AbstractC2403b;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ia, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1696ia {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static UserManager f18076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f18077b;

    private C1696ia() {
    }

    public static AbstractC2403b a(final Context context, final Callable callable, Executor executor) {
        com.google.common.util.concurrent.i iVar = new com.google.common.util.concurrent.i() { // from class: com.google.android.gms.internal.measurement.ga
            @Override // com.google.common.util.concurrent.i
            public final ListenableFuture call() {
                Executor executorA = com.google.common.util.concurrent.C.a();
                com.google.common.util.concurrent.E e10 = new com.google.common.util.concurrent.E(callable);
                executorA.execute(e10);
                return e10;
            }
        };
        if (b(context)) {
            com.google.common.util.concurrent.E e10 = new com.google.common.util.concurrent.E(iVar);
            executor.execute(e10);
            return e10;
        }
        final com.google.common.util.concurrent.D dR = com.google.common.util.concurrent.D.r();
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        final C1628ea c1628ea = new C1628ea(atomicBoolean, context, dR, iVar, executor);
        context.registerReceiver(c1628ea, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        if (b(context) && atomicBoolean.compareAndSet(false, true)) {
            try {
                context.unregisterReceiver(c1628ea);
            } catch (IllegalArgumentException e11) {
                Log.w("DirectBootUtils", "Failed to unregister receiver", e11);
            }
            com.google.common.util.concurrent.E e12 = new com.google.common.util.concurrent.E(iVar);
            executor.execute(e12);
            dR.p(e12);
        } else {
            dR.c(new Runnable() { // from class: com.google.android.gms.internal.measurement.fa
                @Override // java.lang.Runnable
                public final void run() {
                    com.google.common.util.concurrent.D d10 = dR;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    Context context2 = context;
                    BroadcastReceiver broadcastReceiver = c1628ea;
                    if ((d10.f21026a instanceof AbstractC2403b.c) && atomicBoolean2.compareAndSet(false, true)) {
                        try {
                            context2.unregisterReceiver(broadcastReceiver);
                        } catch (IllegalArgumentException e13) {
                            Log.w("DirectBootUtils", "Failed to unregister receiver", e13);
                        }
                    }
                }
            }, com.google.common.util.concurrent.C.a());
        }
        return dR;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0050 A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, blocks: (B:7:0x0009, B:9:0x000d, B:16:0x0017, B:18:0x001b, B:19:0x0025, B:32:0x0050, B:33:0x0052, B:22:0x002b, B:24:0x0031, B:28:0x003e, B:30:0x004c), top: B:39:0x0009, inners: #0 }] */
    @TargetApi(24)
    public static boolean b(Context context) {
        if (f18077b) {
            return true;
        }
        synchronized (C1696ia.class) {
            try {
                if (f18077b) {
                    return true;
                }
                int i10 = 1;
                while (true) {
                    boolean z10 = false;
                    if (i10 <= 2) {
                        if (f18076a == null) {
                            f18076a = (UserManager) context.getSystemService(UserManager.class);
                        }
                        UserManager userManager = f18076a;
                        if (userManager == null) {
                            z10 = true;
                        } else {
                            try {
                                if (userManager.isUserUnlocked() || !userManager.isUserRunning(Process.myUserHandle())) {
                                    z10 = true;
                                }
                            } catch (NullPointerException e10) {
                                Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e10);
                                f18076a = null;
                                i10++;
                            }
                        }
                        if (z10) {
                            f18077b = true;
                        }
                        return z10;
                    }
                    if (z10) {
                        f18076a = null;
                    }
                    if (z10) {
                        f18077b = true;
                    }
                    return z10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
