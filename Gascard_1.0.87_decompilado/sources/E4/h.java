package E4;

import O2.AbstractC0384x0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends io.sentry.util.g {

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ int f927M;

    public /* synthetic */ h(int i6) {
        this.f927M = i6;
    }

    @Override // io.sentry.util.g
    public final int d(char c6, StringBuilder sb) {
        switch (this.f927M) {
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
                } else if (c6 >= '{' && c6 <= 127) {
                    sb.append((char) 2);
                    sb.append((char) (c6 - '`'));
                } else {
                    sb.append("\u0001\u001e");
                    return d((char) (c6 - 128), sb) + 2;
                }
                return 2;
            default:
                if (c6 != '\r') {
                    if (c6 != ' ') {
                        if (c6 != '*') {
                            if (c6 != '>') {
                                if (c6 >= '0' && c6 <= '9') {
                                    sb.append((char) (c6 - ','));
                                } else if (c6 >= 'A' && c6 <= 'Z') {
                                    sb.append((char) (c6 - '3'));
                                } else {
                                    AbstractC0384x0.b(c6);
                                    throw null;
                                }
                            } else {
                                sb.append((char) 2);
                            }
                        } else {
                            sb.append((char) 1);
                        }
                    } else {
                        sb.append((char) 3);
                    }
                } else {
                    sb.append((char) 0);
                }
                return 1;
        }
    }

    @Override // io.sentry.util.g
    public final int e() {
        switch (this.f927M) {
            case 0:
                return 2;
            default:
                return 3;
        }
    }

    @Override // io.sentry.util.g
    public void h(d dVar, StringBuilder sb) {
        switch (this.f927M) {
            case 1:
                StringBuilder sb2 = dVar.f909c;
                dVar.c(sb2.length());
                int length = dVar.f912f.f920b - sb2.length();
                dVar.f910d -= sb.length();
                String str = dVar.f907a;
                if ((str.length() - dVar.f913g) - dVar.f910d > 1 || length > 1 || (str.length() - dVar.f913g) - dVar.f910d != length) {
                    dVar.d((char) 254);
                }
                if (dVar.f911e < 0) {
                    dVar.f911e = 0;
                    return;
                }
                return;
            default:
                super.h(dVar, sb);
                return;
        }
    }

    @Override // io.sentry.util.g, E4.c
    public void l(d dVar) {
        switch (this.f927M) {
            case 1:
                StringBuilder sb = new StringBuilder();
                while (true) {
                    if (dVar.b()) {
                        char a6 = dVar.a();
                        dVar.f910d++;
                        d(a6, sb);
                        if (sb.length() % 3 == 0) {
                            io.sentry.util.g.p(dVar, sb);
                            if (AbstractC0384x0.f(dVar.f907a, dVar.f910d, 3) != 3) {
                                dVar.f911e = 0;
                            }
                        }
                    }
                }
                h(dVar, sb);
                return;
            default:
                super.l(dVar);
                return;
        }
    }
}
