package Z3;

import W2.u;
import X2.E3;

/* loaded from: classes.dex */
public final class h extends u {

    /* renamed from: h0, reason: collision with root package name */
    public final /* synthetic */ int f5100h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i5) {
        super(14);
        this.f5100h0 = i5;
    }

    @Override // W2.u
    public final int d(char c6, StringBuilder sb) {
        switch (this.f5100h0) {
            case 0:
                if (c6 == ' ') {
                    sb.append((char) 3);
                    return 1;
                }
                if (c6 >= '0' && c6 <= '9') {
                    sb.append((char) (c6 - ','));
                    return 1;
                }
                if (c6 >= 'a' && c6 <= 'z') {
                    sb.append((char) (c6 - 'S'));
                    return 1;
                }
                if (c6 < ' ') {
                    sb.append((char) 0);
                    sb.append(c6);
                } else if (c6 >= '!' && c6 <= '/') {
                    sb.append((char) 1);
                    sb.append((char) (c6 - '!'));
                } else if (c6 >= ':' && c6 <= '@') {
                    sb.append((char) 1);
                    sb.append((char) (c6 - '+'));
                } else if (c6 >= '[' && c6 <= '_') {
                    sb.append((char) 1);
                    sb.append((char) (c6 - 'E'));
                } else if (c6 == '`') {
                    sb.append((char) 2);
                    sb.append((char) (c6 - '`'));
                } else if (c6 >= 'A' && c6 <= 'Z') {
                    sb.append((char) 2);
                    sb.append((char) (c6 - '@'));
                } else {
                    if (c6 < '{' || c6 > 127) {
                        sb.append("\u0001\u001e");
                        return d((char) (c6 - 128), sb) + 2;
                    }
                    sb.append((char) 2);
                    sb.append((char) (c6 - '`'));
                }
                return 2;
            default:
                if (c6 == '\r') {
                    sb.append((char) 0);
                } else if (c6 == ' ') {
                    sb.append((char) 3);
                } else if (c6 == '*') {
                    sb.append((char) 1);
                } else if (c6 == '>') {
                    sb.append((char) 2);
                } else if (c6 >= '0' && c6 <= '9') {
                    sb.append((char) (c6 - ','));
                } else {
                    if (c6 < 'A' || c6 > 'Z') {
                        E3.b(c6);
                        throw null;
                    }
                    sb.append((char) (c6 - '3'));
                }
                return 1;
        }
    }

    @Override // W2.u, Z3.c
    public void e(d dVar) {
        switch (this.f5100h0) {
            case 1:
                StringBuilder sb = new StringBuilder();
                while (true) {
                    if (dVar.b()) {
                        char a3 = dVar.a();
                        dVar.f5079d++;
                        d(a3, sb);
                        if (sb.length() % 3 == 0) {
                            u.z(dVar, sb);
                            if (E3.f(dVar.f5076a, dVar.f5079d, 3) != 3) {
                                dVar.f5080e = 0;
                            }
                        }
                    }
                }
                m(dVar, sb);
                break;
            default:
                super.e(dVar);
                break;
        }
    }

    @Override // W2.u
    public final int i() {
        switch (this.f5100h0) {
            case 0:
                return 2;
            default:
                return 3;
        }
    }

    @Override // W2.u
    public void m(d dVar, StringBuilder sb) {
        switch (this.f5100h0) {
            case 1:
                StringBuilder sb2 = dVar.f5078c;
                dVar.c(sb2.length());
                int length = dVar.f5081f.f5089b - sb2.length();
                dVar.f5079d -= sb.length();
                String str = dVar.f5076a;
                if ((str.length() - dVar.f5082g) - dVar.f5079d > 1 || length > 1 || (str.length() - dVar.f5082g) - dVar.f5079d != length) {
                    dVar.d((char) 254);
                }
                if (dVar.f5080e < 0) {
                    dVar.f5080e = 0;
                    break;
                }
                break;
            default:
                super.m(dVar, sb);
                break;
        }
    }
}
