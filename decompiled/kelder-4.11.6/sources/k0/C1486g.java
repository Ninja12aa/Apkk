package k0;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: k0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1486g {

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f10405a;

    /* renamed from: b, reason: collision with root package name */
    public IconCompat f10406b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10407c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10408d;

    /* renamed from: e, reason: collision with root package name */
    public final int f10409e;

    /* renamed from: f, reason: collision with root package name */
    public final CharSequence f10410f;

    /* renamed from: g, reason: collision with root package name */
    public final PendingIntent f10411g;

    public C1486g(String str, PendingIntent pendingIntent) {
        IconCompat b2 = IconCompat.b(2131165301);
        Bundle bundle = new Bundle();
        this.f10408d = true;
        this.f10406b = b2;
        if (b2.d() == 2) {
            this.f10409e = b2.c();
        }
        this.f10410f = k.b(str);
        this.f10411g = pendingIntent;
        this.f10405a = bundle;
        this.f10407c = true;
        this.f10408d = true;
    }
}
