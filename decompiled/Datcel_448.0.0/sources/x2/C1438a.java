package x2;

import K7.d;
import K7.e;
import P7.h;
import Y6.f;
import android.content.Context;
import android.os.Bundle;

/* renamed from: x2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1438a {

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f17475b;

    /* renamed from: a, reason: collision with root package name */
    public final f f17476a;

    static {
        d dVar = e.f4116a;
        f17475b = e.f4117b.d().nextDouble() <= 1.0E-4d;
    }

    public C1438a(Context context) {
        this.f17476a = new f(context);
    }

    public final void a(String str, Bundle bundle) {
        if (f17475b && h.E(str, "gps")) {
            this.f17476a.r(str, bundle);
        }
    }
}
