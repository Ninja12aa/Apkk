package p297sb;

import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.device.IDeviceService;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import java.io.IOException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.m;
import p311t9.b;

/* JADX INFO: compiled from: PushRegistratorAbstractGoogle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000bB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lsb/n;", "Lrb/a;", "Lsb/l;", "Lcom/onesignal/core/internal/device/IDeviceService;", "_deviceService", "Lt9/b;", "_configModelStore", "Lsb/i;", "_upgradePrompt", "<init>", "(Lcom/onesignal/core/internal/device/IDeviceService;Lt9/b;Lsb/i;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class n implements p281rb.a, l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f35917d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final IDeviceService f35918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f35919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final i f35920c;

    /* JADX INFO: compiled from: PushRegistratorAbstractGoogle.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lsb/n$a;", "", "<init>", "()V", "", "REGISTRATION_RETRY_BACKOFF_MS", "I", "REGISTRATION_RETRY_COUNT", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public n(@NotNull IDeviceService _deviceService, @NotNull b _configModelStore, @NotNull i _upgradePrompt) {
        Intrinsics.checkNotNullParameter(_deviceService, "_deviceService");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_upgradePrompt, "_upgradePrompt");
        this.f35918a = _deviceService;
        this.f35919b = _configModelStore;
        this.f35920c = _upgradePrompt;
    }

    @Override // p297sb.l
    @Nullable
    public final Object a(@Nullable String str) throws Exception {
        throw new Exception("Google has no callback mechanism for push registration!");
    }

    @Override // p281rb.a
    @Nullable
    public final Object b(@NotNull p045cd.b<? super p281rb.a.C0451a> bVar) {
        Float fValueOf;
        b bVar2 = this.f35919b;
        if (!bVar2.f().isInitializedWithRemote()) {
            return new p281rb.a.C0451a(null, SubscriptionStatus.FIREBASE_FCM_INIT_ERROR, false, 4, null);
        }
        if (!this.f35918a.a()) {
            S9.a.i("The Firebase FCM library is missing! Please make sure to include it in your project.", null);
            return new p281rb.a.C0451a(null, SubscriptionStatus.MISSING_FIREBASE_FCM_LIBRARY, false, 4, null);
        }
        String strG = g(bVar2.f().getGoogleProjectNumber());
        if (strG != null) {
            Intrinsics.checkNotNullParameter(strG, "<this>");
            try {
                fValueOf = m.d(strG) ? Float.valueOf(Float.parseFloat(strG)) : null;
            } catch (NumberFormatException unused) {
            }
            if (fValueOf != null) {
                return e(strG, (c) bVar);
            }
        }
        S9.a.i("Missing Google Project number!\nPlease enter a Google Project number / Sender ID on under App Settings > Android > Configuration on the OneSignal dashboard.", null);
        return new p281rb.a.C0451a(null, SubscriptionStatus.INVALID_FCM_SENDER_ID, false, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:63:0x0113  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:86:0x0162  */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x00f8, please report this as an issue */
    public final Object c(int i10, c cVar, String str) {
        o oVar;
        SubscriptionStatus subscriptionStatus;
        n nVar;
        int i11;
        int i12;
        String message;
        String strE;
        SubscriptionStatus subscriptionStatus2;
        SubscriptionStatus subscriptionStatus3;
        String strE2;
        Exception exc;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i13 = oVar.f35925e;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                oVar.f35925e = i13 - Integer.MIN_VALUE;
            } else {
                oVar = new o(this, cVar);
            }
        } else {
            oVar = new o(this, cVar);
        }
        Object objD = oVar.f35923c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = oVar.f35925e;
        try {
            if (i14 == 0) {
                q.b(objD);
                try {
                    try {
                        oVar.f35921a = this;
                        i11 = i10;
                        try {
                            oVar.f35922b = i11;
                            oVar.f35925e = 1;
                            objD = d(str);
                            if (objD == obj) {
                                return obj;
                            }
                            nVar = this;
                            i12 = i11;
                        } catch (IOException e10) {
                            e = e10;
                            nVar = this;
                            i12 = i11;
                            nVar.getClass();
                            AndroidUtils.f25600a.getClass();
                            strE = AndroidUtils.e(e);
                            if (Intrinsics.a(strE, "SERVICE_NOT_AVAILABLE")) {
                                subscriptionStatus2 = SubscriptionStatus.FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE;
                            } else if (Intrinsics.a(strE, "AUTHENTICATION_FAILED")) {
                                subscriptionStatus2 = SubscriptionStatus.FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED;
                            } else {
                                subscriptionStatus2 = SubscriptionStatus.FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER;
                            }
                            subscriptionStatus3 = subscriptionStatus2;
                            strE2 = AndroidUtils.e(e);
                            if ("SERVICE_NOT_AVAILABLE".equals(strE2) && !"AUTHENTICATION_FAILED".equals(strE2)) {
                                S9.a.c("Error Getting FCM Token", new Exception(e));
                                return new p281rb.a.C0451a(null, subscriptionStatus3, false, 4, null);
                            }
                            exc = new Exception(e);
                            if (i12 >= 4) {
                                S9.a.c("Retry count of 5 exceed! Could not get a FCM Token.", exc);
                            } else {
                                S9.a.d("'Google Play services' returned " + strE2 + " error. Current retry count: " + i12, exc);
                                if (i12 == 2) {
                                    return new p281rb.a.C0451a(null, subscriptionStatus3, false, 4, null);
                                }
                            }
                            return null;
                        }
                    } catch (IOException e11) {
                        e = e11;
                        i11 = i10;
                    }
                } catch (e e12) {
                    e = e12;
                    nVar = this;
                    nVar.getClass();
                    message = e.getMessage();
                    if (message == null) {
                        message = "FCM sender ID mismatch";
                    }
                    S9.a.c(message, e);
                    return new p281rb.a.C0451a(null, SubscriptionStatus.INVALID_FCM_SENDER_ID, true);
                } catch (Throwable th) {
                    th = th;
                    nVar = this;
                    nVar.getClass();
                    S9.a.c("Unknown error getting FCM Token", th);
                    return new p281rb.a.C0451a(null, SubscriptionStatus.FIREBASE_FCM_ERROR_MISC_EXCEPTION, false, 4, null);
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i12 = oVar.f35922b;
                nVar = oVar.f35921a;
                try {
                    q.b(objD);
                } catch (IOException e13) {
                    e = e13;
                    nVar.getClass();
                    AndroidUtils.f25600a.getClass();
                    strE = AndroidUtils.e(e);
                    if (Intrinsics.a(strE, "SERVICE_NOT_AVAILABLE")) {
                        subscriptionStatus2 = SubscriptionStatus.FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE;
                    } else if (Intrinsics.a(strE, "AUTHENTICATION_FAILED")) {
                        subscriptionStatus2 = SubscriptionStatus.FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED;
                    } else {
                        subscriptionStatus2 = SubscriptionStatus.FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER;
                    }
                    subscriptionStatus3 = subscriptionStatus2;
                    strE2 = AndroidUtils.e(e);
                    if ("SERVICE_NOT_AVAILABLE".equals(strE2)) {
                    }
                    exc = new Exception(e);
                    if (i12 >= 4) {
                        S9.a.c("Retry count of 5 exceed! Could not get a FCM Token.", exc);
                    } else {
                        S9.a.d("'Google Play services' returned " + strE2 + " error. Current retry count: " + i12, exc);
                        if (i12 == 2) {
                            return new p281rb.a.C0451a(null, subscriptionStatus3, false, 4, null);
                        }
                    }
                    return null;
                } catch (e e14) {
                    e = e14;
                    nVar.getClass();
                    message = e.getMessage();
                    if (message == null) {
                        message = "FCM sender ID mismatch";
                    }
                    S9.a.c(message, e);
                    return new p281rb.a.C0451a(null, SubscriptionStatus.INVALID_FCM_SENDER_ID, true);
                } catch (Throwable th2) {
                    th = th2;
                    nVar.getClass();
                    S9.a.c("Unknown error getting FCM Token", th);
                    return new p281rb.a.C0451a(null, SubscriptionStatus.FIREBASE_FCM_ERROR_MISC_EXCEPTION, false, 4, null);
                }
            }
            String str2 = (String) objD;
            S9.a.d("Device registered, push token = " + str2, null);
            return new p281rb.a.C0451a(str2, SubscriptionStatus.SUBSCRIBED, false, 4, null);
        } catch (C3258b e15) {
            String message2 = e15.getMessage();
            if (message2 == null) {
                message2 = "Firebase Installation ID registration failed";
            }
            S9.a.c(message2, e15);
            int i15 = r.f35936a[e15.f35887a.ordinal()];
            if (i15 == 1) {
                subscriptionStatus = SubscriptionStatus.FIREBASE_FCM_FID_DEFAULT_APP_MISSING;
            } else if (i15 == 2) {
                subscriptionStatus = SubscriptionStatus.FIREBASE_FCM_FID_REGISTER_API_UNAVAILABLE;
            } else {
                if (i15 != 3 && i15 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                subscriptionStatus = SubscriptionStatus.FIREBASE_FCM_FID_REGISTRATION_FAILED;
            }
            return new p281rb.a.C0451a(null, subscriptionStatus, false, 4, null);
        }
    }

    @Nullable
    public abstract String d(@NotNull String str);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object e(String str, c cVar) {
        p pVar;
        if (cVar instanceof p) {
            pVar = (p) cVar;
            int i10 = pVar.f35929d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.f35929d = i10 - Integer.MIN_VALUE;
            } else {
                pVar = new p(this, cVar);
            }
        } else {
            pVar = new p(this, cVar);
        }
        Object objF = pVar.f35927b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = pVar.f35929d;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    n nVar = pVar.f35926a;
                    q.b(objF);
                }
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n nVar2 = pVar.f35926a;
                q.b(objF);
                S9.a.i("'Google Play services' app not installed or disabled on the device.", null);
                return new p281rb.a.C0451a(null, SubscriptionStatus.OUTDATED_GOOGLE_PLAY_SERVICES_APP, false, 4, null);
            }
            q.b(objF);
            try {
                if (this.f35918a.d()) {
                    pVar.f35926a = this;
                    pVar.f35929d = 1;
                    objF = f(str, pVar);
                    return objF == coroutineSingletons ? coroutineSingletons : (p281rb.a.C0451a) objF;
                }
                i iVar = this.f35920c;
                pVar.f35926a = this;
                pVar.f35929d = 2;
                if (iVar.a(pVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                S9.a.i("'Google Play services' app not installed or disabled on the device.", null);
                return new p281rb.a.C0451a(null, SubscriptionStatus.OUTDATED_GOOGLE_PLAY_SERVICES_APP, false, 4, null);
            } catch (Throwable th) {
                th = th;
                str = this;
                str.getClass();
                S9.a.i("Could not register with FCM due to an issue with your AndroidManifest.xml or with 'Google Play services'.", th);
                return new p281rb.a.C0451a(null, SubscriptionStatus.FIREBASE_FCM_INIT_ERROR, false, 4, null);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0074 -> B:29:0x0077). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(java.lang.String r14, p077ed.c r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof p297sb.q
            if (r0 == 0) goto L13
            r0 = r15
            sb.q r0 = (p297sb.q) r0
            int r1 = r0.f35935f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35935f = r1
            goto L18
        L13:
            sb.q r0 = new sb.q
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.f35933d
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f35935f
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L42
            if (r2 == r3) goto L38
            if (r2 != r4) goto L30
            int r14 = r0.f35932c
            java.lang.String r2 = r0.f35931b
            sb.n r5 = r0.f35930a
            kotlin.q.b(r15)
            goto L77
        L30:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L38:
            int r14 = r0.f35932c
            java.lang.String r2 = r0.f35931b
            sb.n r5 = r0.f35930a
            kotlin.q.b(r15)
            goto L5e
        L42:
            kotlin.q.b(r15)
            r15 = 0
            r2 = r13
        L47:
            r5 = 5
            if (r15 >= r5) goto L7c
            r0.f35930a = r2
            r0.f35931b = r14
            r0.f35932c = r15
            r0.f35935f = r3
            java.lang.Object r5 = r2.c(r15, r0, r14)
            if (r5 != r1) goto L59
            return r1
        L59:
            r12 = r2
            r2 = r14
            r14 = r15
            r15 = r5
            r5 = r12
        L5e:
            rb.a$a r15 = (p281rb.a.C0451a) r15
            if (r15 == 0) goto L63
            return r15
        L63:
            int r15 = r14 + 1
            int r15 = r15 * 10000
            long r6 = (long) r15
            r0.f35930a = r5
            r0.f35931b = r2
            r0.f35932c = r14
            r0.f35935f = r4
            java.lang.Object r15 = p316te.P.a(r6, r0)
            if (r15 != r1) goto L77
            return r1
        L77:
            int r15 = r14 + 1
            r14 = r2
            r2 = r5
            goto L47
        L7c:
            rb.a$a r14 = new rb.a$a
            com.onesignal.user.internal.subscriptions.SubscriptionStatus r8 = com.onesignal.user.internal.subscriptions.SubscriptionStatus.FIREBASE_FCM_INIT_ERROR
            r7 = 0
            r9 = 0
            r10 = 4
            r11 = 0
            r6 = r14
            r6.<init>(r7, r8, r9, r10, r11)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: p297sb.n.f(java.lang.String, ed.c):java.lang.Object");
    }

    @Nullable
    public String g(@Nullable String str) {
        return str;
    }
}
