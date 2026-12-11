package Z4;

import C0.C0042c;
import R4.l;
import c5.r;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import com.google.firebase.sessions.settings.SessionConfigs;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f5113S;

    public /* synthetic */ i(int i5) {
        this.f5113S = i5;
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        SessionConfigs sessionConfigsDataStore$lambda$0;
        switch (this.f5113S) {
            case 0:
                return Boolean.valueOf(obj == null);
            case 1:
                I4.i iVar = (I4.i) obj;
                if (iVar instanceof r) {
                    return (r) iVar;
                }
                return null;
            default:
                sessionConfigsDataStore$lambda$0 = FirebaseSessionsComponent.MainModule.Companion.sessionConfigsDataStore$lambda$0((C0042c) obj);
                return sessionConfigsDataStore$lambda$0;
        }
    }
}
