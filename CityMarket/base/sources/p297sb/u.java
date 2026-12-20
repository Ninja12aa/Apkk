package p297sb;

import Dc.a;
import W5.m;
import android.support.v4.media.session.c;
import androidx.camera.camera2.pipe.internal.j;
import com.google.android.gms.tasks.Task;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p183l7.f;
import p183l7.k;
import p252pe.p;

/* JADX INFO: compiled from: PushRegistratorFCM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/google/android/gms/tasks/Task;", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class u extends Lambda implements Function0<Task<String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f35946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f35947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f35948c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(s sVar, String str, f fVar) {
        super(0);
        this.f35946a = sVar;
        this.f35947b = str;
        this.f35948c = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ca  */
    @Override // p174kotlin.jvm.functions.Function0
    public final Task<String> invoke() throws InterruptedException {
        k kVar;
        String string;
        String str;
        s sVar = this.f35946a;
        String senderId = this.f35947b;
        f fVar = this.f35948c;
        if (fVar == null) {
            int i10 = s.f35937m;
            sVar.getClass();
        } else if (fVar == sVar.f35944k) {
            C3260d c3260d = C3260d.f35889a;
            Task<String> taskJ = sVar.j(senderId);
            String str2 = "the default FirebaseApp credentials were rejected earlier this session (" + sVar.f35945l + ')';
            c3260d.getClass();
            C3260d.b(taskJ, str2);
            return taskJ;
        }
        String signal = null;
        if (fVar != null) {
            C3260d c3260d2 = C3260d.f35889a;
            fVar.a();
            k options = fVar.f33071c;
            Intrinsics.checkNotNullExpressionValue(options, "getOptions(...)");
            c3260d2.getClass();
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            if (Intrinsics.a(options.f33088e, senderId)) {
                String str3 = options.f33085b;
                Intrinsics.checkNotNullExpressionValue(str3, "getApplicationId(...)");
                if (Intrinsics.a(C3260d.a(str3), senderId)) {
                    Task<String> taskD = ((FirebaseMessaging) fVar.c(FirebaseMessaging.class)).d();
                    Intrinsics.checkNotNullExpressionValue(taskD, "getToken(...)");
                    try {
                        m.a(taskD);
                        throwable = null;
                    } catch (ExecutionException e10) {
                        throwable = e10;
                        Exception exception = taskD.getException();
                        if (exception != null) {
                            throwable = exception;
                        }
                    }
                    if (throwable != null) {
                        C3260d.f35889a.getClass();
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        for (Throwable th : p.d(throwable, C3259c.f35888a)) {
                            if (th instanceof IOException) {
                                str = "FIS_AUTH_ERROR";
                                if (!Intrinsics.a(th.getMessage(), "FIS_AUTH_ERROR")) {
                                    if ((th instanceof FirebaseInstallationsException) || ((FirebaseInstallationsException) th).f22152a != FirebaseInstallationsException.Status.BAD_CONFIG) {
                                        str = null;
                                    } else {
                                        str = "BAD_CONFIG";
                                    }
                                }
                            } else if (th instanceof FirebaseInstallationsException) {
                                str = null;
                            } else {
                                str = null;
                            }
                            if (str != null) {
                                signal = str;
                                break;
                            }
                        }
                        if (signal != null) {
                            C3260d c3260d3 = C3260d.f35889a;
                            fVar.a();
                            Intrinsics.checkNotNullExpressionValue(options, "getOptions(...)");
                            c3260d3.getClass();
                            Intrinsics.checkNotNullParameter(signal, "signal");
                            Intrinsics.checkNotNullParameter(options, "options");
                            StringBuilder sb2 = new StringBuilder("FCM legacy token registration through the default FirebaseApp (gcmSenderId=");
                            a.q(sb2, options.f33088e, ", applicationId=", str3, ") was rejected by Firebase with ");
                            sb2.append(signal);
                            sb2.append(" because its API key or application id is invalid. Using OneSignal's FirebaseApp instead. Check the api_key and mobilesdk_app_id in google-services.json.");
                            S9.a.c(sb2.toString(), throwable);
                            sVar.f35944k = fVar;
                            sVar.f35945l = signal;
                            Task<String> taskJ2 = sVar.j(senderId);
                            C3260d.b(taskJ2, "Firebase rejected the default FirebaseApp credentials (" + signal + ')');
                            return taskJ2;
                        }
                    }
                    return taskD;
                }
            }
        }
        C3260d c3260d4 = C3260d.f35889a;
        if (fVar != null) {
            fVar.a();
            kVar = fVar.f33071c;
        } else {
            kVar = null;
        }
        c3260d4.getClass();
        Intrinsics.checkNotNullParameter(senderId, "senderId");
        if (kVar == null) {
            string = "the default FirebaseApp is absent";
        } else {
            String str4 = kVar.f33088e;
            if (Intrinsics.a(str4, senderId)) {
                String str5 = kVar.f33085b;
                Intrinsics.checkNotNullExpressionValue(str5, "getApplicationId(...)");
                if (C3260d.a(str5) == null) {
                    string = c.k("its applicationId (", str5, ") has no parseable project number");
                } else {
                    StringBuilder sb3 = new StringBuilder("its applicationId project number (");
                    Intrinsics.checkNotNullExpressionValue(str5, "getApplicationId(...)");
                    sb3.append(C3260d.a(str5));
                    sb3.append(") does not match ");
                    sb3.append(senderId);
                    string = sb3.toString();
                }
            } else {
                string = j.m("its gcmSenderId (", str4, ") does not match ", senderId);
            }
        }
        S9.a.i("FCM legacy token registration is using OneSignal's FirebaseApp because " + string + '.', null);
        return sVar.j(senderId);
    }
}
