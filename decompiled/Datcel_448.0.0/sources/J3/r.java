package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class r implements Parcelable {
    public static final Parcelable.Creator<r> CREATOR = new Y(5);

    /* renamed from: a, reason: collision with root package name */
    public final Enum f3754a;

    /* JADX WARN: Multi-variable type inference failed */
    public r(InterfaceC0098a interfaceC0098a) {
        this.f3754a = (Enum) interfaceC0098a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static r a(int i9) {
        G g2;
        if (i9 == -262) {
            g2 = G.RS1;
        } else {
            G[] values = G.values();
            int length = values.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    for (EnumC0115s enumC0115s : EnumC0115s.values()) {
                        if (enumC0115s.f3756a == i9) {
                            g2 = enumC0115s;
                        }
                    }
                    throw new C0114q(U4.e.g("Algorithm with COSE value ", i9, " not supported"));
                }
                G g9 = values[i10];
                if (g9.f3682a == i9) {
                    g2 = g9;
                    break;
                }
                i10++;
            }
        }
        return new r(g2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [J3.a, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v3, types: [J3.a, java.lang.Enum] */
    public final boolean equals(Object obj) {
        return (obj instanceof r) && this.f3754a.a() == ((r) obj).f3754a.a();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3754a});
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [J3.a, java.lang.Enum] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f3754a.a());
    }
}
