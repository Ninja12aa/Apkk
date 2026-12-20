package com.appsflyer.internal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16907a;

    public /* synthetic */ l(int i10) {
        this.f16907a = i10;
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16907a) {
            case 0:
                AFj1rSDK.getCurrencyIso4217Code();
                break;
        }
    }
}
