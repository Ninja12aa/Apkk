package com.usdk.android;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.citymarket.nuevaapp.R;
import java.util.concurrent.TimeUnit;
import okio.Segment;
import org.emvco.threeds.core.ui.ButtonType;
import p107gc.C2736g;
import p107gc.C2820u0;

/* JADX INFO: loaded from: classes3.dex */
public class ChallengeActivity extends U {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final long f26040z = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Button f26041v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public k0 f26042w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C2736g f26043x = new C2736g(this);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C2820u0 f26044y;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChallengeActivity.this.f26042w.g();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ChallengeActivity challengeActivity = ChallengeActivity.this;
            challengeActivity.findViewById(R.id.progress_bar).setVisibility(4);
            challengeActivity.getWindow().clearFlags(16);
        }
    }

    public final void d() {
        long jCurrentTimeMillis = (this.f26042w.f26192i + f26040z) - System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            jCurrentTimeMillis = 0;
        }
        new Handler(getMainLooper()).postDelayed(new b(), jCurrentTimeMillis);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.f26044y.getClass();
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // p079f.j, android.app.Activity
    public final void onBackPressed() {
        this.f26042w.g();
    }

    @Override // androidx.fragment.app.ActivityC1473j, p079f.j, p238p0.ActivityC3155l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Log.d("ChallengeActivity", "Challenge activity onCreate called");
        this.f26044y = new C2820u0(getApplicationContext(), (ViewGroup) getWindow().getDecorView().findViewById(android.R.id.content), true);
        getSupportActionBar().r();
        L l9 = (L) (bundle == null ? getIntent().getExtras().get("transactionContext") : bundle.get("transactionContext"));
        if (l9.f26087p != null) {
            getSupportActionBar().l(new ColorDrawable(l9.f26087p.intValue()));
        }
        if (l9.f26089r != null) {
            Window window = getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(l9.f26089r.intValue());
        }
        l9.f26083l = new S(this, l9.f26074c);
        if (l9.f26084m) {
            getWindow().setFlags(Segment.SIZE, Segment.SIZE);
        }
        this.f26042w = new k0(this, l9);
        l9.f26083l.getClass();
        l9.f26083l.a(this);
        if (bundle == null) {
            super.onCreate(bundle);
            k0 k0Var = this.f26042w;
            L l10 = k0Var.f26189f;
            Log.d("h", "Continue challenging");
            try {
                M mB = M.b(l10.f26086o, "application/jose; charset=UTF-8", l10);
                k0Var.f26191h = mB;
                k0Var.k((C2669p) mB);
            } catch (Exception e10) {
                Log.e("h", "Unable to continue challenge: ", e10);
                Error error = Error.GENERIC_SDK_ERROR;
                k0Var.i(error.getCode(), error.getDescription());
                C2670q.b(s0.a(l10, error, e10.getMessage()));
            }
        } else {
            k0 k0Var2 = this.f26042w;
            k0Var2.getClass();
            Log.d("h", "Restore challenging");
            ChallengeActivity challengeActivity = k0Var2.f26184a;
            boolean zC = p112h1.a.a(challengeActivity).c(new Intent("checkState"));
            L l11 = k0Var2.f26189f;
            if (zC) {
                try {
                    M mB2 = M.b(l11.f26086o, "application/jose; charset=UTF-8", l11);
                    k0Var2.f26191h = mB2;
                    if (l11.f26081j == null || l11.f26082k == null) {
                        k0Var2.h((C2669p) mB2);
                    }
                } catch (Exception e11) {
                    Log.e("h", "Unable to restore challenge: ", e11);
                    Error error2 = Error.GENERIC_SDK_ERROR;
                    k0Var2.i(error2.getCode(), error2.getDescription());
                    C2670q.b(s0.a(l11, error2, e11.getMessage()));
                    bundle = null;
                }
                super.onCreate(bundle);
            } else {
                C2670q.b(s0.a(l11, Error.TRANSIENT_SYSTEM_FAILURE, challengeActivity.getString(R.string.msg_app_lost_state)));
                Log.e("h", "Transaction state has been lost so there is not ability to continue transaction.");
                challengeActivity.k(l11.f26072a.f6640a);
            }
            bundle = null;
            super.onCreate(bundle);
        }
        this.f26043x.getClass();
        setContentView(R.layout.activity_three_ds_challenge);
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        getMenuInflater().inflate(R.menu.three_ds_cancel_menu, menu);
        Button button = (Button) menu.findItem(R.id.cancel_menu_btn).getActionView();
        this.f26041v = button;
        button.setText(R.string.cancel_btn);
        this.f26041v.setBackgroundColor(0);
        this.f26041v.setTextColor(((TextView) ((Toolbar) findViewById(R.id.action_bar)).getChildAt(0)).getCurrentTextColor());
        L l9 = this.f26042w.f26189f;
        if (l9.f26088q != null) {
            ((TextView) ((Toolbar) findViewById(R.id.action_bar)).getChildAt(0)).setTextColor(l9.f26088q.intValue());
            this.f26041v.setTextColor(l9.f26088q.intValue());
        }
        l9.f26083l.b(ButtonType.CANCEL);
        l9.f26083l.a(this);
        this.f26041v.setOnClickListener(new a());
        return true;
    }

    @Override // p158k.d, androidx.fragment.app.ActivityC1473j, android.app.Activity
    public final void onDestroy() {
        this.f26043x.getClass();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.ActivityC1473j, android.app.Activity
    public final void onPause() {
        this.f26043x.getClass();
        this.f26044y.getClass();
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        this.f26043x.getClass();
    }

    @Override // androidx.fragment.app.ActivityC1473j, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f26043x.getClass();
        this.f26044y.getClass();
    }

    @Override // p079f.j, p238p0.ActivityC3155l, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable("transactionContext", this.f26042w.f26189f);
    }

    @Override // p158k.d, androidx.fragment.app.ActivityC1473j, android.app.Activity
    public final void onStop() {
        this.f26043x.getClass();
        super.onStop();
    }
}
