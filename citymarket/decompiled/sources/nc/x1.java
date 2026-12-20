package nc;

import java.io.IOException;
import java.util.Enumeration;

/* loaded from: classes3.dex */
class x1 implements Enumeration {

    /* renamed from: a, reason: collision with root package name */
    private j f32044a;

    /* renamed from: b, reason: collision with root package name */
    private Object f32045b = a();

    public x1(byte[] bArr) {
        this.f32044a = new j(bArr, true);
    }

    private Object a() {
        try {
            return this.f32044a.h();
        } catch (IOException e10) {
            throw new r("malformed DER construction: " + e10, e10);
        }
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f32045b != null;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Object obj = this.f32045b;
        this.f32045b = a();
        return obj;
    }
}
