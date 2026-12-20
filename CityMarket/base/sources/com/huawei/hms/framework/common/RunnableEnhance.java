package com.huawei.hms.framework.common;

/* JADX INFO: loaded from: classes3.dex */
public class RunnableEnhance implements Runnable {
    static final String TRANCELOGO = " ->";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f22887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22888b = Thread.currentThread().getName();

    public RunnableEnhance(Runnable runnable) {
        this.f22887a = runnable;
    }

    public String getParentName() {
        return this.f22888b;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f22887a.run();
    }
}
