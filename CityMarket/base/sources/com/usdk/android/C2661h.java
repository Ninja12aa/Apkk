package com.usdk.android;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.C1464a;
import com.citymarket.nuevaapp.R;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.emvco.threeds.core.MessageExtension;

/* JADX INFO: renamed from: com.usdk.android.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2661h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ChallengeActivity f26184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Activity f26185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f26186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public D f26187d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final L f26189f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public M f26191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f26192i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C2673u f26193j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k0.a f26194k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f26188e = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f26190g = new e();

    /* JADX INFO: renamed from: com.usdk.android.h$a */
    public class a extends b {

        /* JADX INFO: renamed from: com.usdk.android.h$a$a, reason: collision with other inner class name */
        public class DialogInterfaceOnClickListenerC0307a implements DialogInterface.OnClickListener {
            public DialogInterfaceOnClickListenerC0307a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                a.this.d();
            }
        }

        public a() {
            super();
        }

        @Override // com.usdk.android.C2670q.c
        public final void b(Exception exc) {
            C2661h c2661h = C2661h.this;
            c2661h.f26184a.d();
            AlertDialog.Builder message = new AlertDialog.Builder(c2661h.f26184a).setMessage(c2661h.f26184a.getString(R.string.threeds_failed_process_cancellation_msg));
            message.setPositiveButton(c2661h.f26184a.getString(R.string.threeds_ok_label), new DialogInterfaceOnClickListenerC0307a());
            message.create();
            message.show();
        }

        @Override // com.usdk.android.C2670q.c
        public final void c(String str, String str2) {
            M mB;
            C2661h c2661h = C2661h.this;
            try {
                mB = M.b(str, str2, c2661h.f26189f);
            } catch (Exception e10) {
                Log.w("h", "Parsing cancelation response error", e10);
                mB = null;
            }
            if (mB != null) {
                try {
                    if (mB.f26091b == MessageType.C_RES) {
                        c2661h.l((C2669p) mB);
                    }
                } catch (Exception e11) {
                    Log.w("h", "Error during attempt to save SCA data", e11);
                }
            }
            c2661h.f26184a.d();
            C2661h.c(c2661h);
            d();
        }

        public final void d() {
            Intent intent = new Intent("challengesFinished");
            intent.putExtra("result", TransactionResult.CANCELLED.toString());
            C2661h c2661h = C2661h.this;
            p112h1.a.a(c2661h.f26184a).c(intent);
            c2661h.f26184a.finish();
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.h$b */
    public abstract class b implements C2670q.c {
        public b() {
        }

        @Override // com.usdk.android.C2670q.c
        public final void a(Exception exc) {
            e eVar = C2661h.this.f26190g;
            D d10 = C2661h.this.f26187d;
            if (d10 != null) {
                d10.dismiss();
            }
            eVar.a(TransactionResult.RUNTIME_ERROR);
            C2670q.b(s0.a(C2661h.this.f26189f, Error.TRANSACTION_TIMED_OUT, "Timeout occurred!"));
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.h$c */
    public class c extends TypeToken<List<MessageExtension>> {
        public c(C2661h c2661h) {
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.h$d */
    public class d extends b {

        /* JADX INFO: renamed from: com.usdk.android.h$d$a */
        public class a implements C2669p.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f26199a;

            public a(String str) {
                this.f26199a = str;
            }
        }

        /* JADX INFO: renamed from: com.usdk.android.h$d$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                d dVar = d.this;
                C2661h c2661h = C2661h.this;
                if (c2661h.f26184a != null) {
                    return;
                }
                if (!a0.a(c2661h.f26185b.getApplicationContext())) {
                    dVar.h();
                    return;
                }
                C2661h c2661h2 = C2661h.this;
                D d10 = c2661h2.f26187d;
                if (d10 != null && d10.isShowing()) {
                    c2661h2.f26187d.dismiss();
                }
                dVar.g();
            }
        }

        public d() {
            super();
        }

        @Override // com.usdk.android.C2670q.c
        public final void b(Exception exc) {
            Error error;
            String code;
            String description;
            C2661h c2661h = C2661h.this;
            ChallengeActivity challengeActivity = c2661h.f26184a;
            if (challengeActivity == null) {
                c2661h.f26187d.dismiss();
            } else {
                challengeActivity.d();
                C2661h.c(c2661h);
            }
            if (exc instanceof IOException) {
                error = Error.SYSTEM_CONNECTION_FAILURE;
                code = error.getCode();
                description = error.getDescription();
            } else {
                error = Error.GENERIC_SDK_ERROR;
                code = error.getCode();
                description = error.getDescription();
            }
            c2661h.i(code, description);
            C2670q.b(s0.a(c2661h.f26189f, error, exc.getMessage()));
        }

        /* JADX WARN: Code duplicated, block: B:28:0x008f  */
        /* JADX WARN: Code duplicated, block: B:30:0x0092  */
        @Override // com.usdk.android.C2670q.c
        public final void c(String str, String str2) {
            Error error;
            s0 s0VarA;
            M m10;
            MessageType messageType;
            C2661h c2661h = C2661h.this;
            try {
                M mB = M.b(str, str2, c2661h.f26189f);
                c2661h.f26191h = mB;
                if (!(mB instanceof C2669p) || (c2661h.f26185b instanceof ChallengeActivity) || (C2669p.f26258U == null && C2669p.f26259V == null)) {
                    Log.d("h", "Images have been got already");
                    d(str);
                    return;
                }
                Log.d("h", "Getting images...");
                ((C2669p) c2661h.f26191h).e(new a(str));
            } catch (N e10) {
                e = e10;
                error = Error.DATA_DECRYPTION_FAILURE;
                String code = error.getCode();
                ErrorComponent errorComponent = ErrorComponent.THREE_DS_SDK;
                String description = error.getDescription();
                String message = e.getMessage();
                m10 = c2661h.f26191h;
                if (m10 == null) {
                    messageType = null;
                } else {
                    messageType = m10.f26091b;
                }
                C2661h.this.f(code, errorComponent, description, message, messageType);
                s0VarA = s0.a(c2661h.f26189f, error, e.getMessage());
                C2670q.b(s0VarA);
                f();
            } catch (C2665l e11) {
                e = e11;
                error = Error.DATA_DECRYPTION_FAILURE;
                String code2 = error.getCode();
                ErrorComponent errorComponent2 = ErrorComponent.THREE_DS_SDK;
                String description2 = error.getDescription();
                String message2 = e.getMessage();
                m10 = c2661h.f26191h;
                if (m10 == null) {
                    messageType = null;
                } else {
                    messageType = m10.f26091b;
                }
                C2661h.this.f(code2, errorComponent2, description2, message2, messageType);
                s0VarA = s0.a(c2661h.f26189f, error, e.getMessage());
                C2670q.b(s0VarA);
                f();
            } catch (C2666m unused) {
                Error error2 = Error.MESSAGE_NOT_RECOGNISED;
                c2661h.i(error2.getCode(), error2.getDescription());
                s0VarA = s0.a(c2661h.f26189f, error2, c2661h.f26185b.getString(R.string.msg_invalid_formatted));
                C2670q.b(s0VarA);
                f();
            } catch (Exception e12) {
                e = e12;
                error = Error.GENERIC_SDK_ERROR;
                c2661h.i(error.getCode(), error.getDescription());
                s0VarA = s0.a(c2661h.f26189f, error, e.getMessage());
                C2670q.b(s0VarA);
                f();
            }
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:41:0x00f0 A[Catch: all -> 0x0018, TryCatch #2 {all -> 0x0018, blocks: (B:3:0x0002, B:5:0x0012, B:11:0x0024, B:13:0x0028, B:15:0x002c, B:17:0x0034, B:19:0x003d, B:21:0x0049, B:22:0x004d, B:27:0x005b, B:28:0x0063, B:30:0x0087, B:32:0x008f, B:33:0x0095, B:10:0x001e, B:35:0x009c, B:36:0x00b6, B:43:0x00fc, B:38:0x00d8, B:42:0x00f2, B:41:0x00f0, B:37:0x00bb), top: B:48:0x0002, inners: #4, #5, #4 }] */
        public final void d(String str) {
            s0 s0VarA;
            Error error;
            L l9;
            String message;
            M m10;
            MessageType messageType;
            C2661h c2661h = C2661h.this;
            try {
                try {
                    try {
                        M m11 = c2661h.f26191h;
                        MessageType messageType2 = m11.f26091b;
                        d0 d0VarC = m11.c(c2661h.f26185b, c2661h.f26189f);
                        ChallengeActivity challengeActivity = c2661h.f26184a;
                        if (challengeActivity == null) {
                            c2661h.f26187d.dismiss();
                        } else {
                            challengeActivity.d();
                            C2661h.c(c2661h);
                        }
                        if (!d0VarC.f26169a) {
                            Error error2 = d0VarC.f26170b;
                            String strA = C2661h.a(c2661h, d0VarC.f26171c);
                            C2661h.this.f(error2.getCode(), ErrorComponent.THREE_DS_SDK, error2.getDescription(), strA, c2661h.f26191h.f26091b);
                            if (e(c2661h.f26191h, messageType2)) {
                                s0 s0VarA2 = s0.a(c2661h.f26189f, error2, strA);
                                if (messageType2 != null) {
                                    s0VarA2.f26316j = messageType2.getValue();
                                }
                                C2670q.b(s0VarA2);
                            }
                        } else if (messageType2 == MessageType.C_RES) {
                            c2661h.f26189f.f26086o = str;
                            if (c2661h.f26184a == null) {
                                g();
                                if (Build.VERSION.SDK_INT >= 29 && !a0.a(c2661h.f26185b.getApplicationContext())) {
                                    h();
                                }
                            } else {
                                c2661h.k((C2669p) c2661h.f26191h);
                            }
                        } else {
                            C2661h.d(c2661h, (C2675w) c2661h.f26191h);
                        }
                    } catch (N e10) {
                        e = e10;
                        error = Error.DATA_DECRYPTION_FAILURE;
                        C2661h c2661h2 = C2661h.this;
                        String code = error.getCode();
                        ErrorComponent errorComponent = ErrorComponent.THREE_DS_SDK;
                        String description = error.getDescription();
                        String message2 = e.getMessage();
                        m10 = c2661h.f26191h;
                        if (m10 == null) {
                            messageType = null;
                        } else {
                            messageType = m10.f26091b;
                        }
                        c2661h2.f(code, errorComponent, description, message2, messageType);
                        l9 = c2661h.f26189f;
                        message = e.getMessage();
                        s0VarA = s0.a(l9, error, message);
                        C2670q.b(s0VarA);
                    } catch (Exception e11) {
                        Log.e("h", "Error when user submitted nothing: ", e11);
                        error = Error.GENERIC_SDK_ERROR;
                        c2661h.i(error.getCode(), error.getDescription());
                        l9 = c2661h.f26189f;
                        message = e11.getMessage();
                        s0VarA = s0.a(l9, error, message);
                        C2670q.b(s0VarA);
                    }
                } catch (C2665l e12) {
                    e = e12;
                    error = Error.DATA_DECRYPTION_FAILURE;
                    C2661h c2661h3 = C2661h.this;
                    String code2 = error.getCode();
                    ErrorComponent errorComponent2 = ErrorComponent.THREE_DS_SDK;
                    String description2 = error.getDescription();
                    String message3 = e.getMessage();
                    m10 = c2661h.f26191h;
                    if (m10 == null) {
                        messageType = null;
                    } else {
                        messageType = m10.f26091b;
                    }
                    c2661h3.f(code2, errorComponent2, description2, message3, messageType);
                    l9 = c2661h.f26189f;
                    message = e.getMessage();
                    s0VarA = s0.a(l9, error, message);
                    C2670q.b(s0VarA);
                } catch (C2666m unused) {
                    Error error3 = Error.MESSAGE_NOT_RECOGNISED;
                    c2661h.i(error3.getCode(), error3.getDescription());
                    s0VarA = s0.a(c2661h.f26189f, error3, c2661h.f26185b.getString(R.string.msg_invalid_formatted));
                    C2670q.b(s0VarA);
                }
                f();
            } catch (Throwable th) {
                f();
                throw th;
            }
        }

        public final boolean e(M m10, MessageType messageType) {
            if (messageType != MessageType.ERROR) {
                if (C2661h.this.f26189f.f26085n == MessageVersion.V2_2_0 && messageType == MessageType.C_RES) {
                    C2669p c2669p = (C2669p) m10;
                    if (c2669p.f26284m != ChallengeCompletionIndicator.COMPLETED || !TransactionStatus.isInvalidStatusForFinalCRes(c2669p.f26286o)) {
                    }
                }
                return true;
            }
            return false;
        }

        public final void f() {
            C2661h c2661h = C2661h.this;
            try {
                D d10 = c2661h.f26187d;
                if (d10 != null && d10.isShowing()) {
                    c2661h.f26187d.dismiss();
                }
                ChallengeActivity challengeActivity = c2661h.f26184a;
                if (challengeActivity != null) {
                    challengeActivity.d();
                }
            } catch (Exception e10) {
                Log.d("h", "Error during dismissing challenge progress", e10);
            }
        }

        public final void g() {
            Log.d("h", "Starting challenge activity");
            C2661h c2661h = C2661h.this;
            Intent intent = new Intent(c2661h.f26185b, (Class<?>) ChallengeActivity.class);
            intent.putExtra("transactionContext", c2661h.f26189f);
            c2661h.f26185b.startActivity(intent);
        }

        public final void h() {
            C2661h c2661h = C2661h.this;
            if (c2661h.f26189f.f26075d < System.currentTimeMillis()) {
                Log.d("h", "Challenge timed out");
                c2661h.f26190g.b();
            } else {
                Log.d("h", "Waiting while app will be returned to foreground");
                new Handler(Looper.getMainLooper()).postDelayed(new b(), 1000L);
            }
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.h$e */
    public class e {
        public e() {
        }

        public final void a(TransactionResult transactionResult) {
            Intent intent = new Intent("challengesFinished");
            intent.putExtra("result", transactionResult.toString());
            if (transactionResult == TransactionResult.RUNTIME_ERROR) {
                intent.putExtra("msg", "Timeout occurred!");
                intent.putExtra("error_code", Error.SYSTEM_CONNECTION_FAILURE);
            }
            C2661h c2661h = C2661h.this;
            p112h1.a.a(c2661h.f26185b).c(intent);
            ChallengeActivity challengeActivity = c2661h.f26184a;
            if (challengeActivity != null) {
                challengeActivity.finish();
            }
        }

        public final void b() {
            C2661h c2661h = C2661h.this;
            D d10 = c2661h.f26187d;
            if (d10 != null) {
                d10.dismiss();
            }
            a(TransactionResult.TIMEOUT);
            Error error = Error.TRANSACTION_TIMED_OUT;
            C2670q.b(s0.a(c2661h.f26189f, error, error.getDescription()));
        }
    }

    public C2661h(Activity activity, L l9) {
        this.f26185b = activity;
        this.f26189f = l9;
        if (activity instanceof ChallengeActivity) {
            ChallengeActivity challengeActivity = (ChallengeActivity) activity;
            this.f26184a = challengeActivity;
            l9.f26083l = new S(challengeActivity, l9.f26074c);
        }
    }

    public static String a(C2661h c2661h, Set set) {
        c2661h.getClass();
        StringBuilder sb2 = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        return sb2.toString();
    }

    public static void c(C2661h c2661h) {
        c2661h.getClass();
        try {
            Thread.sleep((c2661h.f26192i + ChallengeActivity.f26040z) - System.currentTimeMillis());
        } catch (Exception unused) {
        }
    }

    public static void d(C2661h c2661h, C2675w c2675w) {
        c2661h.getClass();
        c2661h.f(c2675w.f26340l, c2675w.f26344p, c2675w.f26341m, c2675w.f26342n, c2675w.f26346r);
    }

    public static void j() {
        Log.d("h", "Cleaning up transaction images");
        C2669p.f26258U = null;
        C2669p.f26259V = null;
    }

    public final void b(ScaData scaData, l0 l0Var) {
        ChallengeActivity challengeActivity = this.f26184a;
        challengeActivity.f26044y.getClass();
        Log.d("h", "Timings data before compression: ");
        Log.d("h", "Timings data after compression: ");
        String str = a0.f26127a;
        f0 f0Var = new f0();
        f0Var.f("usdk.behavioral-bio");
        f0Var.j("usdk.behavioral-bio");
        f0Var.b();
        HashMap map = new HashMap();
        map.put("metrics", "");
        f0Var.g(map);
        final UsdkUsageCounter usdkUsageCounter = new UsdkUsageCounter();
        UsdkUsageCounter.a(challengeActivity, "sca.behavioralMetricsCaptured", new UsdkUsageCounter.BehavioralMetricsEvent(System.currentTimeMillis(), this.f26189f.f26073b, scaData.getIssuerId(), scaData.getAcsReferenceNumber(), challengeActivity.getResources().getResourceEntryName(R.id.challenge_edit_text)), new TypeToken<List<UsdkUsageCounter.BehavioralMetricsEvent>>() { // from class: com.usdk.android.UsdkUsageCounter.9
            public AnonymousClass9() {
            }
        });
        if (l0Var.f26228f == null) {
            l0Var.f26228f = new ArrayList();
        }
        l0Var.f26228f.add(f0Var);
    }

    public final void e(Boolean bool) {
        Log.d("h", "User submitted nothing");
        ChallengeActivity challengeActivity = this.f26184a;
        challengeActivity.getClass();
        challengeActivity.runOnUiThread(new RunnableC2659f(challengeActivity));
        l0 l0VarA = l0.a(this.f26189f);
        l0VarA.f26235m = "Y";
        if (bool != null) {
            l0VarA.f26237o = bool.booleanValue() ? "Y" : "N";
        }
        ScaData scaDataA = m().a();
        if (scaDataA != null && scaDataA.getMethods().contains("BEHAVIORAL_METRICS")) {
            b(scaDataA, l0VarA);
        }
        C2670q.a(l0VarA, this.f26188e);
    }

    public final void f(String str, ErrorComponent errorComponent, String str2, String str3, MessageType messageType) {
        Intent intent = new Intent("challengesFinished");
        intent.putExtra("result", TransactionResult.PROTOCOL_ERROR.toString());
        intent.putExtra("error_code", str);
        intent.putExtra("error_component", errorComponent.getHumanReadableValue());
        intent.putExtra("msg", str2);
        intent.putExtra("detail", str3);
        if (messageType != null) {
            intent.putExtra("error_message_type", messageType.getValue());
        }
        p112h1.a.a(this.f26185b).c(intent);
        ChallengeActivity challengeActivity = this.f26184a;
        if (challengeActivity != null) {
            challengeActivity.finish();
        }
    }

    public final void g() {
        L l9 = this.f26189f;
        Log.d("h", "User canceled challenging");
        try {
            ChallengeActivity challengeActivity = this.f26184a;
            challengeActivity.getClass();
            challengeActivity.runOnUiThread(new RunnableC2659f(challengeActivity));
            l0 l0VarA = l0.a(l9);
            l0VarA.f26229g = ChallengeCancelEnumeration.CANCEL_BY_CARDHOLDER.getValue();
            ScaData scaDataA = m().a();
            if (scaDataA != null && scaDataA.getMethods().contains("BEHAVIORAL_METRICS")) {
                b(scaDataA, l0VarA);
            }
            C2670q.a(l0VarA, new a());
        } catch (Exception e10) {
            Log.e("h", "Error when user cancelled challenging: ", e10);
            Error error = Error.GENERIC_SDK_ERROR;
            i(error.getCode(), error.getDescription());
            C2670q.b(s0.a(l9, error, e10.getMessage()));
        }
    }

    public final void h(C2669p c2669p) {
        L l9 = this.f26189f;
        if (l9.f26081j == null) {
            c2669p.getClass();
            C2655b c2655b = C2669p.f26258U;
            if (c2655b != null) {
                l9.f26081j = c2655b;
            }
        }
        if (l9.f26082k == null) {
            c2669p.getClass();
            C2655b c2655b2 = C2669p.f26259V;
            if (c2655b2 != null) {
                l9.f26082k = c2655b2;
            }
        }
    }

    public final void i(String str, String str2) {
        Intent intent = new Intent("challengesFinished");
        intent.putExtra("result", TransactionResult.RUNTIME_ERROR.toString());
        intent.putExtra("error_code", str);
        intent.putExtra("msg", str2);
        p112h1.a.a(this.f26185b).c(intent);
        ChallengeActivity challengeActivity = this.f26184a;
        if (challengeActivity != null) {
            challengeActivity.finish();
        }
    }

    public final void k(C2669p c2669p) throws N {
        c0 c2671s;
        L l9 = this.f26189f;
        if (l9.f26075d < System.currentTimeMillis()) {
            this.f26190g.b();
            return;
        }
        int i10 = l9.f26078g;
        int iIntValue = c2669p.f26288q.intValue();
        Activity activity = this.f26185b;
        if (i10 != iIntValue && (activity.getIntent().getData() == null || TextUtils.isEmpty(activity.getIntent().getData().getAuthority()))) {
            throw new N();
        }
        l9.f26078g++;
        l(c2669p);
        ChallengeCompletionIndicator challengeCompletionIndicator = c2669p.f26284m;
        ChallengeCompletionIndicator challengeCompletionIndicator2 = ChallengeCompletionIndicator.NOT_COMPLETED;
        ChallengeActivity challengeActivity = this.f26184a;
        if (challengeCompletionIndicator != challengeCompletionIndicator2) {
            Intent intent = new Intent("challengesFinished");
            intent.putExtra("result", (c2669p.f26286o == TransactionStatus.AUTHENTICATED ? TransactionResult.AUTHENTICATED : TransactionResult.NOT_AUTHENTICATED).toString());
            p112h1.a.a(activity).c(intent);
            if (challengeActivity != null) {
                challengeActivity.finish();
                return;
            }
            return;
        }
        if (l9.f26081j == null || l9.f26082k == null) {
            h(c2669p);
        }
        UIType uIType = c2669p.f26290s;
        if (uIType == UIType.TEXT) {
            c2671s = new C2678z();
        } else if (uIType == UIType.SINGLE_SELECT) {
            c2671s = new C2674v();
        } else if (uIType == UIType.MULTI_SELECT) {
            c2671s = new C2667n();
        } else {
            c2671s = uIType == UIType.OOB ? new C2671s() : new v0();
        }
        this.f26186c = c2671s;
        challengeActivity.getClass();
        Log.d("ChallengeActivity", "Opening fragment: ".concat(c2671s.getClass().getSimpleName()));
        androidx.fragment.app.t supportFragmentManager = challengeActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        C1464a c1464a = new C1464a(supportFragmentManager);
        c1464a.c(R.id.container, c2671s, null, 2);
        c1464a.f(false, true);
    }

    public final void l(C2669p c2669p) {
        ScaData scaData;
        L l9 = this.f26189f;
        l9.getClass();
        if (TextUtils.isEmpty(null) || TextUtils.isEmpty(c2669p.f26277R)) {
            return;
        }
        List list = (List) a0.f26128b.fromJson(c2669p.f26277R, new c(this).getType());
        m().getClass();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                scaData = null;
                break;
            }
            MessageExtension messageExtension = (MessageExtension) it.next();
            if (messageExtension.getName().equals("usdk.strong-customer-auth")) {
                Map<String, Object> data = messageExtension.getData();
                Gson gson = C2673u.f26324c;
                scaData = (ScaData) gson.fromJson(gson.toJson(data), ScaData.class);
                break;
            }
        }
        if (scaData != null) {
            Context context = m().f26326b;
            String str = a0.f26127a;
            String string = context.getSharedPreferences(str, 0).getString("bank_blacklist", null);
            if (scaData.getIssuerId() != null) {
                if (string == null || !string.contains(scaData.getIssuerId())) {
                    C2673u c2673uM = m();
                    String str2 = c2673uM.f26325a;
                    if (str2 == null) {
                        Log.d("O", "There is not card ID for saving SCA data");
                    } else {
                        c2673uM.f26326b.getSharedPreferences(str, 0).edit().putString("sca-data".concat(str2), C2673u.f26324c.toJson(scaData)).apply();
                    }
                    if (scaData.getMethods().contains("DEVICE_COOKIE")) {
                        final UsdkUsageCounter usdkUsageCounter = new UsdkUsageCounter();
                        UsdkUsageCounter.a(this.f26184a, "sca.deviceCookiePersisted", new UsdkUsageCounter.DeviceCookieEvent(System.currentTimeMillis(), l9.f26073b, scaData.getIssuerId(), scaData.getAcsReferenceNumber()), new TypeToken<List<UsdkUsageCounter.DeviceCookieEvent>>() { // from class: com.usdk.android.UsdkUsageCounter.7
                            public AnonymousClass7() {
                            }
                        });
                    }
                    scaData.getMethods().contains("WEBAUTHN");
                }
            }
        }
    }

    public final C2673u m() {
        if (this.f26193j == null) {
            this.f26189f.getClass();
            this.f26193j = new C2673u(this.f26184a, null);
        }
        return this.f26193j;
    }

    public final void n() {
        Log.d("h", "User requested resend challenge");
        ChallengeActivity challengeActivity = this.f26184a;
        challengeActivity.getClass();
        challengeActivity.runOnUiThread(new RunnableC2659f(challengeActivity));
        l0 l0VarA = l0.a(this.f26189f);
        l0VarA.f26234l = "Y";
        Boolean boolK = this.f26186c.k();
        if (boolK != null) {
            l0VarA.f26237o = boolK.booleanValue() ? "Y" : "N";
        }
        ScaData scaDataA = m().a();
        if (scaDataA != null && scaDataA.getMethods().contains("BEHAVIORAL_METRICS")) {
            b(scaDataA, l0VarA);
        }
        C2670q.a(l0VarA, this.f26188e);
    }
}
