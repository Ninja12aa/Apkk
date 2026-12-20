package androidx.core.os;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;

/* loaded from: classes.dex */
final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f2889a = new c();

    private c() {
    }

    public static final void a(Bundle bundle, String str, Size size) {
        aa.k.f(bundle, "bundle");
        aa.k.f(str, "key");
        bundle.putSize(str, size);
    }

    public static final void b(Bundle bundle, String str, SizeF sizeF) {
        aa.k.f(bundle, "bundle");
        aa.k.f(str, "key");
        bundle.putSizeF(str, sizeF);
    }
}
