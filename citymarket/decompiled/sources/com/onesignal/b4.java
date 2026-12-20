package com.onesignal;

import android.content.ComponentName;
import android.net.Uri;
import o.c;

/* loaded from: classes3.dex */
abstract class b4 {

    private static class a extends o.d {

        /* renamed from: a, reason: collision with root package name */
        private String f25013a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f25014b;

        a(String str, boolean z10) {
            this.f25013a = str;
            this.f25014b = z10;
        }

        @Override // o.d
        public void a(ComponentName componentName, o.b bVar) {
            bVar.c(0L);
            o.e b10 = bVar.b(null);
            if (b10 == null) {
                return;
            }
            Uri parse = Uri.parse(this.f25013a);
            b10.c(parse, null, null);
            if (this.f25014b) {
                o.c a10 = new c.a(b10).a();
                a10.f32061a.setData(parse);
                a10.f32061a.addFlags(268435456);
                w3.f25638b.startActivity(a10.f32061a, a10.f32062b);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    private static boolean a() {
        return true;
    }

    protected static boolean b(String str, boolean z10) {
        if (!a()) {
            return false;
        }
        return o.b.a(w3.f25638b, "com.android.chrome", new a(str, z10));
    }
}
