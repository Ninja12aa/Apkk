package com.android.volley.toolbox;

import android.content.Context;
import com.android.volley.o;
import com.android.volley.toolbox.d;
import java.io.File;

/* loaded from: classes.dex */
public abstract class n {

    class a implements d.c {

        /* renamed from: a, reason: collision with root package name */
        private File f6240a = null;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f6241b;

        a(Context context) {
            this.f6241b = context;
        }

        @Override // com.android.volley.toolbox.d.c
        public File get() {
            if (this.f6240a == null) {
                this.f6240a = new File(this.f6241b.getCacheDir(), "volley");
            }
            return this.f6240a;
        }
    }

    public static o a(Context context) {
        return c(context, null);
    }

    private static o b(Context context, com.android.volley.h hVar) {
        o oVar = new o(new d(new a(context.getApplicationContext())), hVar);
        oVar.g();
        return oVar;
    }

    public static o c(Context context, com.android.volley.toolbox.a aVar) {
        return b(context, aVar == null ? new b(new h()) : new b(aVar));
    }
}
