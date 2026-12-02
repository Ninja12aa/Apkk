package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@KeepForSdk
/* loaded from: classes.dex */
public class LifecycleCallback {

    /* renamed from: b, reason: collision with root package name */
    protected final LifecycleFragment f7106b;

    /* JADX INFO: Access modifiers changed from: protected */
    public LifecycleCallback(LifecycleFragment lifecycleFragment) {
        this.f7106b = lifecycleFragment;
    }

    public static LifecycleFragment c(Activity activity) {
        return d(new r1.c(activity));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static LifecycleFragment d(r1.c cVar) {
        if (cVar.d()) {
            return r1.c0.o(cVar.b());
        }
        if (cVar.c()) {
            return r1.a0.f(cVar.a());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    @Keep
    private static LifecycleFragment getChimeraLifecycleFragmentImpl(r1.c cVar) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    public Activity b() {
        Activity d6 = this.f7106b.d();
        t1.e.m(d6);
        return d6;
    }

    public void g() {
    }

    public void h() {
    }

    public void j() {
    }

    public void k() {
    }

    public void f(Bundle bundle) {
    }

    public void i(Bundle bundle) {
    }

    public void e(int i6, int i7, Intent intent) {
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
