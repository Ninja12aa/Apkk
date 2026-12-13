package p5;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;

/* loaded from: classes.dex */
public final class b implements a {

    /* renamed from: b, reason: collision with root package name */
    public static final E4.b f14945b = new E4.b(9);

    /* renamed from: a, reason: collision with root package name */
    public StringBuilder f14946a;

    static {
        new E4.b(10);
    }

    @Override // p5.a
    public final boolean a(byte[] bArr) {
        String str;
        try {
            str = ((CharsetDecoder) f14945b.get()).decode(ByteBuffer.wrap(bArr)).toString();
        } catch (CharacterCodingException unused) {
            str = null;
        }
        if (str == null) {
            return false;
        }
        this.f14946a.append(str);
        return true;
    }

    @Override // p5.a
    public final e b() {
        String sb = this.f14946a.toString();
        e eVar = new e();
        eVar.f14960a = sb;
        return eVar;
    }
}
