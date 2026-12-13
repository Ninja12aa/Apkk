package M0;

import U4.e;
import k1.C0905b;
import n1.C1003a;
import o1.i;
import q1.c;
import v0.C1372o;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4348a = new a();

    public final android.support.v4.media.session.b a(C1372o c1372o) {
        String str = c1372o.f16970n;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new C0905b(0);
                case "application/x-icy":
                    return new C1003a();
                case "application/id3":
                    return new i(null);
                case "application/x-emsg":
                    return new C0905b(1);
                case "application/x-scte35":
                    return new c();
            }
        }
        throw new IllegalArgumentException(e.h("Attempted to create decoder for unsupported MIME type: ", str));
    }

    public final boolean b(C1372o c1372o) {
        String str = c1372o.f16970n;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }
}
