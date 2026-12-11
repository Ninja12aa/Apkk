package r5;

import G4.i;
import S3.e;
import g3.C1419z;
import kotlin.jvm.internal.l;
import n.C1610n;
import s5.h;
import s5.k;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f11703d = new b();

    /* renamed from: a, reason: collision with root package name */
    public final e f11704a = new e();

    /* renamed from: b, reason: collision with root package name */
    public final C1419z f11705b = t5.a.f11842a;

    /* renamed from: c, reason: collision with root package name */
    public final O1.b f11706c = new O1.b(1);

    public final Object a(m5.a deserializer, String str) {
        byte b2;
        String str2;
        l.f(deserializer, "deserializer");
        this.f11704a.getClass();
        b0.a aVar = new b0.a(str);
        Object h6 = new C1610n(this, k.f11765U, aVar, deserializer.getDescriptor()).h(deserializer);
        int i5 = aVar.f6310T;
        while (true) {
            b2 = 10;
            str2 = (String) aVar.f6314X;
            if (i5 != -1 && i5 < str2.length()) {
                int i6 = i5 + 1;
                char charAt = str2.charAt(i5);
                if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                    aVar.f6310T = i6;
                    b2 = h.b(charAt);
                    break;
                }
                i5 = i6;
            } else {
                break;
            }
        }
        aVar.f6310T = str2.length();
        if (b2 == 10) {
            return h6;
        }
        b0.a.k(aVar, "Expected EOF after parsing, but had " + str.charAt(aVar.f6310T - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(m5.a serializer, Object obj) {
        char[] cArr;
        l.f(serializer, "serializer");
        c4.a aVar = new c4.a((char) 0, 5);
        s5.b bVar = s5.b.f11754c;
        synchronized (bVar) {
            i iVar = (i) bVar.f5757b;
            cArr = null;
            char[] cArr2 = (char[]) (iVar.isEmpty() ? null : iVar.removeLast());
            if (cArr2 != null) {
                bVar.f5756a -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        aVar.f6551U = cArr;
        try {
            h.c(this, aVar, serializer, obj);
            return aVar.toString();
        } finally {
            aVar.e();
        }
    }
}
