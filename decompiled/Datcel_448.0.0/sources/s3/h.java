package s3;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.s;
import com.google.android.gms.internal.p000authapi.zbc;

/* loaded from: classes.dex */
public final class h extends i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16016a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(o oVar, int i9) {
        super(oVar);
        this.f16016a = i9;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ s createFailedResult(Status status) {
        int i9 = this.f16016a;
        return status;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0545d
    public final void doExecute(com.google.android.gms.common.api.b bVar) {
        switch (this.f16016a) {
            case 0:
                e eVar = (e) bVar;
                m mVar = (m) eVar.getService();
                f fVar = new f(this, 1);
                Parcel zba = mVar.zba();
                zbc.zbd(zba, fVar);
                zbc.zbc(zba, eVar.f16011a);
                mVar.zbb(102, zba);
                break;
            default:
                e eVar2 = (e) bVar;
                m mVar2 = (m) eVar2.getService();
                f fVar2 = new f(this, 2);
                Parcel zba2 = mVar2.zba();
                zbc.zbd(zba2, fVar2);
                zbc.zbc(zba2, eVar2.f16011a);
                mVar2.zbb(103, zba2);
                break;
        }
    }
}
