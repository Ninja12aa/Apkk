package v0;

import java.util.Arrays;
import java.util.List;
import org.apache.tika.utils.StringUtils;
import y0.AbstractC1527v;

/* renamed from: v0.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1340C {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1339B[] f16755a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16756b;

    public C1340C(InterfaceC1339B... interfaceC1339BArr) {
        this(-9223372036854775807L, interfaceC1339BArr);
    }

    public final C1340C a(InterfaceC1339B... interfaceC1339BArr) {
        if (interfaceC1339BArr.length == 0) {
            return this;
        }
        String str = AbstractC1527v.f17731a;
        InterfaceC1339B[] interfaceC1339BArr2 = this.f16755a;
        Object[] copyOf = Arrays.copyOf(interfaceC1339BArr2, interfaceC1339BArr2.length + interfaceC1339BArr.length);
        System.arraycopy(interfaceC1339BArr, 0, copyOf, interfaceC1339BArr2.length, interfaceC1339BArr.length);
        return new C1340C(this.f16756b, (InterfaceC1339B[]) copyOf);
    }

    public final C1340C b(C1340C c1340c) {
        return c1340c == null ? this : a(c1340c.f16755a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1340C.class == obj.getClass()) {
            C1340C c1340c = (C1340C) obj;
            if (Arrays.equals(this.f16755a, c1340c.f16755a) && this.f16756b == c1340c.f16756b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return E2.e.q(this.f16756b) + (Arrays.hashCode(this.f16755a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.f16755a));
        long j9 = this.f16756b;
        if (j9 == -9223372036854775807L) {
            str = StringUtils.EMPTY;
        } else {
            str = ", presentationTimeUs=" + j9;
        }
        sb.append(str);
        return sb.toString();
    }

    public C1340C(long j9, InterfaceC1339B... interfaceC1339BArr) {
        this.f16756b = j9;
        this.f16755a = interfaceC1339BArr;
    }

    public C1340C(List list) {
        this((InterfaceC1339B[]) list.toArray(new InterfaceC1339B[0]));
    }
}
