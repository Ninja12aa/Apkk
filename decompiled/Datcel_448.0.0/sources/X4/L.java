package X4;

import Y4.C0327e;
import Y4.C0333k;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzae;
import com.google.android.gms.internal.p002firebaseauthapi.zzaib;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import e7.U;
import java.util.concurrent.ScheduledFuture;
import org.apache.tika.utils.StringUtils;
import t3.C1269b;

/* loaded from: classes.dex */
public final class L implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7513a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7514b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7515c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7516d;

    public /* synthetic */ L(FirebaseAuth firebaseAuth, v vVar, String str, int i9) {
        this.f7513a = i9;
        this.f7514b = vVar;
        this.f7515c = str;
        this.f7516d = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [X4.M] */
    /* JADX WARN: Type inference failed for: r3v6, types: [X4.O] */
    /* JADX WARN: Type inference failed for: r5v24, types: [X4.M] */
    /* JADX WARN: Type inference failed for: r8v4, types: [X4.O] */
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        String str;
        String str2;
        String str3;
        switch (this.f7513a) {
            case 0:
                boolean isSuccessful = task.isSuccessful();
                v vVar = (v) this.f7514b;
                if (!isSuccessful) {
                    Exception exception = task.getException();
                    U4.e.o("Error while validating application identity: ", exception != null ? exception.getMessage() : StringUtils.EMPTY, "FirebaseAuth");
                    if (exception != null && ((exception instanceof C0311k) || ((exception instanceof C0310j) && ((C0310j) exception).f7558a.endsWith("UNAUTHORIZED_DOMAIN")))) {
                        FirebaseAuth.j((Q4.j) exception, vVar, this.f7515c);
                        return;
                    }
                    Log.e("FirebaseAuth", "Proceeding without any application identifier.");
                }
                Y4.N n2 = (Y4.N) task.getResult();
                FirebaseAuth firebaseAuth = (FirebaseAuth) this.f7516d;
                firebaseAuth.getClass();
                long longValue = vVar.f7574b.longValue();
                if (longValue < 0 || longValue > 120) {
                    throw new IllegalArgumentException("We only support 0-120 seconds for sms-auto-retrieval timeout");
                }
                String str4 = vVar.f7577e;
                com.google.android.gms.common.internal.D.d(str4);
                String str5 = n2.f7923c;
                if (zzae.zzc(str5) && firebaseAuth.n() != null && firebaseAuth.n().r()) {
                    str5 = "NO_RECAPTCHA";
                }
                String str6 = str5;
                boolean z8 = vVar.f7579g != null;
                String str7 = firebaseAuth.f10930i;
                String str8 = firebaseAuth.f10932k;
                boolean r9 = firebaseAuth.r();
                String str9 = n2.f7921a;
                String str10 = n2.f7922b;
                zzaib zzaibVar = new zzaib(str4, longValue, z8, str7, str8, str9, str10, str6, r9);
                U u6 = vVar.f7575c;
                C0327e c0327e = firebaseAuth.f10928g;
                String str11 = (String) c0327e.f7963c;
                if (str11 != null && ((String) c0327e.f7964d) != null && str4 != null && str4.equals(str11)) {
                    u6 = new M(firebaseAuth, u6);
                }
                if (TextUtils.isEmpty(n2.f7921a)) {
                    Y4.N n5 = new Y4.N(str9, str10, str6);
                    if (!vVar.f7582j) {
                        u6 = new O(firebaseAuth, vVar, n5, u6);
                    }
                }
                firebaseAuth.f10926e.zza(firebaseAuth.f10922a, zzaibVar, u6, vVar.f7578f, vVar.f7576d);
                return;
            case 1:
                boolean isSuccessful2 = task.isSuccessful();
                v vVar2 = (v) this.f7514b;
                if (isSuccessful2) {
                    str = ((Y4.N) task.getResult()).f7921a;
                    str2 = ((Y4.N) task.getResult()).f7922b;
                    str3 = ((Y4.N) task.getResult()).f7923c;
                } else {
                    Exception exception2 = task.getException();
                    Log.e("FirebaseAuth", exception2 != null ? U4.e.h("Error while validating application identity: ", exception2.getMessage()) : "Error while validating application identity: ");
                    if (exception2 != null && ((exception2 instanceof C0311k) || ((exception2 instanceof C0310j) && ((C0310j) exception2).f7558a.endsWith("UNAUTHORIZED_DOMAIN")))) {
                        FirebaseAuth.j((Q4.j) exception2, vVar2, this.f7515c);
                        return;
                    }
                    Log.e("FirebaseAuth", "Proceeding without any application identifier.");
                    str3 = null;
                    str = null;
                    str2 = null;
                }
                long longValue2 = vVar2.f7574b.longValue();
                String str12 = vVar2.f7577e;
                U u9 = vVar2.f7575c;
                FirebaseAuth firebaseAuth2 = (FirebaseAuth) this.f7516d;
                C0327e c0327e2 = firebaseAuth2.f10928g;
                String str13 = (String) c0327e2.f7963c;
                if (str13 != null && ((String) c0327e2.f7964d) != null && str12 != null && str12.equals(str13)) {
                    u9 = new M(firebaseAuth2, u9);
                }
                if (TextUtils.isEmpty(str)) {
                    Y4.N n9 = (Y4.N) task.getResult();
                    if (!vVar2.f7582j) {
                        u9 = new O(firebaseAuth2, vVar2, n9, u9);
                    }
                }
                U u10 = u9;
                C0333k c0333k = vVar2.f7580h;
                com.google.android.gms.common.internal.D.g(c0333k);
                if (zzae.zzc(str3) && firebaseAuth2.n() != null && firebaseAuth2.n().r()) {
                    str3 = "NO_RECAPTCHA";
                }
                String str14 = str3;
                if (c0333k.f7987a != null) {
                    String str15 = vVar2.f7577e;
                    com.google.android.gms.common.internal.D.g(str15);
                    firebaseAuth2.f10926e.zza(c0333k, str15, firebaseAuth2.f10930i, longValue2, vVar2.f7579g != null, false, str, str2, str14, firebaseAuth2.r(), (x) u10, vVar2.f7576d, vVar2.f7578f);
                    return;
                } else {
                    z zVar = vVar2.f7581i;
                    com.google.android.gms.common.internal.D.g(zVar);
                    firebaseAuth2.f10926e.zza(c0333k, zVar, firebaseAuth2.f10930i, longValue2, vVar2.f7579g != null, false, str, str2, str14, firebaseAuth2.r(), (x) u10, vVar2.f7576d, vVar2.f7578f);
                    return;
                }
            default:
                C1269b c1269b = (C1269b) this.f7514b;
                String str16 = this.f7515c;
                ScheduledFuture scheduledFuture = (ScheduledFuture) this.f7516d;
                synchronized (c1269b.f16259a) {
                    c1269b.f16259a.remove(str16);
                }
                scheduledFuture.cancel(false);
                return;
        }
    }

    public /* synthetic */ L(C1269b c1269b, String str, ScheduledFuture scheduledFuture) {
        this.f7513a = 2;
        this.f7514b = c1269b;
        this.f7515c = str;
        this.f7516d = scheduledFuture;
    }
}
