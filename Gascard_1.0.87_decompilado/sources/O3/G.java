package O3;

import H.C0079i;
import O2.AbstractC0291n6;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G {

    /* renamed from: i, reason: collision with root package name */
    public static final long f3172i = TimeUnit.HOURS.toSeconds(8);
    public static final /* synthetic */ int j = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Context f3173a;

    /* renamed from: b, reason: collision with root package name */
    public final s f3174b;

    /* renamed from: c, reason: collision with root package name */
    public final l3.q f3175c;

    /* renamed from: d, reason: collision with root package name */
    public final FirebaseMessaging f3176d;

    /* renamed from: f, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f3178f;

    /* renamed from: h, reason: collision with root package name */
    public final E f3180h;

    /* renamed from: e, reason: collision with root package name */
    public final Y.f f3177e = new Y.k(0);

    /* renamed from: g, reason: collision with root package name */
    public boolean f3179g = false;

    /* JADX WARN: Type inference failed for: r0v0, types: [Y.f, Y.k] */
    public G(FirebaseMessaging firebaseMessaging, s sVar, E e5, l3.q qVar, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f3176d = firebaseMessaging;
        this.f3174b = sVar;
        this.f3180h = e5;
        this.f3175c = qVar;
        this.f3173a = context;
        this.f3178f = scheduledThreadPoolExecutor;
    }

    public static void a(b3.o oVar) {
        try {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            AbstractC0291n6.b(oVar, 30L);
        } catch (InterruptedException | TimeoutException e5) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e5);
        } catch (ExecutionException e6) {
            Throwable cause = e6.getCause();
            if (!(cause instanceof IOException)) {
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new IOException(e6);
            }
            throw ((IOException) cause);
        }
    }

    public final void b(String str) {
        String a6 = this.f3176d.a();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        l3.q qVar = this.f3175c;
        a(qVar.k(qVar.s(a6, "/topics/" + str, bundle)));
    }

    public final void c(String str) {
        String a6 = this.f3176d.a();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        bundle.putString("delete", "1");
        l3.q qVar = this.f3175c;
        a(qVar.k(qVar.s(a6, "/topics/" + str, bundle)));
    }

    public final b3.o d(D d6) {
        ArrayDeque arrayDeque;
        E e5 = this.f3180h;
        synchronized (e5) {
            C0079i c0079i = e5.f3166a;
            String str = d6.f3164c;
            c0079i.getClass();
            if (!TextUtils.isEmpty(str) && !str.contains((String) c0079i.f1328M)) {
                synchronized (((ArrayDeque) c0079i.f1329Q)) {
                    if (((ArrayDeque) c0079i.f1329Q).add(str)) {
                        ((ScheduledThreadPoolExecutor) c0079i.f1330X).execute(new A.d(17, c0079i));
                    }
                }
            }
        }
        b3.j jVar = new b3.j();
        synchronized (this.f3177e) {
            try {
                String str2 = d6.f3164c;
                if (this.f3177e.containsKey(str2)) {
                    arrayDeque = (ArrayDeque) this.f3177e.get(str2);
                } else {
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    this.f3177e.put(str2, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(jVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar.f6233a;
    }

    public final synchronized void e(boolean z3) {
        this.f3179g = z3;
    }

    public final void f() {
        boolean z3;
        if (this.f3180h.a() != null) {
            synchronized (this) {
                z3 = this.f3179g;
            }
            if (!z3) {
                h(0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0093 A[Catch: IOException -> 0x0062, TRY_LEAVE, TryCatch #2 {IOException -> 0x0062, blocks: (B:8:0x002b, B:13:0x008b, B:15:0x0093, B:61:0x003c, B:63:0x0044, B:65:0x004f, B:66:0x0065, B:68:0x006d, B:70:0x0078), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        D a6;
        E e5;
        while (true) {
            synchronized (this) {
                try {
                    a6 = this.f3180h.a();
                    if (a6 == null) {
                        break;
                    }
                } finally {
                }
            }
            try {
                String str = a6.f3163b;
                String str2 = a6.f3162a;
                int hashCode = str.hashCode();
                if (hashCode != 83) {
                    if (hashCode == 85 && str.equals("U")) {
                        c(str2);
                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                            Log.d("FirebaseMessaging", "Unsubscribe from topic: " + str2 + " succeeded.");
                        }
                        e5 = this.f3180h;
                        synchronized (e5) {
                            C0079i c0079i = e5.f3166a;
                            String str3 = a6.f3164c;
                            synchronized (((ArrayDeque) c0079i.f1329Q)) {
                                if (((ArrayDeque) c0079i.f1329Q).remove(str3)) {
                                    ((ScheduledThreadPoolExecutor) c0079i.f1330X).execute(new A.d(17, c0079i));
                                }
                            }
                        }
                        synchronized (this.f3177e) {
                            try {
                                String str4 = a6.f3164c;
                                if (this.f3177e.containsKey(str4)) {
                                    ArrayDeque arrayDeque = (ArrayDeque) this.f3177e.get(str4);
                                    b3.j jVar = (b3.j) arrayDeque.poll();
                                    if (jVar != null) {
                                        jVar.b(null);
                                    }
                                    if (arrayDeque.isEmpty()) {
                                        this.f3177e.remove(str4);
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Unknown topic operation" + a6 + ".");
                    }
                    e5 = this.f3180h;
                    synchronized (e5) {
                    }
                } else {
                    if (str.equals("S")) {
                        b(str2);
                        if (Log.isLoggable("FirebaseMessaging", 3)) {
                            Log.d("FirebaseMessaging", "Subscribe to topic: " + str2 + " succeeded.");
                        }
                        e5 = this.f3180h;
                        synchronized (e5) {
                        }
                    }
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                    }
                    e5 = this.f3180h;
                    synchronized (e5) {
                    }
                }
            } catch (IOException e6) {
                if (!"SERVICE_NOT_AVAILABLE".equals(e6.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e6.getMessage()) && !"TOO_MANY_SUBSCRIBERS".equals(e6.getMessage())) {
                    if (e6.getMessage() == null) {
                        Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                        return false;
                    }
                    throw e6;
                }
                Log.e("FirebaseMessaging", "Topic operation failed: " + e6.getMessage() + ". Will retry Topic operation.");
                return false;
            }
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "topic sync succeeded");
        }
        return true;
    }

    public final void h(long j6) {
        this.f3178f.schedule(new I(this, this.f3173a, this.f3174b, Math.min(Math.max(30L, 2 * j6), f3172i)), j6, TimeUnit.SECONDS);
        e(true);
    }
}
