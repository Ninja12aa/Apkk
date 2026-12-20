package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: ResolutionInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1421h f13890a;

    /* JADX INFO: compiled from: ResolutionInfo.java */
    public static abstract class a {

        /* JADX INFO: renamed from: androidx.camera.core.n0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ResolutionInfo.java */
        public static abstract class AbstractC0184a {
        }

        public abstract Rect a();

        public abstract Size b();

        public abstract int c();
    }

    public n0(Size size, Rect rect, int i10) {
        C1421h.b bVar = new C1421h.b();
        if (size == null) {
            throw new NullPointerException("Null resolution");
        }
        bVar.f13622a = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        bVar.f13623b = rect;
        bVar.f13624c = Integer.valueOf(i10);
        String strConcat = bVar.f13622a == null ? " resolution" : "";
        strConcat = bVar.f13623b == null ? strConcat.concat(" cropRect") : strConcat;
        strConcat = bVar.f13624c == null ? androidx.camera.camera2.pipe.internal.j.l(strConcat, " rotationDegrees") : strConcat;
        if (!strConcat.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }
        this.f13890a = new C1421h(bVar.f13622a, bVar.f13623b, bVar.f13624c.intValue());
    }

    public final boolean equals(Object obj) {
        return this.f13890a.equals(obj);
    }

    public final int hashCode() {
        return this.f13890a.hashCode();
    }

    public final String toString() {
        return this.f13890a.toString();
    }
}
