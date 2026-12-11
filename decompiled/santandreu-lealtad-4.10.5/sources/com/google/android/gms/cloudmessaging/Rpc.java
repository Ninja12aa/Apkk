package com.google.android.gms.cloudmessaging;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.Constants;
import io.sentry.protocol.App;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* loaded from: classes3.dex */
public class Rpc {
    private static int zza;
    private static PendingIntent zzb;
    private static final Executor zzc = zzaf.zza;
    private static final Pattern zzk = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");
    private final Context zze;
    private final zzw zzf;
    private final ScheduledExecutorService zzg;
    private Messenger zzi;
    private zzd zzj;
    private final SimpleArrayMap zzd = new SimpleArrayMap();
    private final Messenger zzh = new Messenger(new zzy(this, Looper.getMainLooper()));

    public Rpc(Context context) {
        this.zze = context;
        this.zzf = new zzw(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("fcm-rpc-timeout-executor"));
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.zzg = scheduledThreadPoolExecutor;
    }

    static /* synthetic */ Task zzc(Bundle bundle) {
        return zzg(bundle) ? Tasks.forResult(null) : Tasks.forResult(bundle);
    }

    private static synchronized void zze(Context context, Intent intent) {
        synchronized (Rpc.class) {
            if (zzb == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                zzb = com.google.android.gms.internal.cloudmessaging.zzr.zza(context, 0, intent2, com.google.android.gms.internal.cloudmessaging.zzr.zza);
            }
            intent.putExtra(App.TYPE, zzb);
        }
    }

