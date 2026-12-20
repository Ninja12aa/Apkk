package com.google.firebase.crashlytics.internal.common;

import android.content.Context;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2455x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f21633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f21634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f21635d;

    public /* synthetic */ RunnableC2455x(B b10, String str, String str2, int i10) {
        this.f21632a = i10;
        this.f21633b = b10;
        this.f21634c = str;
        this.f21635d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21632a) {
            case 0:
                String str = this.f21634c;
                String str2 = this.f21635d;
                C2449q c2449q = this.f21633b.f21483h;
                c2449q.getClass();
                try {
                    c2449q.f21601d.f36861d.b(str, str2);
                    return;
                } catch (IllegalArgumentException e10) {
                    Context context = c2449q.f21598a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e10;
                    }
                    p293s7.f.f35828b.c("Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            default:
                this.f21633b.f21483h.m(this.f21634c, this.f21635d);
                return;
        }
    }
}
