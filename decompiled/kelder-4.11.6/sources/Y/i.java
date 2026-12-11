package Y;

import B.AbstractC0020i;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: e, reason: collision with root package name */
    public static final List f4090e = Collections.unmodifiableList(Arrays.asList(48000, 44100, 22050, 11025, 8000, 4800));

    /* renamed from: a, reason: collision with root package name */
    public final int f4091a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4092b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4093c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4094d;

    public i(int i5, int i6, int i7, int i8) {
        this.f4091a = i5;
        this.f4092b = i6;
        this.f4093c = i7;
        this.f4094d = i8;
    }

    public final int a() {
        int i5 = this.f4093c;
        v0.e.b(i5 > 0, "Invalid channel count: " + i5);
        int i6 = this.f4094d;
        if (i6 == 2) {
            return i5 * 2;
        }
        if (i6 == 3) {
            return i5;
        }
        if (i6 != 4) {
            if (i6 == 21) {
                return i5 * 3;
            }
            if (i6 != 22) {
                throw new IllegalArgumentException(android.support.v4.media.session.a.l(i6, "Invalid audio encoding: "));
            }
        }
        return i5 * 4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f4091a == iVar.f4091a && this.f4092b == iVar.f4092b && this.f4093c == iVar.f4093c && this.f4094d == iVar.f4094d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f4091a ^ 1000003) * 1000003) ^ this.f4092b) * 1000003) ^ this.f4093c) * 1000003) ^ this.f4094d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioSettings{audioSource=");
        sb.append(this.f4091a);
        sb.append(", sampleRate=");
        sb.append(this.f4092b);
        sb.append(", channelCount=");
        sb.append(this.f4093c);
        sb.append(", audioFormat=");
        return AbstractC0020i.k(sb, this.f4094d, "}");
    }
}