    private final void zzf(String str, Bundle bundle) {
        SimpleArrayMap simpleArrayMap = this.zzd;
        synchronized (simpleArrayMap) {
            TaskCompletionSource taskCompletionSource = (TaskCompletionSource) simpleArrayMap.remove(str);
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(bundle);
                return;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21);
            sb.append("Missing callback for ");
            sb.append(str);
            Log.w("Rpc", sb.toString());
        }
    }

    private static boolean zzg(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    private static synchronized String zzh() {
        String num;
        synchronized (Rpc.class) {
            int i = zza;
            zza = i + 1;
            num = Integer.toString(i);
        }
        return num;
    }

    private final Task zzi(Bundle bundle) {
        final String zzh = zzh();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        SimpleArrayMap simpleArrayMap = this.zzd;
        synchronized (simpleArrayMap) {
            simpleArrayMap.put(zzh, taskCompletionSource);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.zzf.zza() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        zze(this.zze, intent);
        StringBuilder sb = new StringBuilder(String.valueOf(zzh).length() + 5);
        sb.append("|ID|");
        sb.append(zzh);
        sb.append("|");
        intent.putExtra("kid", sb.toString());
        if (Log.isLoggable("Rpc", 3)) {
            String valueOf = String.valueOf(intent.getExtras());
            String.valueOf(valueOf);
            Log.d("Rpc", "Sending ".concat(String.valueOf(valueOf)));
        }
        intent.putExtra("google.messenger", this.zzh);
        if (this.zzi != null || this.zzj != null) {
            Message obtain = Message.obtain();
            obtain.obj = intent;
            try {
                Messenger messenger = this.zzi;
                if (messenger != null) {
                    messenger.send(obtain);
                } else {
                    this.zzj.zza.send(obtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
            }
            final ScheduledFuture<?> schedule = this.zzg.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzaa
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    if (TaskCompletionSource.this.trySetException(new IOException("TIMEOUT"))) {
                        Log.w("Rpc", "No response");
                    }
                }
            }, 30L, TimeUnit.SECONDS);
            taskCompletionSource.getTask().addOnCompleteListener(zzc, new OnCompleteListener() { // from class: com.google.android.gms.cloudmessaging.zzab
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final /* synthetic */ void onComplete(Task task) {
                    Rpc.this.zzb(zzh, schedule, task);
                }
            });
            return taskCompletionSource.getTask();
        }
        if (this.zzf.zza() == 2) {
            Context context = this.zze;
            if (Build.VERSION.SDK_INT < 34) {
                context.sendBroadcast(intent);
            } else {
                context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
            }
        } else {
            this.zze.startService(intent);
        }
        final ScheduledFuture schedule2 = this.zzg.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzaa
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                if (TaskCompletionSource.this.trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        taskCompletionSource.getTask().addOnCompleteListener(zzc, new OnCompleteListener() { // from class: com.google.android.gms.cloudmessaging.zzab
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final /* synthetic */ void onComplete(Task task) {
                Rpc.this.zzb(zzh, schedule2, task);
            }
        });
        return taskCompletionSource.getTask();
    }

    public Task<CloudMessage> getProxiedNotificationData() {
        return this.zzf.zzb() >= 241100000 ? zzv.zza(this.zze).zzc(5, Bundle.EMPTY).continueWith(zzc, zzac.zza) : Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    public Task<Void> messageHandled(CloudMessage cloudMessage) {
        if (this.zzf.zzb() < 233700000) {
            return Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putString(Constants.MessagePayloadKeys.MSGID, cloudMessage.getMessageId());
        Integer zza2 = cloudMessage.zza();
        if (zza2 != null) {
            bundle.putInt(Constants.MessagePayloadKeys.PRODUCT_ID, zza2.intValue());
        }
        return zzv.zza(this.zze).zzb(3, bundle);
    }

    public Task<Bundle> send(final Bundle bundle) {
        zzw zzwVar = this.zzf;
        return zzwVar.zzb() < 12000000 ? zzwVar.zza() != 0 ? zzi(bundle).continueWithTask(zzc, new Continuation() { // from class: com.google.android.gms.cloudmessaging.zzz
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                return Rpc.this.zza(bundle, task);
            }
        }) : Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE")) : zzv.zza(this.zze).zzc(1, bundle).continueWith(zzc, zzae.zza);
    }

    public Task<Void> setRetainProxiedNotifications(boolean z) {
        if (this.zzf.zzb() < 241100000) {
            return Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z);
        return zzv.zza(this.zze).zzb(4, bundle);
    }

    final /* synthetic */ Task zza(Bundle bundle, Task task) {
        return (task.isSuccessful() && zzg((Bundle) task.getResult())) ? zzi(bundle).onSuccessTask(zzc, zzad.zza) : task;
    }

    final /* synthetic */ void zzb(String str, ScheduledFuture scheduledFuture, Task task) {
        SimpleArrayMap simpleArrayMap = this.zzd;
        synchronized (simpleArrayMap) {
            simpleArrayMap.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    final /* synthetic */ void zzd(Message message) {
        if (message == null || !(message.obj instanceof Intent)) {
            Log.w("Rpc", "Dropping invalid message");
            return;
        }
        Intent intent = (Intent) message.obj;
        intent.setExtrasClassLoader(new zzc());
        if (intent.hasExtra("google.messenger")) {
            Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
            if (parcelableExtra instanceof zzd) {
                this.zzj = (zzd) parcelableExtra;
            }
            if (parcelableExtra instanceof Messenger) {
                this.zzi = (Messenger) parcelableExtra;
            }
        }
        Intent intent2 = (Intent) message.obj;
        String action = intent2.getAction();
        if (!Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
            if (Log.isLoggable("Rpc", 3)) {
                String.valueOf(action);
                Log.d("Rpc", "Unexpected response action: ".concat(String.valueOf(action)));
                return;
            }
            return;
        }
        String stringExtra = intent2.getStringExtra("registration_id");
        if (stringExtra == null) {
            stringExtra = intent2.getStringExtra("unregistered");
        }
        if (stringExtra != null) {
            Matcher matcher = zzk.matcher(stringExtra);
            if (!matcher.matches()) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Unexpected response string: ".concat(stringExtra));
                    return;
                }
                return;
            }
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            if (group != null) {
                Bundle extras = intent2.getExtras();
                extras.putString("registration_id", group2);
                zzf(group, extras);
                return;
            }
            return;
        }
        String stringExtra2 = intent2.getStringExtra("error");
        if (stringExtra2 == null) {
            String valueOf = String.valueOf(intent2.getExtras());
            String.valueOf(valueOf);
            Log.w("Rpc", "Unexpected response, no error or registration id ".concat(String.valueOf(valueOf)));
            return;
        }
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Received InstanceID error ".concat(stringExtra2));
        }
        if (!stringExtra2.startsWith("|")) {
            SimpleArrayMap simpleArrayMap = this.zzd;
            synchronized (simpleArrayMap) {
                for (int i = 0; i < simpleArrayMap.getSize(); i++) {
                    zzf((String) simpleArrayMap.keyAt(i), intent2.getExtras());
                }
            }
            return;
        }
        String[] split = stringExtra2.split("\\|");
        if (split.length <= 2 || !Objects.equals(split[1], "ID")) {
            Log.w("Rpc", "Unexpected structured response ".concat(stringExtra2));
            return;
        }
        String str = split[2];
        String str2 = split[3];
        if (str2.startsWith(":")) {
            str2 = str2.substring(1);
        }
        zzf(str, intent2.putExtra("error", str2).getExtras());
    }
}
