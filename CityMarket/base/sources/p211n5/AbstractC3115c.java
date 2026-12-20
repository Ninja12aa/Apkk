package p211n5;

import G5.p;
import W5.K;
import W5.m;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.lang.ref.SoftReference;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p386y5.b;

/* JADX INFO: renamed from: n5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3115c extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SoftReference f33617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static SoftReference f33618b;

    public abstract int a(@NonNull Context context, @NonNull C3113a c3113a);

    public void b(@NonNull Bundle bundle) {
    }

    public final int c(@NonNull Context context, @NonNull Intent intent) {
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("pending_intent");
        if (pendingIntent != null) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException unused) {
                Log.e("CloudMessagingReceiver", "Notification pending intent canceled");
            }
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            extras.remove("pending_intent");
        } else {
            extras = new Bundle();
        }
        if (Objects.equals(intent.getAction(), "com.google.firebase.messaging.NOTIFICATION_DISMISS")) {
            b(extras);
            return -1;
        }
        Log.e("CloudMessagingReceiver", "Unknown notification action");
        return 500;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NonNull final Context context, @NonNull final Intent intent) {
        ExecutorService executorService;
        if (intent == null) {
            return;
        }
        final boolean zIsOrderedBroadcast = isOrderedBroadcast();
        final BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        synchronized (AbstractC3115c.class) {
            try {
                SoftReference softReference = f33617a;
                ExecutorService executorServiceUnconfigurableExecutorService = softReference != null ? (ExecutorService) softReference.get() : null;
                if (executorServiceUnconfigurableExecutorService == null) {
                    int i10 = p.f2420a;
                    executorServiceUnconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new b("firebase-iid-executor")));
                    f33617a = new SoftReference(executorServiceUnconfigurableExecutorService);
                }
                executorService = executorServiceUnconfigurableExecutorService;
            } catch (Throwable th) {
                throw th;
            }
        }
        executorService.execute(new Runnable() { // from class: n5.r
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                Executor executorUnconfigurableExecutorService;
                int iC;
                AbstractC3115c abstractC3115c = this.f33650a;
                Intent intent2 = intent;
                final Context context2 = context;
                boolean z10 = zIsOrderedBroadcast;
                BroadcastReceiver.PendingResult pendingResult = pendingResultGoAsync;
                abstractC3115c.getClass();
                try {
                    Parcelable parcelableExtra = intent2.getParcelableExtra("wrapped_intent");
                    Intent intent3 = parcelableExtra instanceof Intent ? (Intent) parcelableExtra : null;
                    if (intent3 != null) {
                        iC = abstractC3115c.c(context2, intent3);
                    } else if (intent2.getExtras() == null) {
                        iC = 500;
                    } else {
                        final C3113a c3113a = new C3113a(intent2);
                        final CountDownLatch countDownLatch = new CountDownLatch(1);
                        synchronized (AbstractC3115c.class) {
                            try {
                                SoftReference softReference2 = AbstractC3115c.f33618b;
                                executorUnconfigurableExecutorService = softReference2 != null ? (Executor) softReference2.get() : null;
                                if (executorUnconfigurableExecutorService == null) {
                                    int i11 = p.f2420a;
                                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b("pscm-ack-executor"));
                                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                                    executorUnconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                                    AbstractC3115c.f33618b = new SoftReference(executorUnconfigurableExecutorService);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        executorUnconfigurableExecutorService.execute(new Runnable() { // from class: n5.p
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i12;
                                K kB;
                                C3113a c3113a2 = c3113a;
                                Intent intent4 = c3113a2.f33616a;
                                String stringExtra = intent4.getStringExtra("google.message_id");
                                if (stringExtra == null) {
                                    stringExtra = intent4.getStringExtra("message_id");
                                }
                                if (TextUtils.isEmpty(stringExtra)) {
                                    kB = m.e(null);
                                } else {
                                    Bundle bundle = new Bundle();
                                    Intent intent5 = c3113a2.f33616a;
                                    String stringExtra2 = intent5.getStringExtra("google.message_id");
                                    if (stringExtra2 == null) {
                                        stringExtra2 = intent5.getStringExtra("message_id");
                                    }
                                    bundle.putString("google.message_id", stringExtra2);
                                    Intent intent6 = c3113a2.f33616a;
                                    Integer numValueOf = intent6.hasExtra("google.product_id") ? Integer.valueOf(intent6.getIntExtra("google.product_id", 0)) : null;
                                    if (numValueOf != null) {
                                        bundle.putInt("google.product_id", numValueOf.intValue());
                                    }
                                    bundle.putBoolean("supports_message_handled", true);
                                    G gA = G.a(context2);
                                    synchronized (gA) {
                                        i12 = gA.f33609d;
                                        gA.f33609d = i12 + 1;
                                    }
                                    kB = gA.b(new C(i12, 2, bundle));
                                }
                                s sVar = new Executor() { // from class: n5.s
                                    @Override // java.util.concurrent.Executor
                                    public final /* synthetic */ void execute(Runnable runnable) {
                                        runnable.run();
                                    }
                                };
                                final CountDownLatch countDownLatch2 = countDownLatch;
                                kB.b(sVar, new OnCompleteListener() { // from class: n5.q
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final /* synthetic */ void onComplete(Task task) {
                                        countDownLatch2.countDown();
                                    }
                                });
                            }
                        });
                        int iA = abstractC3115c.a(context2, c3113a);
                        try {
                            if (!countDownLatch.await(TimeUnit.SECONDS.toMillis(1L), TimeUnit.MILLISECONDS)) {
                                Log.w("CloudMessagingReceiver", "Message ack timed out");
                            }
                        } catch (InterruptedException e10) {
                            Log.w("CloudMessagingReceiver", "Message ack failed: ".concat(e10.toString()));
                        }
                        iC = iA;
                    }
                    if (z10 && pendingResult != null) {
                        pendingResult.setResultCode(iC);
                    }
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                } catch (Throwable th3) {
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    throw th3;
                }
            }
        });
    }
}
