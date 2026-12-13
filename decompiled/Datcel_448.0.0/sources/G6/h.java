package G6;

import com.google.crypto.tink.shaded.protobuf.C0588d;
import com.google.protobuf.A;
import com.google.protobuf.AbstractC0615b;
import com.google.protobuf.AbstractC0637u;
import com.google.protobuf.AbstractC0639w;
import com.google.protobuf.B;
import com.google.protobuf.C0618c0;
import com.google.protobuf.C0620d0;
import com.google.protobuf.C0631n;
import com.google.protobuf.C0638v;
import com.google.protobuf.C0640x;
import com.google.protobuf.F;
import com.google.protobuf.InterfaceC0614a0;
import com.google.protobuf.InterfaceC0622e0;
import com.google.protobuf.InterfaceC0642z;
import com.google.protobuf.Q;
import com.google.protobuf.l0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.RandomAccess;
import z5.C1563d;

/* loaded from: classes.dex */
public final class h extends AbstractC0639w {
    public static final int ANDROID_FIELD_NUMBER = 4;
    public static final int AUTOENABLEFLASH_FIELD_NUMBER = 5;
    private static final h DEFAULT_INSTANCE;
    private static volatile InterfaceC0614a0 PARSER = null;
    public static final int RESTRICTFORMAT_FIELD_NUMBER = 2;
    public static final int STRINGS_FIELD_NUMBER = 1;
    public static final int USECAMERA_FIELD_NUMBER = 3;
    private static final A restrictFormat_converter_ = new C1563d(4);
    private d android_;
    private boolean autoEnableFlash_;
    private int bitField0_;
    private int restrictFormatMemoizedSerializedSize;
    private int useCamera_;
    private Q strings_ = Q.f11313b;
    private InterfaceC0642z restrictFormat_ = C0640x.f11409d;

    static {
        h hVar = new h();
        DEFAULT_INSTANCE = hVar;
        AbstractC0639w.k(h.class, hVar);
    }

    public static Q m(h hVar) {
        Q q4 = hVar.strings_;
        if (!q4.f11314a) {
            hVar.strings_ = q4.c();
        }
        return hVar.strings_;
    }

    public static void n(h hVar, ArrayList arrayList) {
        RandomAccess randomAccess = hVar.restrictFormat_;
        if (!((AbstractC0615b) randomAccess).f11335a) {
            C0640x c0640x = (C0640x) randomAccess;
            int i9 = c0640x.f11411c;
            int i10 = i9 == 0 ? 10 : i9 * 2;
            if (i10 < i9) {
                throw new IllegalArgumentException();
            }
            hVar.restrictFormat_ = new C0640x(Arrays.copyOf(c0640x.f11410b, i10), c0640x.f11411c, true);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C0640x) hVar.restrictFormat_).k(((e) it.next()).a());
        }
    }

    public static void o(h hVar) {
        hVar.useCamera_ = -1;
    }

    public static void p(h hVar, d dVar) {
        hVar.getClass();
        hVar.android_ = dVar;
        hVar.bitField0_ |= 1;
    }

    public static f v() {
        return (f) ((AbstractC0637u) DEFAULT_INSTANCE.d(5));
    }

    public static h w(byte[] bArr) {
        h hVar = DEFAULT_INSTANCE;
        int length = bArr.length;
        C0631n a2 = C0631n.a();
        AbstractC0639w j9 = hVar.j();
        try {
            C0618c0 c0618c0 = C0618c0.f11338c;
            c0618c0.getClass();
            InterfaceC0622e0 a4 = c0618c0.a(j9.getClass());
            C0588d c0588d = new C0588d();
            a2.getClass();
            a4.g(j9, bArr, 0, length, c0588d);
            a4.b(j9);
            if (AbstractC0639w.g(j9, true)) {
                return (h) j9;
            }
            throw new F(new l0().getMessage());
        } catch (F e9) {
            throw e9;
        } catch (l0 e10) {
            throw new F(e10.getMessage());
        } catch (IOException e11) {
            if (e11.getCause() instanceof F) {
                throw ((F) e11.getCause());
            }
            throw new F(e11.getMessage(), e11);
        } catch (IndexOutOfBoundsException unused) {
            throw F.d();
        }
    }

    @Override // com.google.protobuf.AbstractC0639w
    public final Object d(int i9) {
        InterfaceC0614a0 interfaceC0614a0;
        switch (B.j.d(i9)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0620d0(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0001\u0000\u00012\u0002,\u0003\u0004\u0004ဉ\u0000\u0005\u0007", new Object[]{"bitField0_", "strings_", g.f2466a, "restrictFormat_", "useCamera_", "android_", "autoEnableFlash_"});
            case 3:
                return new h();
            case 4:
                return new f(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0614a0 interfaceC0614a02 = PARSER;
                if (interfaceC0614a02 != null) {
                    return interfaceC0614a02;
                }
                synchronized (h.class) {
                    try {
                        interfaceC0614a0 = PARSER;
                        if (interfaceC0614a0 == null) {
                            interfaceC0614a0 = new C0638v();
                            PARSER = interfaceC0614a0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return interfaceC0614a0;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final d q() {
        d dVar = this.android_;
        return dVar == null ? d.q() : dVar;
    }

    public final boolean r() {
        return this.autoEnableFlash_;
    }

    public final B s() {
        return new B(this.restrictFormat_, restrictFormat_converter_);
    }

    public final Map t() {
        return Collections.unmodifiableMap(this.strings_);
    }

    public final int u() {
        return this.useCamera_;
    }
}
