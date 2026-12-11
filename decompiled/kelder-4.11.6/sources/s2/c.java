package s2;

import Y2.AbstractC0438i0;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import j2.EnumC1468d;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.Adler32;
import m2.j;
import t2.C1748h;
import t2.InterfaceC1744d;
import w2.AbstractC1843a;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11720a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1744d f11721b;

    /* renamed from: c, reason: collision with root package name */
    public final C1732a f11722c;

    public c(Context context, InterfaceC1744d interfaceC1744d, C1732a c1732a) {
        this.f11720a = context;
        this.f11721b = interfaceC1744d;
        this.f11722c = c1732a;
    }

    public final void a(j jVar, int i5, boolean z2) {
        Context context = this.f11720a;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(jVar.f10895a.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        EnumC1468d enumC1468d = jVar.f10897c;
        adler32.update(allocate.putInt(AbstractC1843a.a(enumC1468d)).array());
        byte[] bArr = jVar.f10896b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z2) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i6 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i6 >= i5) {
                        AbstractC0438i0.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", jVar);
                        return;
                    }
                }
            }
        }
        SQLiteDatabase a3 = ((C1748h) this.f11721b).a();
        String valueOf = String.valueOf(AbstractC1843a.a(enumC1468d));
        String str = jVar.f10895a;
        Cursor rawQuery = a3.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, valueOf});
        try {
            Long valueOf2 = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf2.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            C1732a c1732a = this.f11722c;
            builder.setMinimumLatency(c1732a.a(enumC1468d, longValue, i5));
            Set set = ((b) c1732a.f11716b.get(enumC1468d)).f11719c;
            if (set.contains(d.f11723S)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(d.f11725U)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(d.f11724T)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i5);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", AbstractC1843a.a(enumC1468d));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {jVar, Integer.valueOf(value), Long.valueOf(c1732a.a(enumC1468d, longValue, i5)), valueOf2, Integer.valueOf(i5)};
            String c6 = AbstractC0438i0.c("JobInfoScheduler");
            if (Log.isLoggable(c6, 3)) {
                Log.d(c6, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }
}
