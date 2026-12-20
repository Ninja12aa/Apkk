package com.huawei.hms.adapter.sysobs;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class SystemManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SystemManager f22591a = new SystemManager();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f22592b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SystemNotifier f22593c = new a();

    public class a implements SystemNotifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f22594a = new ArrayList();

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyNoticeObservers(int i10) {
            synchronized (SystemManager.f22592b) {
                try {
                    Iterator it = this.f22594a.iterator();
                    while (it.hasNext()) {
                        if (((SystemObserver) it.next()).onNoticeResult(i10)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyObservers(int i10) {
            synchronized (SystemManager.f22592b) {
                try {
                    Iterator it = this.f22594a.iterator();
                    while (it.hasNext()) {
                        if (((SystemObserver) it.next()).onUpdateResult(i10)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void notifyObservers(Intent intent, String str) {
            synchronized (SystemManager.f22592b) {
                try {
                    Iterator it = this.f22594a.iterator();
                    while (it.hasNext()) {
                        if (((SystemObserver) it.next()).onSolutionResult(intent, str)) {
                            it.remove();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void registerObserver(SystemObserver systemObserver) {
            if (systemObserver == null || this.f22594a.contains(systemObserver)) {
                return;
            }
            synchronized (SystemManager.f22592b) {
                this.f22594a.add(systemObserver);
            }
        }

        @Override // com.huawei.hms.adapter.sysobs.SystemNotifier
        public void unRegisterObserver(SystemObserver systemObserver) {
            synchronized (SystemManager.f22592b) {
                this.f22594a.remove(systemObserver);
            }
        }
    }

    private SystemManager() {
    }

    public static SystemManager getInstance() {
        return f22591a;
    }

    public static SystemNotifier getSystemNotifier() {
        return f22593c;
    }

    public void notifyNoticeResult(int i10) {
        f22593c.notifyNoticeObservers(i10);
    }

    public void notifyResolutionResult(Intent intent, String str) {
        f22593c.notifyObservers(intent, str);
    }

    public void notifyUpdateResult(int i10) {
        f22593c.notifyObservers(i10);
    }
}
