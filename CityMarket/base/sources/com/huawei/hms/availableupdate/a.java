package com.huawei.hms.availableupdate;

import android.app.Activity;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: AppSpoofResolveMgr.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f22661c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f22662d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f22663a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f22664b = new ArrayList(1);

    public AtomicBoolean a() {
        return this.f22663a;
    }

    public void a(Activity activity) {
        synchronized (f22662d) {
            try {
                for (Activity activity2 : this.f22664b) {
                    if (activity2 != null && activity2 != activity && !activity2.isFinishing()) {
                        activity2.finish();
                    }
                }
                this.f22664b.add(activity);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(boolean z10) {
        this.f22663a.set(z10);
    }

    public void b(Activity activity) {
        synchronized (f22662d) {
            this.f22664b.remove(activity);
        }
    }
}
