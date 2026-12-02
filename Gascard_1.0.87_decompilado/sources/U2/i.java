package U2;

import B.C0036y;
import M2.o;
import W2.n;
import android.graphics.Bitmap;
import android.os.Parcel;
import e4.C0926b;
import io.flutter.plugins.googlemaps.C1081j;
import java.util.HashMap;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i extends H2.c {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4428f = 5;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4429g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(io.sentry.internal.debugmeta.b bVar, C0036y c0036y) {
        super("com.google.android.gms.maps.internal.ISnapshotReadyCallback", 4);
        this.f4429g = c0036y;
        Objects.requireNonNull(bVar);
    }

    @Override // H2.c
    public final boolean p(int i6, Parcel parcel, Parcel parcel2) {
        switch (this.f4428f) {
            case 0:
                if (i6 == 1) {
                    M2.c r6 = M2.b.r(parcel.readStrongBinder());
                    o.b(parcel);
                    boolean y2 = ((d) this.f4429g).y(new n(r6));
                    parcel2.writeNoException();
                    parcel2.writeInt(y2 ? 1 : 0);
                    return true;
                }
                return false;
            case 1:
                e eVar = (e) this.f4429g;
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            return false;
                        }
                        M2.c r7 = M2.b.r(parcel.readStrongBinder());
                        o.b(parcel);
                        eVar.w(new n(r7));
                    } else {
                        M2.c r8 = M2.b.r(parcel.readStrongBinder());
                        o.b(parcel);
                        eVar.h(new n(r8));
                    }
                } else {
                    M2.c r9 = M2.b.r(parcel.readStrongBinder());
                    o.b(parcel);
                    eVar.j(new n(r9));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                if (i6 == 1) {
                    M2.c r10 = M2.b.r(parcel.readStrongBinder());
                    o.b(parcel);
                    ((b) this.f4429g).m(new n(r10));
                    parcel2.writeNoException();
                    return true;
                }
                return false;
            case 3:
                if (i6 == 1) {
                    M2.c r11 = M2.b.r(parcel.readStrongBinder());
                    o.b(parcel);
                    ((c) this.f4429g).a(new n(r11));
                    parcel2.writeNoException();
                    return true;
                }
                return false;
            case 4:
                HashMap hashMap = ((C0926b) this.f4429g).f7361H;
                if (i6 != 1) {
                    if (i6 != 2) {
                        return false;
                    }
                    M2.c r12 = M2.b.r(parcel.readStrongBinder());
                    o.b(parcel);
                    F2.b bVar = new F2.b(null);
                    parcel2.writeNoException();
                    o.d(parcel2, bVar);
                    return true;
                }
                M2.c r13 = M2.b.r(parcel.readStrongBinder());
                o.b(parcel);
                F2.b bVar2 = new F2.b(null);
                parcel2.writeNoException();
                o.d(parcel2, bVar2);
                return true;
            case 5:
                C0036y c0036y = (C0036y) this.f4429g;
                if (i6 != 1) {
                    if (i6 != 2) {
                        return false;
                    }
                    F2.a r14 = F2.b.r(parcel.readStrongBinder());
                    o.b(parcel);
                    c0036y.k((Bitmap) F2.b.s(r14));
                } else {
                    Bitmap bitmap = (Bitmap) o.a(parcel, Bitmap.CREATOR);
                    o.b(parcel);
                    c0036y.k(bitmap);
                }
                parcel2.writeNoException();
                return true;
            default:
                if (i6 == 1) {
                    ((a) this.f4429g).z();
                    parcel2.writeNoException();
                    return true;
                }
                return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(io.sentry.internal.debugmeta.b bVar, b bVar2) {
        super("com.google.android.gms.maps.internal.IOnInfoWindowClickListener", 4);
        this.f4429g = bVar2;
        Objects.requireNonNull(bVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(io.sentry.internal.debugmeta.b bVar, c cVar) {
        super("com.google.android.gms.maps.internal.IOnInfoWindowLongClickListener", 4);
        this.f4429g = cVar;
        Objects.requireNonNull(bVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(io.sentry.internal.debugmeta.b bVar, d dVar) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", 4);
        this.f4429g = dVar;
        Objects.requireNonNull(bVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(io.sentry.internal.debugmeta.b bVar, e eVar) {
        super("com.google.android.gms.maps.internal.IOnMarkerDragListener", 4);
        this.f4429g = eVar;
        Objects.requireNonNull(bVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(io.sentry.internal.debugmeta.b bVar, C0926b c0926b) {
        super("com.google.android.gms.maps.internal.IInfoWindowAdapter", 4);
        this.f4429g = c0926b;
        Objects.requireNonNull(bVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(io.sentry.internal.debugmeta.b bVar, C1081j c1081j) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", 4);
        this.f4429g = c1081j;
        Objects.requireNonNull(bVar);
    }
}
