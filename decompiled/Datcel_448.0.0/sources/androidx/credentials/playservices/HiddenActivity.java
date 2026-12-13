package androidx.credentials.playservices;

import E0.x;
import F6.d;
import G3.a;
import J3.C0121y;
import O6.B;
import Y.c;
import Y7.b;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.f;
import com.google.android.gms.common.api.internal.AbstractC0562v;
import com.google.android.gms.common.api.j;
import com.google.android.gms.internal.p000authapi.zbag;
import com.google.android.gms.internal.p000authapi.zbaq;
import com.google.android.gms.tasks.OnFailureListener;
import kotlin.jvm.internal.k;
import o3.l;
import o3.r;
import o3.t;

/* loaded from: classes.dex */
public class HiddenActivity extends Activity {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f8861c = 0;

    /* renamed from: a, reason: collision with root package name */
    public ResultReceiver f8862a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f8863b;

    public final void a(ResultReceiver resultReceiver, String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", true);
        bundle.putString("EXCEPTION_TYPE", str);
        bundle.putString("EXCEPTION_MESSAGE", str2);
        resultReceiver.send(f.API_PRIORITY_OTHER, bundle);
        finish();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i9, int i10, Intent intent) {
        super.onActivityResult(i9, i10, intent);
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", false);
        bundle.putInt("ACTIVITY_REQUEST_CODE", i9);
        bundle.putParcelable("RESULT_DATA", intent);
        ResultReceiver resultReceiver = this.f8862a;
        if (resultReceiver != null) {
            resultReceiver.send(i10, bundle);
        }
        this.f8863b = false;
        finish();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        final int i9 = 2;
        final int i10 = 3;
        final int i11 = 1;
        super.onCreate(bundle);
        final int i12 = 0;
        overridePendingTransition(0, 0);
        String stringExtra = getIntent().getStringExtra("TYPE");
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra("RESULT_RECEIVER");
        this.f8862a = resultReceiver;
        if (resultReceiver == null) {
            finish();
        }
        if (bundle != null) {
            this.f8863b = bundle.getBoolean("androidx.credentials.playservices.AWAITING_RESULT", false);
        }
        if (this.f8863b) {
            return;
        }
        if (stringExtra != null) {
            switch (stringExtra.hashCode()) {
                case -441061071:
                    if (stringExtra.equals("BEGIN_SIGN_IN")) {
                        o3.f fVar = (o3.f) getIntent().getParcelableExtra("REQUEST_TYPE");
                        if ((fVar != null ? new zbaq((Activity) this, new t()).beginSignIn(fVar).addOnSuccessListener(new d(new c(this, getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1), 0), 5)).addOnFailureListener(new OnFailureListener(this) { // from class: Y.b

                            /* renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ HiddenActivity f7644b;

                            {
                                this.f7644b = this;
                            }

                            @Override // com.google.android.gms.tasks.OnFailureListener
                            public final void onFailure(Exception e9) {
                                String str = "CREATE_UNKNOWN";
                                String str2 = "GET_NO_CREDENTIALS";
                                HiddenActivity this$0 = this.f7644b;
                                switch (i10) {
                                    case 0:
                                        int i13 = HiddenActivity.f8861c;
                                        k.f(this$0, "this$0");
                                        k.f(e9, "e");
                                        if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                            str = "CREATE_INTERRUPTED";
                                        }
                                        ResultReceiver resultReceiver2 = this$0.f8862a;
                                        k.c(resultReceiver2);
                                        this$0.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + e9.getMessage());
                                        break;
                                    case 1:
                                        int i14 = HiddenActivity.f8861c;
                                        k.f(this$0, "this$0");
                                        k.f(e9, "e");
                                        if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                            str = "CREATE_INTERRUPTED";
                                        }
                                        ResultReceiver resultReceiver3 = this$0.f8862a;
                                        k.c(resultReceiver3);
                                        this$0.a(resultReceiver3, str, "During save password, found password failure response from one tap " + e9.getMessage());
                                        break;
                                    case 2:
                                        int i15 = HiddenActivity.f8861c;
                                        k.f(this$0, "this$0");
                                        k.f(e9, "e");
                                        if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                            str2 = "GET_INTERRUPTED";
                                        }
                                        ResultReceiver resultReceiver4 = this$0.f8862a;
                                        k.c(resultReceiver4);
                                        this$0.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + e9.getMessage());
                                        break;
                                    default:
                                        int i16 = HiddenActivity.f8861c;
                                        k.f(this$0, "this$0");
                                        k.f(e9, "e");
                                        if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                            str2 = "GET_INTERRUPTED";
                                        }
                                        ResultReceiver resultReceiver5 = this$0.f8862a;
                                        k.c(resultReceiver5);
                                        this$0.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + e9.getMessage());
                                        break;
                                }
                            }
                        }) : null) == null) {
                            Log.i("HiddenActivity", "During begin sign in, params is null, nothing to launch for begin sign in");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 15545322:
                    if (stringExtra.equals("CREATE_PUBLIC_KEY_CREDENTIAL")) {
                        C0121y c0121y = (C0121y) getIntent().getParcelableExtra("REQUEST_TYPE");
                        int intExtra = getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1);
                        if (c0121y != null) {
                            int i13 = a.f2433a;
                            I3.a aVar = new I3.a(this, I3.a.f3247a, e.m, new b(5));
                            B a2 = AbstractC0562v.a();
                            a2.f5048d = new x(aVar, c0121y);
                            a2.f5046b = 5407;
                            r7 = aVar.doRead(a2.a()).addOnSuccessListener(new d(new c(this, intExtra, 2), 2)).addOnFailureListener(new OnFailureListener(this) { // from class: Y.b

                                /* renamed from: b, reason: collision with root package name */
                                public final /* synthetic */ HiddenActivity f7644b;

                                {
                                    this.f7644b = this;
                                }

                                @Override // com.google.android.gms.tasks.OnFailureListener
                                public final void onFailure(Exception e9) {
                                    String str = "CREATE_UNKNOWN";
                                    String str2 = "GET_NO_CREDENTIALS";
                                    HiddenActivity this$0 = this.f7644b;
                                    switch (i12) {
                                        case 0:
                                            int i132 = HiddenActivity.f8861c;
                                            k.f(this$0, "this$0");
                                            k.f(e9, "e");
                                            if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver2 = this$0.f8862a;
                                            k.c(resultReceiver2);
                                            this$0.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + e9.getMessage());
                                            break;
                                        case 1:
                                            int i14 = HiddenActivity.f8861c;
                                            k.f(this$0, "this$0");
                                            k.f(e9, "e");
                                            if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                                str = "CREATE_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver3 = this$0.f8862a;
                                            k.c(resultReceiver3);
                                            this$0.a(resultReceiver3, str, "During save password, found password failure response from one tap " + e9.getMessage());
                                            break;
                                        case 2:
                                            int i15 = HiddenActivity.f8861c;
                                            k.f(this$0, "this$0");
                                            k.f(e9, "e");
                                            if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver4 = this$0.f8862a;
                                            k.c(resultReceiver4);
                                            this$0.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + e9.getMessage());
                                            break;
                                        default:
                                            int i16 = HiddenActivity.f8861c;
                                            k.f(this$0, "this$0");
                                            k.f(e9, "e");
                                            if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                                str2 = "GET_INTERRUPTED";
                                            }
                                            ResultReceiver resultReceiver5 = this$0.f8862a;
                                            k.c(resultReceiver5);
                                            this$0.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + e9.getMessage());
                                            break;
                                    }
                                }
                            });
                        }
                        if (r7 == null) {
                            Log.w("HiddenActivity", "During create public key credential, request is null, so nothing to launch for public key credentials");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 1246634622:
                    if (stringExtra.equals("CREATE_PASSWORD")) {
                        l lVar = (l) getIntent().getParcelableExtra("REQUEST_TYPE");
                        if ((lVar != null ? new zbag((Activity) this, new r()).savePassword(lVar).addOnSuccessListener(new d(new c(this, getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1), 1), 3)).addOnFailureListener(new OnFailureListener(this) { // from class: Y.b

                            /* renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ HiddenActivity f7644b;

                            {
                                this.f7644b = this;
                            }

                            @Override // com.google.android.gms.tasks.OnFailureListener
                            public final void onFailure(Exception e9) {
                                String str = "CREATE_UNKNOWN";
                                String str2 = "GET_NO_CREDENTIALS";
                                HiddenActivity this$0 = this.f7644b;
                                switch (i11) {
                                    case 0:
                                        int i132 = HiddenActivity.f8861c;
                                        k.f(this$0, "this$0");
                                        k.f(e9, "e");
                                        if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                            str = "CREATE_INTERRUPTED";
                                        }
                                        ResultReceiver resultReceiver2 = this$0.f8862a;
                                        k.c(resultReceiver2);
                                        this$0.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + e9.getMessage());
                                        break;
                                    case 1:
                                        int i14 = HiddenActivity.f8861c;
                                        k.f(this$0, "this$0");
                                        k.f(e9, "e");
                                        if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                            str = "CREATE_INTERRUPTED";
                                        }
                                        ResultReceiver resultReceiver3 = this$0.f8862a;
                                        k.c(resultReceiver3);
                                        this$0.a(resultReceiver3, str, "During save password, found password failure response from one tap " + e9.getMessage());
                                        break;
                                    case 2:
                                        int i15 = HiddenActivity.f8861c;
                                        k.f(this$0, "this$0");
                                        k.f(e9, "e");
                                        if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                            str2 = "GET_INTERRUPTED";
                                        }
                                        ResultReceiver resultReceiver4 = this$0.f8862a;
                                        k.c(resultReceiver4);
                                        this$0.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + e9.getMessage());
                                        break;
                                    default:
                                        int i16 = HiddenActivity.f8861c;
                                        k.f(this$0, "this$0");
                                        k.f(e9, "e");
                                        if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                            str2 = "GET_INTERRUPTED";
                                        }
                                        ResultReceiver resultReceiver5 = this$0.f8862a;
                                        k.c(resultReceiver5);
                                        this$0.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + e9.getMessage());
                                        break;
                                }
                            }
                        }) : null) == null) {
                            Log.i("HiddenActivity", "During save password, params is null, nothing to launch for create password");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
                case 1980564212:
                    if (stringExtra.equals("SIGN_IN_INTENT")) {
                        o3.j jVar = (o3.j) getIntent().getParcelableExtra("REQUEST_TYPE");
                        if ((jVar != null ? new zbaq((Activity) this, new t()).getSignInIntent(jVar).addOnSuccessListener(new d(new c(this, getIntent().getIntExtra("ACTIVITY_REQUEST_CODE", 1), 3), 4)).addOnFailureListener(new OnFailureListener(this) { // from class: Y.b

                            /* renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ HiddenActivity f7644b;

                            {
                                this.f7644b = this;
                            }

                            @Override // com.google.android.gms.tasks.OnFailureListener
                            public final void onFailure(Exception e9) {
                                String str = "CREATE_UNKNOWN";
                                String str2 = "GET_NO_CREDENTIALS";
                                HiddenActivity this$0 = this.f7644b;
                                switch (i9) {
                                    case 0:
                                        int i132 = HiddenActivity.f8861c;
                                        k.f(this$0, "this$0");
                                        k.f(e9, "e");
                                        if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                            str = "CREATE_INTERRUPTED";
                                        }
                                        ResultReceiver resultReceiver2 = this$0.f8862a;
                                        k.c(resultReceiver2);
                                        this$0.a(resultReceiver2, str, "During create public key credential, fido registration failure: " + e9.getMessage());
                                        break;
                                    case 1:
                                        int i14 = HiddenActivity.f8861c;
                                        k.f(this$0, "this$0");
                                        k.f(e9, "e");
                                        if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                            str = "CREATE_INTERRUPTED";
                                        }
                                        ResultReceiver resultReceiver3 = this$0.f8862a;
                                        k.c(resultReceiver3);
                                        this$0.a(resultReceiver3, str, "During save password, found password failure response from one tap " + e9.getMessage());
                                        break;
                                    case 2:
                                        int i15 = HiddenActivity.f8861c;
                                        k.f(this$0, "this$0");
                                        k.f(e9, "e");
                                        if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                            str2 = "GET_INTERRUPTED";
                                        }
                                        ResultReceiver resultReceiver4 = this$0.f8862a;
                                        k.c(resultReceiver4);
                                        this$0.a(resultReceiver4, str2, "During get sign-in intent, failure response from one tap: " + e9.getMessage());
                                        break;
                                    default:
                                        int i16 = HiddenActivity.f8861c;
                                        k.f(this$0, "this$0");
                                        k.f(e9, "e");
                                        if ((e9 instanceof j) && Z.a.f8100a.contains(Integer.valueOf(((j) e9).getStatusCode()))) {
                                            str2 = "GET_INTERRUPTED";
                                        }
                                        ResultReceiver resultReceiver5 = this$0.f8862a;
                                        k.c(resultReceiver5);
                                        this$0.a(resultReceiver5, str2, "During begin sign in, failure response from one tap: " + e9.getMessage());
                                        break;
                                }
                            }
                        }) : null) == null) {
                            Log.i("HiddenActivity", "During get sign-in intent, params is null, nothing to launch for get sign-in intent");
                            finish();
                            return;
                        }
                        return;
                    }
                    break;
            }
        }
        Log.w("HiddenActivity", "Activity handed an unsupported type");
        finish();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        k.f(outState, "outState");
        outState.putBoolean("androidx.credentials.playservices.AWAITING_RESULT", this.f8863b);
        super.onSaveInstanceState(outState);
    }
}
