package J4;

import N4.C0165a;
import N4.C0166b;
import N4.C0167c;
import N4.C0168d;
import N4.C0169e;
import N4.C0170f;
import com.google.crypto.tink.shaded.protobuf.AbstractC0585a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.C0592h;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class b extends com.google.crypto.tink.internal.g {
    @Override // com.google.crypto.tink.internal.g
    public final AbstractC0585a a(AbstractC0585a abstractC0585a) {
        C0168d c0168d = (C0168d) abstractC0585a;
        C0165a C8 = C0166b.C();
        C8.e();
        C0166b.w((C0166b) C8.f10919b);
        byte[] a2 = O4.n.a(c0168d.y());
        C0592h w9 = AbstractC0593i.w(a2, 0, a2.length);
        C8.e();
        C0166b.x((C0166b) C8.f10919b, w9);
        C0170f z8 = c0168d.z();
        C8.e();
        C0166b.y((C0166b) C8.f10919b, z8);
        return (C0166b) C8.b();
    }

    @Override // com.google.crypto.tink.internal.g
    public final Map e() {
        HashMap hashMap = new HashMap();
        C0167c A8 = C0168d.A();
        A8.e();
        C0168d.w((C0168d) A8.f10919b);
        C0169e z8 = C0170f.z();
        z8.e();
        C0170f.w((C0170f) z8.f10919b);
        C0170f c0170f = (C0170f) z8.b();
        A8.e();
        C0168d.x((C0168d) A8.f10919b, c0170f);
        hashMap.put("AES_CMAC", new com.google.crypto.tink.internal.f((C0168d) A8.b(), 1));
        C0167c A9 = C0168d.A();
        A9.e();
        C0168d.w((C0168d) A9.f10919b);
        C0169e z9 = C0170f.z();
        z9.e();
        C0170f.w((C0170f) z9.f10919b);
        C0170f c0170f2 = (C0170f) z9.b();
        A9.e();
        C0168d.x((C0168d) A9.f10919b, c0170f2);
        hashMap.put("AES256_CMAC", new com.google.crypto.tink.internal.f((C0168d) A9.b(), 1));
        C0167c A10 = C0168d.A();
        A10.e();
        C0168d.w((C0168d) A10.f10919b);
        C0169e z10 = C0170f.z();
        z10.e();
        C0170f.w((C0170f) z10.f10919b);
        C0170f c0170f3 = (C0170f) z10.b();
        A10.e();
        C0168d.x((C0168d) A10.f10919b, c0170f3);
        hashMap.put("AES256_CMAC_RAW", new com.google.crypto.tink.internal.f((C0168d) A10.b(), 3));
        return Collections.unmodifiableMap(hashMap);
    }

    @Override // com.google.crypto.tink.internal.g
    public final AbstractC0585a g(AbstractC0593i abstractC0593i) {
        return C0168d.B(abstractC0593i, C0600p.a());
    }

    @Override // com.google.crypto.tink.internal.g
    public final void k(AbstractC0585a abstractC0585a) {
        C0168d c0168d = (C0168d) abstractC0585a;
        c.i(c0168d.z());
        if (c0168d.y() != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }
}
