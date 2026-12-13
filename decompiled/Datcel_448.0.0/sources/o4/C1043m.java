package o4;

import B2.v;

/* renamed from: o4.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1043m {

    /* renamed from: a, reason: collision with root package name */
    public final int f14657a;

    public C1043m(int i9) {
        this.f14657a = i9;
    }

    public static C1043m a(int i9) {
        byte b9 = (byte) (((byte) 1) | 2);
        if (b9 == 3) {
            return new C1043m(i9);
        }
        StringBuilder sb = new StringBuilder();
        if ((b9 & 1) == 0) {
            sb.append(" appUpdateType");
        }
        if ((b9 & 2) == 0) {
            sb.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1043m) {
            return this.f14657a == ((C1043m) obj).f14657a;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f14657a ^ 1000003) * 1000003) ^ 1237;
    }

    public final String toString() {
        return v.m(new StringBuilder("AppUpdateOptions{appUpdateType="), this.f14657a, ", allowAssetPackDeletion=false}");
    }
}
