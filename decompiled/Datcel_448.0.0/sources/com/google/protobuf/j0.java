package com.google.protobuf;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.crypto.tink.shaded.protobuf.C0588d;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.fork.ForkServer;

/* loaded from: classes.dex */
public abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final h0 f11368a = new h0();

    /* renamed from: b, reason: collision with root package name */
    public static final i0 f11369b = new i0();

    public static int a(byte[] bArr, int i9, C0588d c0588d) {
        int i10 = i(bArr, i9, c0588d);
        int i11 = c0588d.f10851a;
        if (i11 < 0) {
            throw F.b();
        }
        if (i11 > bArr.length - i10) {
            throw F.d();
        }
        if (i11 == 0) {
            c0588d.f10853c = AbstractC0626i.f11359b;
            return i10;
        }
        c0588d.f10853c = AbstractC0626i.w(bArr, i10, i11);
        return i10 + i11;
    }

    public static int b(byte[] bArr, int i9) {
        return ((bArr[i9 + 3] & ForkServer.ERROR) << 24) | (bArr[i9] & ForkServer.ERROR) | ((bArr[i9 + 1] & ForkServer.ERROR) << 8) | ((bArr[i9 + 2] & ForkServer.ERROR) << 16);
    }

    public static long c(byte[] bArr, int i9) {
        return ((bArr[i9 + 7] & 255) << 56) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16) | ((bArr[i9 + 3] & 255) << 24) | ((bArr[i9 + 4] & 255) << 32) | ((bArr[i9 + 5] & 255) << 40) | ((bArr[i9 + 6] & 255) << 48);
    }

    public static int d(InterfaceC0622e0 interfaceC0622e0, byte[] bArr, int i9, int i10, int i11, C0588d c0588d) {
        AbstractC0639w newInstance = interfaceC0622e0.newInstance();
        int r9 = r(newInstance, interfaceC0622e0, bArr, i9, i10, i11, c0588d);
        interfaceC0622e0.b(newInstance);
        c0588d.f10853c = newInstance;
        return r9;
    }

    public static int e(InterfaceC0622e0 interfaceC0622e0, int i9, byte[] bArr, int i10, int i11, C c3, C0588d c0588d) {
        AbstractC0639w newInstance = interfaceC0622e0.newInstance();
        InterfaceC0622e0 interfaceC0622e02 = interfaceC0622e0;
        byte[] bArr2 = bArr;
        int i12 = i11;
        C0588d c0588d2 = c0588d;
        int s5 = s(newInstance, interfaceC0622e02, bArr2, i10, i12, c0588d2);
        interfaceC0622e02.b(newInstance);
        c0588d2.f10853c = newInstance;
        c3.add(newInstance);
        while (s5 < i12) {
            C0588d c0588d3 = c0588d2;
            int i13 = i12;
            int i14 = i(bArr2, s5, c0588d3);
            if (i9 != c0588d3.f10851a) {
                break;
            }
            byte[] bArr3 = bArr2;
            InterfaceC0622e0 interfaceC0622e03 = interfaceC0622e02;
            AbstractC0639w newInstance2 = interfaceC0622e03.newInstance();
            s5 = s(newInstance2, interfaceC0622e03, bArr3, i14, i13, c0588d3);
            interfaceC0622e02 = interfaceC0622e03;
            bArr2 = bArr3;
            i12 = i13;
            c0588d2 = c0588d3;
            interfaceC0622e02.b(newInstance2);
            c0588d2.f10853c = newInstance2;
            c3.add(newInstance2);
        }
        return s5;
    }

    public static int f(int i9, byte[] bArr, int i10, int i11, m0 m0Var, C0588d c0588d) {
        if ((i9 >>> 3) == 0) {
            throw new F("Protocol message contained an invalid tag (zero).");
        }
        int i12 = i9 & 7;
        if (i12 == 0) {
            int k2 = k(bArr, i10, c0588d);
            m0Var.d(i9, Long.valueOf(c0588d.f10852b));
            return k2;
        }
        if (i12 == 1) {
            m0Var.d(i9, Long.valueOf(c(bArr, i10)));
            return i10 + 8;
        }
        if (i12 == 2) {
            int i13 = i(bArr, i10, c0588d);
            int i14 = c0588d.f10851a;
            if (i14 < 0) {
                throw F.b();
            }
            if (i14 > bArr.length - i13) {
                throw F.d();
            }
            if (i14 == 0) {
                m0Var.d(i9, AbstractC0626i.f11359b);
            } else {
                m0Var.d(i9, AbstractC0626i.w(bArr, i13, i14));
            }
            return i13 + i14;
        }
        if (i12 != 3) {
            if (i12 != 5) {
                throw new F("Protocol message contained an invalid tag (zero).");
            }
            m0Var.d(i9, Integer.valueOf(b(bArr, i10)));
            return i10 + 4;
        }
        m0 c3 = m0.c();
        int i15 = (i9 & (-8)) | 4;
        int i16 = 0;
        while (true) {
            if (i10 >= i11) {
                break;
            }
            int i17 = i(bArr, i10, c0588d);
            int i18 = c0588d.f10851a;
            if (i18 == i15) {
                i16 = i18;
                i10 = i17;
                break;
            }
            i10 = f(i18, bArr, i17, i11, c3, c0588d);
            i16 = i18;
        }
        if (i10 > i11 || i16 != i15) {
            throw F.c();
        }
        m0Var.d(i9, c3);
        return i10;
    }

    public static int h(int i9, byte[] bArr, int i10, C0588d c0588d) {
        int i11 = i9 & 127;
        int i12 = i10 + 1;
        byte b9 = bArr[i10];
        if (b9 >= 0) {
            c0588d.f10851a = i11 | (b9 << 7);
            return i12;
        }
        int i13 = i11 | ((b9 & Byte.MAX_VALUE) << 7);
        int i14 = i10 + 2;
        byte b10 = bArr[i12];
        if (b10 >= 0) {
            c0588d.f10851a = i13 | (b10 << 14);
            return i14;
        }
        int i15 = i13 | ((b10 & Byte.MAX_VALUE) << 14);
        int i16 = i10 + 3;
        byte b11 = bArr[i14];
        if (b11 >= 0) {
            c0588d.f10851a = i15 | (b11 << 21);
            return i16;
        }
        int i17 = i15 | ((b11 & Byte.MAX_VALUE) << 21);
        int i18 = i10 + 4;
        byte b12 = bArr[i16];
        if (b12 >= 0) {
            c0588d.f10851a = i17 | (b12 << 28);
            return i18;
        }
        int i19 = i17 | ((b12 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i20 = i18 + 1;
            if (bArr[i18] >= 0) {
                c0588d.f10851a = i19;
                return i20;
            }
            i18 = i20;
        }
    }

    public static int i(byte[] bArr, int i9, C0588d c0588d) {
        int i10 = i9 + 1;
        byte b9 = bArr[i9];
        if (b9 < 0) {
            return h(b9, bArr, i10, c0588d);
        }
        c0588d.f10851a = b9;
        return i10;
    }

    public static int j(int i9, byte[] bArr, int i10, int i11, C c3, C0588d c0588d) {
        C0640x c0640x = (C0640x) c3;
        int i12 = i(bArr, i10, c0588d);
        c0640x.k(c0588d.f10851a);
        while (i12 < i11) {
            int i13 = i(bArr, i12, c0588d);
            if (i9 != c0588d.f10851a) {
                break;
            }
            i12 = i(bArr, i13, c0588d);
            c0640x.k(c0588d.f10851a);
        }
        return i12;
    }

    public static int k(byte[] bArr, int i9, C0588d c0588d) {
        int i10 = i9 + 1;
        long j9 = bArr[i9];
        if (j9 >= 0) {
            c0588d.f10852b = j9;
            return i10;
        }
        int i11 = i9 + 2;
        byte b9 = bArr[i10];
        long j10 = (j9 & 127) | ((b9 & Byte.MAX_VALUE) << 7);
        int i12 = 7;
        while (b9 < 0) {
            int i13 = i11 + 1;
            i12 += 7;
            j10 |= (r10 & Byte.MAX_VALUE) << i12;
            b9 = bArr[i11];
            i11 = i13;
        }
        c0588d.f10852b = j10;
        return i11;
    }

    public static int l(int i9) {
        return (-(i9 & 1)) ^ (i9 >>> 1);
    }

    public static long m(long j9) {
        return (-(j9 & 1)) ^ (j9 >>> 1);
    }

    public static String o(AbstractC0626i abstractC0626i) {
        StringBuilder sb = new StringBuilder(abstractC0626i.size());
        for (int i9 = 0; i9 < abstractC0626i.size(); i9++) {
            byte i10 = abstractC0626i.i(i9);
            if (i10 == 34) {
                sb.append("\\\"");
            } else if (i10 == 39) {
                sb.append("\\'");
            } else if (i10 != 92) {
                switch (i10) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (i10 < 32 || i10 > 126) {
                            sb.append('\\');
                            sb.append((char) (((i10 >>> 6) & 3) + 48));
                            sb.append((char) (((i10 >>> 3) & 7) + 48));
                            sb.append((char) ((i10 & 7) + 48));
                            break;
                        } else {
                            sb.append((char) i10);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static boolean p(byte b9) {
        return b9 > -65;
    }

    public static int r(Object obj, InterfaceC0622e0 interfaceC0622e0, byte[] bArr, int i9, int i10, int i11, C0588d c0588d) {
        int z8 = ((W) interfaceC0622e0).z(obj, bArr, i9, i10, i11, c0588d);
        c0588d.f10853c = obj;
        return z8;
    }

    public static int s(Object obj, InterfaceC0622e0 interfaceC0622e0, byte[] bArr, int i9, int i10, C0588d c0588d) {
        int i11 = i9 + 1;
        int i12 = bArr[i9];
        if (i12 < 0) {
            i11 = h(i12, bArr, i11, c0588d);
            i12 = c0588d.f10851a;
        }
        int i13 = i11;
        if (i12 < 0 || i12 > i10 - i13) {
            throw F.d();
        }
        int i14 = i13 + i12;
        interfaceC0622e0.g(obj, bArr, i13, i14, c0588d);
        c0588d.f10853c = obj;
        return i14;
    }

    public static int u(int i9, byte[] bArr, int i10, int i11, C0588d c0588d) {
        if ((i9 >>> 3) == 0) {
            throw new F("Protocol message contained an invalid tag (zero).");
        }
        int i12 = i9 & 7;
        if (i12 == 0) {
            return k(bArr, i10, c0588d);
        }
        if (i12 == 1) {
            return i10 + 8;
        }
        if (i12 == 2) {
            return i(bArr, i10, c0588d) + c0588d.f10851a;
        }
        if (i12 != 3) {
            if (i12 == 5) {
                return i10 + 4;
            }
            throw new F("Protocol message contained an invalid tag (zero).");
        }
        int i13 = (i9 & (-8)) | 4;
        int i14 = 0;
        while (i10 < i11) {
            i10 = i(bArr, i10, c0588d);
            i14 = c0588d.f10851a;
            if (i14 == i13) {
                break;
            }
            i10 = u(i14, bArr, i10, i11, c0588d);
        }
        if (i10 > i11 || i14 != i13) {
            throw F.c();
        }
        return i10;
    }

    public abstract String g(byte[] bArr, int i9, int i10);

    public abstract int n(String str, byte[] bArr, int i9, int i10);

    public boolean q(byte[] bArr, int i9, int i10) {
        return t(bArr, i9, i10) == 0;
    }

    public abstract int t(byte[] bArr, int i9, int i10);
}
