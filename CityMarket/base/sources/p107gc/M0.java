package p107gc;

import java.security.BasicPermission;
import java.security.Permission;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes3.dex */
public class M0 extends BasicPermission {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27869b;

    public M0(String str, String str2) {
        super(str, str2);
        this.f27868a = str2;
        StringTokenizer stringTokenizer = new StringTokenizer(L.b(str2), " ,");
        int i10 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.equals("threadlocalecimplicitlyca")) {
                i10 |= 1;
            } else if (strNextToken.equals("ecimplicitlyca")) {
                i10 |= 2;
            } else if (strNextToken.equals("threadlocaldhdefaultparams")) {
                i10 |= 4;
            } else if (strNextToken.equals("dhdefaultparams")) {
                i10 |= 8;
            } else if (strNextToken.equals("acceptableeccurves")) {
                i10 |= 16;
            } else if (strNextToken.equals("additionalecparameters")) {
                i10 |= 32;
            } else if (strNextToken.equals("all")) {
                i10 = 63;
            }
        }
        if (i10 == 0) {
            throw new IllegalArgumentException("unknown permissions passed to mask");
        }
        this.f27869b = i10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof M0)) {
            return false;
        }
        M0 m1 = (M0) obj;
        return this.f27869b == m1.f27869b && getName().equals(m1.getName());
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public final String getActions() {
        return this.f27868a;
    }

    public final int hashCode() {
        return getName().hashCode() + this.f27869b;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public final boolean implies(Permission permission) {
        if (!(permission instanceof M0) || !getName().equals(permission.getName())) {
            return false;
        }
        int i10 = ((M0) permission).f27869b;
        return (this.f27869b & i10) == i10;
    }
}
