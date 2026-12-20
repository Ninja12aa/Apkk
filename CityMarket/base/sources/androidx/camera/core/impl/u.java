package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.F;

/* JADX INFO: compiled from: StreamSpec.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Range<Integer> f13788a = new Range<>(0, 0);

    /* JADX INFO: compiled from: StreamSpec.java */
    public static abstract class a {
    }

    public static f.b a(Size size) {
        f.b bVar = new f.b();
        bVar.b(size);
        bVar.f13718b = size;
        bVar.f13720d = 0;
        Range<Integer> range = f13788a;
        if (range == null) {
            throw new NullPointerException("Null expectedFrameRateRange");
        }
        bVar.f13721e = range;
        F f10 = F.f13462d;
        if (f10 == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        bVar.f13719c = f10;
        bVar.f13723g = Boolean.FALSE;
        return bVar;
    }

    public abstract F b();

    public abstract Range<Integer> c();

    public abstract Config d();

    public abstract Size e();

    public abstract Size f();

    public abstract int g();

    public abstract boolean h();

    public abstract f.b i();
}
