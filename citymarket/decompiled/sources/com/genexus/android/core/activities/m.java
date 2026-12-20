package com.genexus.android.core.activities;

import android.app.Activity;
import android.os.Bundle;
import java.util.List;
import java.util.Map;
import x2.h1;
import y3.f1;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private String f6633a = "<None>";

    /* renamed from: b, reason: collision with root package name */
    private d4.i f6634b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6635c;

    /* renamed from: d, reason: collision with root package name */
    private h1 f6636d;

    m() {
    }

    d4.i a(h1 h1Var, z2.b bVar) {
        d4.i iVar = this.f6634b;
        if (iVar == null || iVar.f().f36699b != bVar.f36699b) {
            return new d4.i(bVar, h1Var.h());
        }
        if (!this.f6634b.f().f36701d.equals(bVar.f36701d)) {
            this.f6634b = null;
            this.f6634b = a(h1Var, bVar);
        }
        return this.f6634b;
    }

    public boolean b() {
        return this.f6635c;
    }

    public d4.i c() {
        return this.f6634b;
    }

    public String d() {
        return this.f6633a;
    }

    public h1 e() {
        return this.f6636d;
    }

    boolean f(Activity activity, Bundle bundle) {
        if (bundle != null) {
            this.f6636d = h1.a(activity, f3.b.b(bundle));
            this.f6633a = bundle.getString("DataView");
            short s10 = bundle.getShort("Mode", (short) 0);
            List b10 = f1.b(bundle, "Parameters");
            Map c10 = f1.c(bundle, "BCFieldParameters");
            this.f6635c = bundle.getBoolean("IsSelecting");
            e3.h0 x10 = u3.g0.f34456a.getDefinition().x(this.f6633a);
            if (x10 != null) {
                this.f6636d = h1.a(activity, x10 instanceof e3.c0 ? f3.b.d(bundle, (e3.c0) x10) : x10 instanceof e3.g ? f3.b.b(bundle) : null);
                this.f6634b = a(this.f6636d, new z2.b(x10, s10, b10, c10));
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return d();
    }
}
