package J5;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import x.C1427e;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: i, reason: collision with root package name */
    public static final long f3858i = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f3859j = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Context f3860a;

    /* renamed from: b, reason: collision with root package name */
    public final v f3861b;

    /* renamed from: c, reason: collision with root package name */
    public final com.google.crypto.tink.internal.r f3862c;

    /* renamed from: d, reason: collision with root package name */
    public final FirebaseMessaging f3863d;

    /* renamed from: f, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f3865f;

    /* renamed from: h, reason: collision with root package name */
    public final H f3867h;

    /* renamed from: e, reason: collision with root package name */
    public final C1427e f3864e = new C1427e(0);

    /* renamed from: g, reason: collision with root package name */
    public boolean f3866g = false;

    public J(FirebaseMessaging firebaseMessaging, v vVar, H h9, com.google.crypto.tink.internal.r rVar, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f3863d = firebaseMessaging;
        this.f3861b = vVar;
        this.f3867h = h9;
        this.f3862c = rVar;
        this.f3860a = context;
        this.f3865f = scheduledThreadPoolExecutor;
    }

    public static void a(Task task) {
        try {
            Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e9) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e9);
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e10);
            }
            throw ((RuntimeException) cause);
        }
    }

    public final void b(String str) {
        String a2 = this.f3863d.a();
        com.google.crypto.tink.internal.r rVar = this.f3862c;
        rVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        a(rVar.g(rVar.n(a2, "/topics/" + str, bundle)));
    }

    public final void c(String str) {
        String a2 = this.f3863d.a();
        com.google.crypto.tink.internal.r rVar = this.f3862c;
        rVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        bundle.putString("delete", "1");
        a(rVar.g(rVar.n(a2, "/topics/" + str, bundle)));
    }

    public final Task d(G g2) {
        ArrayDeque arrayDeque;
        H h9 = this.f3867h;
        synchronized (h9) {
            C4.k kVar = h9.f3851a;
            String str = g2.f3849c;
            kVar.getClass();
            if (!TextUtils.isEmpty(str) && !str.contains((String) kVar.f1098c)) {
                synchronized (((ArrayDeque) kVar.f1099d)) {
                    if (((ArrayDeque) kVar.f1099d).add(str)) {
                        ((ScheduledThreadPoolExecutor) kVar.f1100e).execute(new A6.m(kVar, 15));
                    }
                }
            }
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        synchronized (this.f3864e) {
            try {
                String str2 = g2.f3849c;
                if (this.f3864e.containsKey(str2)) {
                    arrayDeque = (ArrayDeque) this.f3864e.get(str2);
                } else {
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    this.f3864e.put(str2, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(taskCompletionSource);
            } catch (Throwable th) {
                throw th;
            }
        }
        return taskCompletionSource.getTask();
    }

    public final synchronized void e(boolean z8) {
        this.f3866g = z8;
    }

    public final void f() {
        boolean z8;
        if (this.f3867h.a() != null) {
            synchronized (this) {
                z8 = this.f3866g;
            }
            if (z8) {
                return;
            }
            h(0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0094 A[Catch: IOException -> 0x0043, TryCatch #1 {IOException -> 0x0043, blocks: (B:8:0x002a, B:17:0x0059, B:19:0x0061, B:65:0x0076, B:67:0x0081, B:68:0x0094, B:70:0x009f, B:71:0x0039, B:74:0x0046), top: B:7:0x002a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        G a2;
        char c3;
        H h9;
        while (true) {
            synchronized (this) {
                try {
                    a2 = this.f3867h.a();
                    if (a2 == null) {
                        break;
                    }
                } finally {
                }
            }
            try {
                String str = a2.f3848b;
                int hashCode = str.hashCode();
                if (hashCode != 83) {
                    if (hashCode == 85 && str.equals("U")) {
                        c3 = 1;
                        String str2 = a2.f3847a;
                        if (c3 != 0) {
                            b(str2);
                            if (Log.isLoggable("FirebaseMessaging", 3)) {
                                Log.d("FirebaseMessaging", "Subscribe to topic: " + str2 + " succeeded.");
                            }
                        } else if (c3 == 1) {
                            c(str2);
                            if (Log.isLoggable("FirebaseMessaging", 3)) {
                                Log.d("FirebaseMessaging", "Unsubscribe from topic: " + str2 + " succeeded.");
                            }
                        } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                            Log.d("FirebaseMessaging", "Unknown topic operation" + a2 + ".");
                        }
                        h9 = this.f3867h;
                        synchronized (h9) {
                            C4.k kVar = h9.f3851a;
                            String str3 = a2.f3849c;
                            synchronized (((ArrayDeque) kVar.f1099d)) {
                                if (((ArrayDeque) kVar.f1099d).remove(str3)) {
                                    ((ScheduledThreadPoolExecutor) kVar.f1100e).execute(new A6.m(kVar, 15));
                                }
                            }
                        }
                        synchronized (this.f3864e) {
                            try {
                                String str4 = a2.f3849c;
                                if (this.f3864e.containsKey(str4)) {
                                    ArrayDeque arrayDeque = (ArrayDeque) this.f3864e.get(str4);
                                    TaskCompletionSource taskCompletionSource = (TaskCompletionSource) arrayDeque.poll();
                                    if (taskCompletionSource != null) {
                                        taskCompletionSource.setResult(null);
                                    }
                                    if (arrayDeque.isEmpty()) {
                                        this.f3864e.remove(str4);
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                    c3 = 65535;
                    String str22 = a2.f3847a;
                    if (c3 != 0) {
                    }
                    h9 = this.f3867h;
                    synchronized (h9) {
                    }
                } else {
                    if (str.equals("S")) {
                        c3 = 0;
                        String str222 = a2.f3847a;
                        if (c3 != 0) {
                        }
                        h9 = this.f3867h;
                        synchronized (h9) {
                        }
                    }
                    c3 = 65535;
                    String str2222 = a2.f3847a;
                    if (c3 != 0) {
                    }
                    h9 = this.f3867h;
                    synchronized (h9) {
                    }
                }
            } catch (IOException e9) {
                if ("SERVICE_NOT_AVAILABLE".equals(e9.getMessage()) || "INTERNAL_SERVER_ERROR".equals(e9.getMessage()) || "TOO_MANY_SUBSCRIBERS".equals(e9.getMessage())) {
                    Log.e("FirebaseMessaging", "Topic operation failed: " + e9.getMessage() + ". Will retry Topic operation.");
                } else {
                    if (e9.getMessage() != null) {
                        throw e9;
                    }
                    Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                }
                return false;
            }
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "topic sync succeeded");
        }
        return true;
    }

    public final void h(long j9) {
        long min = Math.min(Math.max(30L, 2 * j9), f3858i);
        this.f3865f.schedule(new L(this, this.f3860a, this.f3861b, min), j9, TimeUnit.SECONDS);
        e(true);
    }
}
