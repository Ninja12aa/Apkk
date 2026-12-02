package A2;

import O2.AbstractC0243i8;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import z2.C1941a;
import z2.C1943c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends H2.c implements d {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f37f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b3.j f38g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i6, b3.j jVar) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", 1);
        this.f37f = i6;
        this.f38g = jVar;
    }

    @Override // A2.d
    public void i(Status status, C1941a c1941a) {
        switch (this.f37f) {
            case 0:
                AbstractC0243i8.b(status, c1941a, this.f38g);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // A2.d
    public void m(Status status, C1943c c1943c) {
        switch (this.f37f) {
            case 1:
                AbstractC0243i8.b(status, c1943c, this.f38g);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // H2.c
    public final boolean n(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        return false;
                    }
                    I2.a.b(parcel);
                    throw new UnsupportedOperationException();
                }
                I2.a.b(parcel);
                throw new UnsupportedOperationException();
            }
            Status status = (Status) I2.a.a(parcel, Status.CREATOR);
            C1943c c1943c = (C1943c) I2.a.a(parcel, C1943c.CREATOR);
            I2.a.b(parcel);
            m(status, c1943c);
            return true;
        }
        Status status2 = (Status) I2.a.a(parcel, Status.CREATOR);
        C1941a c1941a = (C1941a) I2.a.a(parcel, C1941a.CREATOR);
        I2.a.b(parcel);
        i(status2, c1941a);
        return true;
    }
}
