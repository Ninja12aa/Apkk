package V5;

import java.util.EnumMap;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f7088a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f7089b;

    /* renamed from: c, reason: collision with root package name */
    public o[] f7090c;

    /* renamed from: d, reason: collision with root package name */
    public final a f7091d;

    /* renamed from: e, reason: collision with root package name */
    public EnumMap f7092e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(String str, byte[] bArr, o[] oVarArr, a aVar) {
        this(str, bArr, oVarArr, aVar, 0);
        System.currentTimeMillis();
    }

    public final void a(EnumMap enumMap) {
        if (enumMap != null) {
            EnumMap enumMap2 = this.f7092e;
            if (enumMap2 == null) {
                this.f7092e = enumMap;
            } else {
                enumMap2.putAll(enumMap);
            }
        }
    }

    public final void b(n nVar, Object obj) {
        if (this.f7092e == null) {
            this.f7092e = new EnumMap(n.class);
        }
        this.f7092e.put((EnumMap) nVar, (n) obj);
    }

    public final String toString() {
        return this.f7088a;
    }

    public m(String str, byte[] bArr, o[] oVarArr, a aVar, int i9) {
        this.f7088a = str;
        this.f7089b = bArr;
        this.f7090c = oVarArr;
        this.f7091d = aVar;
        this.f7092e = null;
    }
}
