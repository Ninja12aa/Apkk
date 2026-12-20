package p193m3;

import Y3.a;
import android.app.Application;
import android.content.SharedPreferences;
import com.emarsys.core.storage.EncryptedSharedPreferencesToSharedPreferencesMigration;
import com.emarsys.core.storage.SecureSharedPreferencesProvider;
import com.emarsys.core.storage.SharedPreferencesV3Provider;
import com.emarsys.core.storage.i;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p192m2.k;
import p226o4.b;
import p399z2.c;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f33237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f33238c;

    public /* synthetic */ g(k kVar, j jVar) {
        this.f33236a = 0;
        this.f33238c = jVar;
        this.f33237b = kVar;
    }

    public /* synthetic */ g(k kVar, j jVar, int i10) {
        this.f33236a = i10;
        this.f33237b = kVar;
        this.f33238c = jVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j jVar = this.f33238c;
        k kVar = this.f33237b;
        switch (this.f33236a) {
            case 0:
                int i10 = j.f33243x1;
                return new b(jVar.H(), jVar.f33307f, jVar.z(), jVar.k(), (i) jVar.f33272O.getValue(), jVar.o(), (a) jVar.f33247B0.getValue(), (a) jVar.f33249C0.getValue(), jVar.A(), jVar.L(), kVar.f33205e);
            case 1:
                int i11 = j.f33243x1;
                return new p194m4.a(kVar.f33201a, jVar.k(), (a) jVar.f33247B0.getValue(), jVar.f33307f);
            case 2:
                int i12 = j.f33243x1;
                Application application = kVar.f33201a;
                SharedPreferences oldSharedPrefs = jVar.f33262J;
                Intrinsics.checkNotNullExpressionValue(oldSharedPrefs, "oldSharedPrefs");
                return new SecureSharedPreferencesProvider(application, "emarsys_secure_shared_preferences", oldSharedPrefs).f16990a;
            default:
                int i13 = j.f33243x1;
                return new SharedPreferencesV3Provider(kVar.f33201a, "emarsys_secure_shared_preferences_v3", (SharedPreferences) jVar.f33264K.getValue(), new c(), new EncryptedSharedPreferencesToSharedPreferencesMigration()).f16991a;
        }
    }
}
