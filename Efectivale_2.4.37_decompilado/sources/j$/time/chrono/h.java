package j$.time.chrono;

import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class h implements Serializable {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f12150e = 0;
    private static final long serialVersionUID = 57387258289L;

    /* renamed from: a, reason: collision with root package name */
    public final m f12151a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12152b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12153c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12154d;

    static {
        Object[] objArr = {j$.time.temporal.b.YEARS, j$.time.temporal.b.MONTHS, j$.time.temporal.b.DAYS};
        ArrayList arrayList = new ArrayList(3);
        for (int i6 = 0; i6 < 3; i6++) {
            arrayList.add(Objects.requireNonNull(objArr[i6]));
        }
        Collections.unmodifiableList(arrayList);
    }

    public h(m mVar, int i6, int i7, int i8) {
        Objects.requireNonNull(mVar, "chrono");
        this.f12151a = mVar;
        this.f12152b = i6;
        this.f12153c = i7;
        this.f12154d = i8;
    }

    public final String toString() {
        if (this.f12152b == 0 && this.f12153c == 0 && this.f12154d == 0) {
            return this.f12151a.toString() + " P0D";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12151a.toString());
        sb.append(" P");
        int i6 = this.f12152b;
        if (i6 != 0) {
            sb.append(i6);
            sb.append('Y');
        }
        int i7 = this.f12153c;
        if (i7 != 0) {
            sb.append(i7);
            sb.append('M');
        }
        int i8 = this.f12154d;
        if (i8 != 0) {
            sb.append(i8);
            sb.append('D');
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f12152b == hVar.f12152b && this.f12153c == hVar.f12153c && this.f12154d == hVar.f12154d && this.f12151a.equals(hVar.f12151a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Integer.rotateLeft(this.f12154d, 16) + (Integer.rotateLeft(this.f12153c, 8) + this.f12152b)) ^ this.f12151a.hashCode();
    }

    public Object writeReplace() {
        return new f0((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }
}
