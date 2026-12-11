package w0;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Objects;

/* renamed from: w0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1821f {

    /* renamed from: a, reason: collision with root package name */
    public final C1820e f12344a;

    static {
        new C1821f(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, 0, 0);
    }

    public C1821f(String str, int i5, int i6) {
        this.f12344a = new C1820e(str, i5, i6);
    }

    public static C1821f a(int i5, int i6, boolean z2, int i7, int i8, int i9, int i10) {
        String sb;
        if (z2) {
            int i11 = i5 / 2;
            int i12 = i6 / 2;
            sb = "M0," + i12 + " A" + i11 + "," + i12 + " 0 1,1 " + i5 + "," + i12 + " A" + i11 + "," + i12 + " 0 1,1 0," + i12 + " Z";
        } else {
            StringBuilder sb2 = new StringBuilder("M ");
            int min = Math.min(i5 / 2, i6 / 2);
            int min2 = Math.min(min, i7);
            int min3 = Math.min(min, i8);
            int min4 = Math.min(min, i9);
            int min5 = Math.min(min, i10);
            sb2.append(min2);
            sb2.append(",0 L ");
            sb2.append(i5 - min3);
            sb2.append(",0");
            if (min3 > 0) {
                sb2.append(" A ");
                sb2.append(min3);
                sb2.append(",");
                sb2.append(min3);
                sb2.append(" 0 0,1 ");
                sb2.append(i5);
                sb2.append(",");
                sb2.append(min3);
            }
            sb2.append(" L ");
            sb2.append(i5);
            sb2.append(",");
            sb2.append(i6 - min4);
            if (min4 > 0) {
                sb2.append(" A ");
                sb2.append(min4);
                sb2.append(",");
                sb2.append(min4);
                sb2.append(" 0 0,1 ");
                sb2.append(i5 - min4);
                sb2.append(",");
                sb2.append(i6);
            }
            sb2.append(" L ");
            sb2.append(min5);
            sb2.append(",");
            sb2.append(i6);
            if (min5 > 0) {
                sb2.append(" A ");
                sb2.append(min5);
                sb2.append(",");
                sb2.append(min5);
                sb2.append(" 0 0,1 0,");
                sb2.append(i6 - min5);
            }
            if (min2 > 0) {
                sb2.append(" L 0,");
                sb2.append(min2);
                sb2.append(" A ");
                sb2.append(min2);
                sb2.append(",");
                sb2.append(min2);
                sb2.append(" 0 0,1 ");
                sb2.append(min2);
                sb2.append(",0");
            }
            sb2.append(" Z");
            sb = sb2.toString();
        }
        return new C1821f(sb, i5, i6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1821f) {
            return Objects.equals(this.f12344a, ((C1821f) obj).f12344a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f12344a);
    }

    public final String toString() {
        return this.f12344a.toString();
    }
}
