package com.huawei.hms.availableupdate;

import android.app.Activity;
import java.util.ArrayList;

/* JADX INFO: compiled from: NotInstalledHmsResolveMgr.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f22665b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f22666c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f22667a = new ArrayList(1);

    public void a(Activity activity) {
        synchronized (f22666c) {
            try {
                for (Activity activity2 : this.f22667a) {
                    if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                        activity2.finish();
                    }
                }
                this.f22667a.add(activity);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(Activity activity) {
        synchronized (f22666c) {
            this.f22667a.remove(activity);
        }
    }
}
