package Q2;

import X2.m;
import android.os.Parcel;
import u2.p;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements p {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3855H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ m f3856L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ i f3857M;

    public /* synthetic */ e(m mVar, i iVar, int i6) {
        this.f3855H = i6;
        this.f3856L = mVar;
        this.f3857M = iVar;
    }

    @Override // u2.p
    public final void accept(Object obj, Object obj2) {
        int i6 = this.f3855H;
        i iVar = this.f3857M;
        m mVar = this.f3856L;
        switch (i6) {
            case 0:
                d dVar = (d) ((k) obj).q();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(dVar.f1416g);
                int i7 = a.f3854a;
                obtain.writeInt(1);
                mVar.writeToParcel(obtain, 0);
                obtain.writeStrongBinder(iVar);
                dVar.q(obtain, 3);
                return;
            default:
                d dVar2 = (d) ((k) obj).q();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(dVar2.f1416g);
                int i8 = a.f3854a;
                obtain2.writeInt(1);
                mVar.writeToParcel(obtain2, 0);
                obtain2.writeStrongBinder(iVar);
                dVar2.q(obtain2, 3);
                return;
        }
    }
}
