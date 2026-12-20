package o;

import a.a;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private final a.b f32057a;

    /* renamed from: b, reason: collision with root package name */
    private final ComponentName f32058b;

    class a extends a.AbstractBinderC0000a {

        /* renamed from: a, reason: collision with root package name */
        private Handler f32059a = new Handler(Looper.getMainLooper());

        a(o.a aVar) {
        }

        @Override // a.a
        public void f(String str, Bundle bundle) {
        }

        @Override // a.a
        public void h(int i10, Bundle bundle) {
        }

        @Override // a.a
        public void i(String str, Bundle bundle) {
        }

        @Override // a.a
        public void k(Bundle bundle) {
        }

        @Override // a.a
        public void m(int i10, Uri uri, boolean z10, Bundle bundle) {
        }
    }

    b(a.b bVar, ComponentName componentName) {
        this.f32057a = bVar;
        this.f32058b = componentName;
    }

    public static boolean a(Context context, String str, d dVar) {
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, dVar, 33);
    }

    public e b(o.a aVar) {
        a aVar2 = new a(aVar);
        try {
            if (this.f32057a.c(aVar2)) {
                return new e(this.f32057a, aVar2, this.f32058b);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    public boolean c(long j10) {
        try {
            return this.f32057a.d(j10);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
