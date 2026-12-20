package y3;

import g3.q;

/* loaded from: classes.dex */
public abstract class x2 {
    public static q.b a(q.b bVar, String str) {
        if (bVar == null) {
            return q.b.G("");
        }
        String l10 = bVar.l();
        if (l10 == null || l10.isEmpty()) {
            u3.g0.f34465j.c(String.format("Video is empty for property %s", str));
            return q.b.G("");
        }
        if ("VideoURI".equalsIgnoreCase(str)) {
            return q.b.G(l10);
        }
        if ("VideoName".equalsIgnoreCase(str)) {
            return q.b.G(n5.f.g(l10));
        }
        if ("VideoType".equalsIgnoreCase(str)) {
            return q.b.G(n5.f.f(l10));
        }
        throw new IllegalArgumentException(String.format("Unknown property ('%s').", str));
    }
}
