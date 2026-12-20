package qb;

import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    int f33090a;

    /* renamed from: b, reason: collision with root package name */
    int f33091b;

    /* renamed from: c, reason: collision with root package name */
    int f33092c;

    /* renamed from: d, reason: collision with root package name */
    int f33093d;

    /* renamed from: e, reason: collision with root package name */
    byte[] f33094e;

    public e(int i10) {
        this.f33090a = i10;
        if (i10 < 0) {
            throw new RuntimeException("ImplementationMessages.VAL_CMSI");
        }
        if (i10 > 64) {
            int i11 = i10 / 8;
            this.f33091b = i11;
            if (i10 % 8 != 0) {
                this.f33091b = i11 + 1;
            }
            this.f33094e = new byte[this.f33091b];
        }
        g();
    }

    public final boolean a(int i10) {
        int i11 = this.f33090a;
        if (i10 >= i11) {
            throw new RuntimeException("ImplementationMessages.VAL_CMSI");
        }
        if (i11 >= 65) {
            return (this.f33094e[i10 >> 3] & ((byte) (1 << (i10 % 8)))) != 0;
        }
        int i12 = 1 << (i10 % 32);
        return i10 < 32 ? (this.f33092c & i12) != 0 : (this.f33093d & i12) != 0;
    }

    public final boolean b() {
        if (this.f33090a < 65) {
            return this.f33092c == 0 && this.f33093d == 0;
        }
        for (int i10 = this.f33091b - 1; i10 >= 0; i10--) {
            if (this.f33094e[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    final boolean c(e eVar) {
        int i10 = this.f33090a;
        if (i10 != eVar.f33090a) {
            return false;
        }
        if (i10 < 65) {
            return this.f33092c == eVar.f33092c && this.f33093d == eVar.f33093d;
        }
        for (int i11 = this.f33091b - 1; i11 >= 0; i11--) {
            if (this.f33094e[i11] != eVar.f33094e[i11]) {
                return false;
            }
        }
        return true;
    }

    public final void d(int i10) {
        int i11 = this.f33090a;
        if (i10 >= i11) {
            throw new RuntimeException("ImplementationMessages.VAL_CMSI");
        }
        if (i11 < 65) {
            int i12 = 1 << (i10 % 32);
            if (i10 < 32) {
                this.f33092c = (this.f33092c & (~i12)) | i12;
                return;
            } else {
                this.f33093d = (this.f33093d & (~i12)) | i12;
                return;
            }
        }
        byte b10 = (byte) (1 << (i10 % 8));
        int i13 = i10 >> 3;
        byte[] bArr = this.f33094e;
        byte b11 = (byte) (bArr[i13] & (~b10));
        bArr[i13] = b11;
        bArr[i13] = (byte) (b10 | b11);
    }

    public final void e(e eVar) {
        int i10 = this.f33090a;
        if (i10 != eVar.f33090a) {
            throw new RuntimeException("ImplementationMessages.VAL_CMSI");
        }
        if (i10 < 65) {
            this.f33092c = eVar.f33092c;
            this.f33093d = eVar.f33093d;
        } else {
            for (int i11 = this.f33091b - 1; i11 >= 0; i11--) {
                this.f33094e[i11] = eVar.f33094e[i11];
            }
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return c((e) obj);
        }
        return false;
    }

    public final void f(e eVar) {
        if (this.f33090a < 65) {
            this.f33092c |= eVar.f33092c;
            this.f33093d = eVar.f33093d | this.f33093d;
        } else {
            for (int i10 = this.f33091b - 1; i10 >= 0; i10--) {
                byte[] bArr = this.f33094e;
                bArr[i10] = (byte) (bArr[i10] | eVar.f33094e[i10]);
            }
        }
    }

    public final void g() {
        if (this.f33090a < 65) {
            this.f33092c = 0;
            this.f33093d = 0;
        } else {
            for (int i10 = this.f33091b - 1; i10 >= 0; i10--) {
                this.f33094e[i10] = 0;
            }
        }
    }

    public int hashCode() {
        if (this.f33090a < 65) {
            return this.f33092c + (this.f33093d * 31);
        }
        int i10 = 0;
        for (int i11 = this.f33091b - 1; i11 >= 0; i11--) {
            i10 = (i10 * 31) + this.f33094e[i11];
        }
        return i10;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append('{');
            for (int i10 = 0; i10 < this.f33090a; i10++) {
                if (a(i10)) {
                    stringBuffer.append(PolyshapeWriter.KEY_SEPERATOR);
                    stringBuffer.append(i10);
                }
            }
            stringBuffer.append(" }");
        } catch (RuntimeException unused) {
        }
        return stringBuffer.toString();
    }
}
