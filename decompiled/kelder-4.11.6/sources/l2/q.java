package l2;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class q extends AbstractC1517C {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f10673a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f10674b;

    public q(byte[] bArr, byte[] bArr2) {
        this.f10673a = bArr;
        this.f10674b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1517C) {
            AbstractC1517C abstractC1517C = (AbstractC1517C) obj;
            boolean z2 = abstractC1517C instanceof q;
            if (Arrays.equals(this.f10673a, z2 ? ((q) abstractC1517C).f10673a : ((q) abstractC1517C).f10673a)) {
                if (Arrays.equals(this.f10674b, z2 ? ((q) abstractC1517C).f10674b : ((q) abstractC1517C).f10674b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.f10673a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f10674b);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f10673a) + ", encryptedBlob=" + Arrays.toString(this.f10674b) + "}";
    }
}
