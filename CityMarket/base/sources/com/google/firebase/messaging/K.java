package com.google.firebase.messaging;

import W5.C1246k;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: TopicsSubscriber.java */
/* JADX INFO: loaded from: classes.dex */
public class K {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f22268h = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f22269i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f22271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H f22272c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScheduledExecutorService f22274e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final I f22276g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p080f0.a f22273d = new p080f0.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22275f = false;

    public K(s sVar, I i10, H h10, Context context, @NonNull ScheduledExecutorService scheduledExecutorService) {
        this.f22271b = sVar;
        this.f22276g = i10;
        this.f22272c = h10;
        this.f22270a = context;
        this.f22274e = scheduledExecutorService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(G g10, IOException iOException) {
        synchronized (this.f22273d) {
            try {
                String str = g10.f22254c;
                if (this.f22273d.containsKey(str)) {
                    ArrayDeque arrayDeque = (ArrayDeque) this.f22273d.get(str);
                    C1246k c1246k = (C1246k) arrayDeque.poll();
                    if (c1246k != null) {
                        if (iOException == null) {
                            c1246k.b(null);
                        } else {
                            c1246k.a(iOException);
                        }
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f22273d.remove(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    public final boolean b(G g10) throws IOException {
        byte b10;
        try {
            String str = g10.f22253b;
            int iHashCode = str.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && str.equals("U")) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("S")) {
                b10 = 0;
            } else {
                b10 = -1;
            }
            H h10 = this.f22272c;
            String str2 = g10.f22252a;
            if (b10 == 0) {
                O7.e eVar = h10.f22255a;
                String strA = ((O7.h) H.a(eVar.a())).a();
                h10.f22257c.a(false);
                h10.b(str2, strA, (String) H.a(eVar.getId()), "subscribe");
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Subscribe to topic: " + str2 + " succeeded.");
                }
            } else if (b10 == 1) {
                O7.e eVar2 = h10.f22255a;
                String strA2 = ((O7.h) H.a(eVar2.a())).a();
                h10.f22257c.a(false);
                h10.b(str2, strA2, (String) H.a(eVar2.getId()), "unsubscribe");
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + str2 + " succeeded.");
                }
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Unknown topic operation" + g10 + ".");
            }
            return true;
        } catch (IOException e10) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e10.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e10.getMessage())) {
                if (e10.getMessage() != null) {
                    throw e10;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e10.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    public final synchronized void c(boolean z10) {
        this.f22275f = z10;
    }

    public final boolean d() {
        while (true) {
            synchronized (this) {
                try {
                    G gB = this.f22276g.b();
                    if (gB == null) {
                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                            Log.d("FirebaseMessaging", "topic sync succeeded");
                        }
                        return true;
                    }
                    try {
                        if (!b(gB)) {
                            return false;
                        }
                        this.f22276g.c(gB);
                        a(gB, null);
                    } catch (IOException e10) {
                        Log.e("FirebaseMessaging", "Topic operation failed: " + e10.getMessage() + ". Won't retry Topic operation.");
                        this.f22276g.c(gB);
                        a(gB, e10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void e(long j10) {
        this.f22274e.schedule(new L(this, this.f22270a, this.f22271b, Math.min(Math.max(30L, 2 * j10), f22268h)), j10, TimeUnit.SECONDS);
        c(true);
    }
}
