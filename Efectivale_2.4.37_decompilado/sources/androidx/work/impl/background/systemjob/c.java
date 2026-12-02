package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.core.os.BuildCompat;
import androidx.work.c;
import androidx.work.i;
import androidx.work.impl.model.k;
import androidx.work.j;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    private static final String f5056b = i.f("SystemJobInfoConverter");

    /* renamed from: a, reason: collision with root package name */
    private final ComponentName f5057a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5058a;

        static {
            int[] iArr = new int[j.values().length];
            f5058a = iArr;
            try {
                iArr[j.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5058a[j.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5058a[j.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5058a[j.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5058a[j.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context) {
        this.f5057a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    private static JobInfo.TriggerContentUri b(c.a aVar) {
        boolean b7 = aVar.b();
        b.a();
        return androidx.work.impl.background.systemjob.a.a(aVar.a(), b7 ? 1 : 0);
    }

    static int c(j jVar) {
        int i6 = a.f5058a[jVar.ordinal()];
        if (i6 == 1) {
            return 0;
        }
        if (i6 == 2) {
            return 1;
        }
        if (i6 == 3) {
            return 2;
        }
        if (i6 != 4) {
            if (i6 == 5 && Build.VERSION.SDK_INT >= 26) {
                return 4;
            }
        } else if (Build.VERSION.SDK_INT >= 24) {
            return 3;
        }
        i.c().a(f5056b, String.format("API version too low. Cannot convert network type value %s", jVar), new Throwable[0]);
        return 1;
    }

    static void d(JobInfo.Builder builder, j jVar) {
        if (Build.VERSION.SDK_INT >= 30 && jVar == j.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        } else {
            builder.setRequiredNetworkType(c(jVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JobInfo a(k kVar, int i6) {
        boolean z6;
        int i7;
        androidx.work.b bVar = kVar.f5179j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", kVar.f5170a);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", kVar.d());
        JobInfo.Builder extras = new JobInfo.Builder(i6, this.f5057a).setRequiresCharging(bVar.g()).setRequiresDeviceIdle(bVar.h()).setExtras(persistableBundle);
        d(extras, bVar.b());
        boolean z7 = false;
        if (!bVar.h()) {
            if (kVar.f5181l == androidx.work.a.LINEAR) {
                i7 = 0;
            } else {
                i7 = 1;
            }
            extras.setBackoffCriteria(kVar.f5182m, i7);
        }
        long max = Math.max(kVar.a() - System.currentTimeMillis(), 0L);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!kVar.f5186q) {
            extras.setImportantWhileForeground(true);
        }
        if (i8 >= 24 && bVar.e()) {
            Iterator it = bVar.a().b().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(b((c.a) it.next()));
            }
            extras.setTriggerContentUpdateDelay(bVar.c());
            extras.setTriggerContentMaxDelay(bVar.d());
        }
        extras.setPersisted(false);
        if (Build.VERSION.SDK_INT >= 26) {
            extras.setRequiresBatteryNotLow(bVar.f());
            extras.setRequiresStorageNotLow(bVar.i());
        }
        if (kVar.f5180k > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (max > 0) {
            z7 = true;
        }
        if (BuildCompat.c() && kVar.f5186q && !z6 && !z7) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
