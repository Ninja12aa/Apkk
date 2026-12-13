package H1;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.tika.pipes.PipesServer;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1508c;
import y0.C1521p;

/* renamed from: H1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0048f {

    /* renamed from: a, reason: collision with root package name */
    public final int f2601a;

    /* renamed from: b, reason: collision with root package name */
    public final List f2602b;

    public C0048f(int i9, List list) {
        this.f2601a = i9;
        this.f2602b = list;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public I a(int i9, t3.o oVar) {
        if (i9 != 2) {
            String str = (String) oVar.f16299c;
            if (i9 == 3 || i9 == 4) {
                return new x(new u(str, oVar.c(), "video/mp2t"));
            }
            if (i9 == 21) {
                return new x(new C0050h());
            }
            if (i9 == 27) {
                if (c(4)) {
                    return null;
                }
                return new x(new q(new p2.b(8, b(oVar)), c(1), c(8)));
            }
            if (i9 == 36) {
                return new x(new s(new p2.b(8, b(oVar))));
            }
            if (i9 == 45) {
                return new x(new v());
            }
            if (i9 == 89) {
                return new x(new C0050h((List) oVar.f16300d));
            }
            if (i9 == 172) {
                return new x(new C0044b(str, oVar.c(), 1, "video/mp2t"));
            }
            if (i9 == 257) {
                return new D(new s3.k("application/vnd.dvb.ait"));
            }
            if (i9 != 138) {
                if (i9 == 139) {
                    return new x(new C0049g(str, oVar.c(), 5408));
                }
                switch (i9) {
                    case 15:
                        if (c(2)) {
                            return null;
                        }
                        return new x(new C0047e(false, str, oVar.c(), "video/mp2t"));
                    case 16:
                        return new x(new n(new s3.k(b(oVar))));
                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                        if (c(2)) {
                            return null;
                        }
                        return new x(new t(str, oVar.c()));
                    default:
                        switch (i9) {
                            case 128:
                                break;
                            case 129:
                                return new x(new C0044b(str, oVar.c(), 0, "video/mp2t"));
                            case 130:
                                if (!c(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i9) {
                                    case 134:
                                        if (c(16)) {
                                            return null;
                                        }
                                        return new D(new s3.k("application/x-scte35"));
                                    case 135:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                }
            }
            return new x(new C0049g(str, oVar.c(), 4096));
        }
        return new x(new k(new s3.k(b(oVar)), "video/mp2t"));
    }

    public List b(t3.o oVar) {
        String str;
        int i9;
        List list;
        boolean c3 = c(32);
        List list2 = this.f2602b;
        if (c3) {
            return list2;
        }
        C1521p c1521p = new C1521p((byte[]) oVar.f16301e);
        while (c1521p.a() > 0) {
            int x8 = c1521p.x();
            int x9 = c1521p.f17718b + c1521p.x();
            if (x8 == 134) {
                ArrayList arrayList = new ArrayList();
                int x10 = c1521p.x() & 31;
                for (int i10 = 0; i10 < x10; i10++) {
                    String v9 = c1521p.v(3, StandardCharsets.UTF_8);
                    int x11 = c1521p.x();
                    boolean z8 = (x11 & 128) != 0;
                    if (z8) {
                        i9 = x11 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i9 = 1;
                    }
                    byte x12 = (byte) c1521p.x();
                    c1521p.K(1);
                    if (z8) {
                        boolean z9 = (x12 & 64) != 0;
                        byte[] bArr = AbstractC1508c.f17675a;
                        list = Collections.singletonList(z9 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    C1371n c1371n = new C1371n();
                    c1371n.m = AbstractC1341D.n(str);
                    c1371n.f16923d = v9;
                    c1371n.f16915J = i9;
                    c1371n.f16933p = list;
                    arrayList.add(new C1372o(c1371n));
                }
                list2 = arrayList;
            }
            c1521p.J(x9);
        }
        return list2;
    }

    public boolean c(int i9) {
        return (i9 & this.f2601a) != 0;
    }

    public C0048f() {
        this.f2601a = 1;
        this.f2602b = Collections.singletonList(null);
    }

    public C0048f(ArrayList arrayList) {
        this.f2601a = 0;
        this.f2602b = arrayList;
    }
}
