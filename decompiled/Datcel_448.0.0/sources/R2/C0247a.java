package R2;

import J2.N;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: R2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0247a implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5723a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel source) {
        switch (this.f5723a) {
            case 0:
                kotlin.jvm.internal.k.f(source, "source");
                return new C0248b(source);
            case 1:
                kotlin.jvm.internal.k.f(source, "parcel");
                g gVar = new g();
                gVar.f5746a = source.readString();
                gVar.f5747b = source.readString();
                gVar.f5748c = source.readString();
                gVar.f5749d = source.readLong();
                gVar.f5750e = source.readLong();
                return gVar;
            case 2:
                kotlin.jvm.internal.k.f(source, "source");
                return new j(source);
            case 3:
                kotlin.jvm.internal.k.f(source, "source");
                return new l(source);
            case 4:
                kotlin.jvm.internal.k.f(source, "source");
                return new m(source);
            case 5:
                kotlin.jvm.internal.k.f(source, "source");
                return new n(source);
            case 6:
                kotlin.jvm.internal.k.f(source, "source");
                q qVar = new q();
                qVar.f5798b = -1;
                Parcelable[] readParcelableArray = source.readParcelableArray(y.class.getClassLoader());
                if (readParcelableArray == null) {
                    readParcelableArray = new Parcelable[0];
                }
                ArrayList arrayList = new ArrayList();
                int length = readParcelableArray.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        qVar.f5797a = (y[]) arrayList.toArray(new y[0]);
                        qVar.f5798b = source.readInt();
                        qVar.f5803t = (o) source.readParcelable(o.class.getClassLoader());
                        HashMap J8 = N.J(source);
                        qVar.f5804u = J8 != null ? y7.s.J(J8) : null;
                        HashMap J9 = N.J(source);
                        qVar.f5805v = J9 != null ? y7.s.J(J9) : null;
                        return qVar;
                    }
                    Parcelable parcelable = readParcelableArray[i9];
                    y yVar = parcelable instanceof y ? (y) parcelable : null;
                    if (yVar != null) {
                        yVar.f5834b = qVar;
                    }
                    if (yVar != null) {
                        arrayList.add(yVar);
                    }
                    i9++;
                }
            case 7:
                kotlin.jvm.internal.k.f(source, "source");
                return new o(source);
            case 8:
                kotlin.jvm.internal.k.f(source, "source");
                return new p(source);
            default:
                kotlin.jvm.internal.k.f(source, "source");
                return new D(source);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        switch (this.f5723a) {
            case 0:
                return new C0248b[i9];
            case 1:
                return new g[i9];
            case 2:
                return new j[i9];
            case 3:
                return new l[i9];
            case 4:
                return new m[i9];
            case 5:
                return new n[i9];
            case 6:
                return new q[i9];
            case 7:
                return new o[i9];
            case 8:
                return new p[i9];
            default:
                return new D[i9];
        }
    }
}
