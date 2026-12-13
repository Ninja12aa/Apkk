package Y;

import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import o3.g;
import o3.m;
import x7.C1502k;

/* loaded from: classes.dex */
public final class c extends l implements I7.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7645a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HiddenActivity f7646b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7647c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(HiddenActivity hiddenActivity, int i9, int i10) {
        super(1);
        this.f7645a = i10;
        this.f7646b = hiddenActivity;
        this.f7647c = i9;
    }

    @Override // I7.l
    public final Object invoke(Object obj) {
        switch (this.f7645a) {
            case 0:
                HiddenActivity hiddenActivity = this.f7646b;
                g gVar = (g) obj;
                try {
                    hiddenActivity.f8863b = true;
                    hiddenActivity.startIntentSenderForResult(gVar.f14587a.getIntentSender(), this.f7647c, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e9) {
                    ResultReceiver resultReceiver = hiddenActivity.f8862a;
                    k.c(resultReceiver);
                    hiddenActivity.a(resultReceiver, "GET_UNKNOWN", "During begin sign in, one tap ui intent sender failure: " + e9.getMessage());
                }
                break;
            case 1:
                HiddenActivity hiddenActivity2 = this.f7646b;
                m mVar = (m) obj;
                try {
                    hiddenActivity2.f8863b = true;
                    hiddenActivity2.startIntentSenderForResult(mVar.f14599a.getIntentSender(), this.f7647c, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e10) {
                    ResultReceiver resultReceiver2 = hiddenActivity2.f8862a;
                    k.c(resultReceiver2);
                    hiddenActivity2.a(resultReceiver2, "CREATE_UNKNOWN", "During save password, found UI intent sender failure: " + e10.getMessage());
                }
                break;
            case 2:
                HiddenActivity hiddenActivity3 = this.f7646b;
                PendingIntent result = (PendingIntent) obj;
                k.f(result, "result");
                try {
                    hiddenActivity3.f8863b = true;
                    hiddenActivity3.startIntentSenderForResult(result.getIntentSender(), this.f7647c, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e11) {
                    ResultReceiver resultReceiver3 = hiddenActivity3.f8862a;
                    k.c(resultReceiver3);
                    hiddenActivity3.a(resultReceiver3, "CREATE_UNKNOWN", "During public key credential, found IntentSender failure on public key creation: " + e11.getMessage());
                }
                break;
            default:
                HiddenActivity hiddenActivity4 = this.f7646b;
                PendingIntent pendingIntent = (PendingIntent) obj;
                try {
                    hiddenActivity4.f8863b = true;
                    hiddenActivity4.startIntentSenderForResult(pendingIntent.getIntentSender(), this.f7647c, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e12) {
                    ResultReceiver resultReceiver4 = hiddenActivity4.f8862a;
                    k.c(resultReceiver4);
                    hiddenActivity4.a(resultReceiver4, "GET_UNKNOWN", "During get sign-in intent, one tap ui intent sender failure: " + e12.getMessage());
                }
                break;
        }
        return C1502k.f17666a;
    }
}
