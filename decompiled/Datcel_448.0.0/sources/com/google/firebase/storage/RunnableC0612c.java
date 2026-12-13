package com.google.firebase.storage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.tasks.TaskCompletionSource;

/* renamed from: com.google.firebase.storage.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0612c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10996a;

    /* renamed from: b, reason: collision with root package name */
    public n f10997b;

    /* renamed from: c, reason: collision with root package name */
    public TaskCompletionSource f10998c;

    /* renamed from: d, reason: collision with root package name */
    public M5.e f10999d;

    public /* synthetic */ RunnableC0612c(int i9) {
        this.f10996a = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10996a) {
            case 0:
                n nVar = this.f10997b;
                N5.a aVar = new N5.a(nVar.b(), nVar.f11047b.f11009a, 0);
                this.f10999d.a(aVar, true);
                aVar.a(this.f10998c, null);
                break;
            default:
                n nVar2 = this.f10997b;
                N5.a aVar2 = new N5.a(nVar2.b(), nVar2.f11047b.f11009a, 1);
                this.f10999d.a(aVar2, true);
                Uri uri = null;
                if (aVar2.l()) {
                    String optString = aVar2.i().optString("downloadTokens");
                    if (!TextUtils.isEmpty(optString)) {
                        String str = optString.split(",", -1)[0];
                        Uri.Builder buildUpon = ((Uri) nVar2.b().f16022c).buildUpon();
                        buildUpon.appendQueryParameter("alt", "media");
                        buildUpon.appendQueryParameter("token", str);
                        uri = buildUpon.build();
                    }
                }
                TaskCompletionSource taskCompletionSource = this.f10998c;
                if (taskCompletionSource != null) {
                    aVar2.a(taskCompletionSource, uri);
                    break;
                }
                break;
        }
    }
}
