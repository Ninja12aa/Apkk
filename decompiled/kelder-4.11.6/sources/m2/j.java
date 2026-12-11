package m2;

import android.util.Base64;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.J1;
import j2.EnumC1468d;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f10895a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f10896b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC1468d f10897c;

    public j(String str, byte[] bArr, EnumC1468d enumC1468d) {
        this.f10895a = str;
        this.f10896b = bArr;
        this.f10897c = enumC1468d;
    }

    public static J1 a() {
        J1 j12 = new J1(3);
        j12.f9190U = EnumC1468d.f10266S;
        return j12;
    }

    public final j b(EnumC1468d enumC1468d) {
        J1 a3 = a();
        a3.k(this.f10895a);
        if (enumC1468d == null) {
            throw new NullPointerException("Null priority");
        }
        a3.f9190U = enumC1468d;
        a3.f9191V = this.f10896b;
        return a3.c();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f10895a.equals(jVar.f10895a) && Arrays.equals(this.f10896b, jVar.f10896b) && this.f10897c.equals(jVar.f10897c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f10895a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f10896b)) * 1000003) ^ this.f10897c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.f10896b;
        return "TransportContext(" + this.f10895a + ", " + this.f10897c + ", " + (bArr == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : Base64.encodeToString(bArr, 2)) + ")";
    }
}
