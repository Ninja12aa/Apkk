package A0;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import v0.C1342E;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class f extends AbstractC0004c {

    /* renamed from: e, reason: collision with root package name */
    public k f28e;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f29f;

    /* renamed from: t, reason: collision with root package name */
    public int f30t;

    /* renamed from: u, reason: collision with root package name */
    public int f31u;

    @Override // A0.h
    public final void close() {
        if (this.f29f != null) {
            this.f29f = null;
            c();
        }
        this.f28e = null;
    }

    @Override // v0.InterfaceC1365h
    public final int read(byte[] bArr, int i9, int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = this.f31u;
        if (i11 == 0) {
            return -1;
        }
        int min = Math.min(i10, i11);
        byte[] bArr2 = this.f29f;
        String str = AbstractC1527v.f17731a;
        System.arraycopy(bArr2, this.f30t, bArr, i9, min);
        this.f30t += min;
        this.f31u -= min;
        b(min);
        return min;
    }

    @Override // A0.h
    public final Uri s() {
        k kVar = this.f28e;
        if (kVar != null) {
            return kVar.f40a;
        }
        return null;
    }

    @Override // A0.h
    public final long z(k kVar) {
        e();
        this.f28e = kVar;
        Uri normalizeScheme = kVar.f40a.normalizeScheme();
        String scheme = normalizeScheme.getScheme();
        AbstractC1506a.b("Unsupported scheme: " + scheme, "data".equals(scheme));
        String schemeSpecificPart = normalizeScheme.getSchemeSpecificPart();
        String str = AbstractC1527v.f17731a;
        String[] split = schemeSpecificPart.split(",", -1);
        if (split.length != 2) {
            throw new C1342E("Unexpected URI format: " + normalizeScheme, null, true, 0);
        }
        String str2 = split[1];
        if (split[0].contains(";base64")) {
            try {
                this.f29f = Base64.decode(str2, 0);
            } catch (IllegalArgumentException e9) {
                throw new C1342E(U4.e.h("Error while parsing Base64 encoded string: ", str2), e9, true, 0);
            }
        } else {
            this.f29f = URLDecoder.decode(str2, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
        }
        byte[] bArr = this.f29f;
        long length = bArr.length;
        long j9 = kVar.f44e;
        if (j9 > length) {
            this.f29f = null;
            throw new i(2008);
        }
        int i9 = (int) j9;
        this.f30t = i9;
        int length2 = bArr.length - i9;
        this.f31u = length2;
        long j10 = kVar.f45f;
        if (j10 != -1) {
            this.f31u = (int) Math.min(length2, j10);
        }
        h(kVar);
        return j10 != -1 ? j10 : this.f31u;
    }
}
