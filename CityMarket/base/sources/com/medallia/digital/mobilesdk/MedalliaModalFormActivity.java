package com.medallia.digital.mobilesdk;

import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.TextView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class MedalliaModalFormActivity extends AbstractActivityC2525f2 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f24038r = 30;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ImageView f24039s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f24040t;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        e();
    }

    private void q() {
        this.f24039s.setOnClickListener(new View.OnClickListener() { // from class: com.medallia.digital.mobilesdk.x4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f25432a.a(view);
            }
        });
    }

    private void r() {
        O2 o10;
        this.f24712k.setText(this.f24702a.getTitle());
        m();
        String titleTextColor = this.f24702a.getTitleTextColor();
        String titleBackgroundColor = this.f24702a.getTitleBackgroundColor();
        try {
            if (this.f24702a.isDarkModeEnabled() && (o10 = this.f24711j) != null) {
                titleBackgroundColor = o10.b().b();
                titleTextColor = this.f24711j.c().b();
            }
        } catch (Exception unused) {
            J1.f("Error on set title text and background dark mode color");
        }
        if (!TextUtils.isEmpty(titleTextColor)) {
            try {
                this.f24712k.setTextColor(Color.parseColor(titleTextColor));
                this.f24039s.setColorFilter(Color.parseColor(titleTextColor), PorterDuff.Mode.SRC_IN);
            } catch (Exception unused2) {
                J1.f("Error on set title text color");
            }
        }
        if (TextUtils.isEmpty(titleBackgroundColor)) {
            return;
        }
        try {
            int color = Color.parseColor(titleBackgroundColor);
            this.f24712k.setBackgroundColor(color);
            this.f24040t.setBackgroundColor(color);
        } catch (Exception unused3) {
            J1.f("Error on set title background color");
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, com.medallia.digital.mobilesdk.MedalliaWebView.e
    public /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, com.medallia.digital.mobilesdk.MedalliaWebView.e
    public /* bridge */ /* synthetic */ void b() {
        super.b();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, android.app.Activity, android.view.Window.Callback
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2
    public View f() {
        return findViewById(R.id.medallia_modal_root_view);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, android.app.Activity
    public /* bridge */ /* synthetic */ void finish() {
        super.finish();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2
    public int g() {
        return 30;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2
    public void j() {
        setContentView(R.layout.medallia_activity_modal_form);
        this.f24039s = (ImageView) findViewById(R.id.medallia_modal_close_button);
        this.f24712k = (TextView) findViewById(R.id.medallia_modal_form_title);
        this.f24040t = findViewById(R.id.medallia_delimiter);
        this.f24039s.setContentDescription(p());
        r();
        q();
    }

    @Override // com.medallia.digital.mobilesdk.N0
    public void mediaCaptureResult(String str) {
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, p079f.j, android.app.Activity
    public /* bridge */ /* synthetic */ void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, com.medallia.digital.mobilesdk.N0
    public /* bridge */ /* synthetic */ void onClose() {
        super.onClose();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, p158k.d, p079f.j, android.app.Activity, android.content.ComponentCallbacks
    public /* bridge */ /* synthetic */ void onConfigurationChanged(@NotNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, p158k.d, androidx.fragment.app.ActivityC1473j, android.app.Activity
    public /* bridge */ /* synthetic */ void onDestroy() {
        super.onDestroy();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, p158k.d, android.app.Activity, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyDown(int i10, KeyEvent keyEvent) {
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, com.medallia.digital.mobilesdk.N0
    public /* bridge */ /* synthetic */ void onReady() {
        super.onReady();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractActivityC2525f2, androidx.fragment.app.ActivityC1473j, p079f.j, android.app.Activity
    public /* bridge */ /* synthetic */ void onRequestPermissionsResult(int i10, @NotNull String[] strArr, @NotNull int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    public String p() {
        H1 localization;
        String string = getString(R.string.close);
        try {
            O0 o10 = this.f24702a;
            if (o10 != null && o10.getCloseOrBackWcagString() != null && !this.f24702a.getCloseOrBackWcagString().isEmpty()) {
                return this.f24702a.getCloseOrBackWcagString();
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) getSystemService("accessibility");
            if (accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (localization = V.c().a().getLocalization()) != null) {
                ResourceContract resourceContractF = localization.f();
                String strA = G1.e().a(resourceContractF != null ? resourceContractF.getLocalUrl() : null, this.f24702a.getFormLanguage(), G1.c.CLOSE, (G1.a) null);
                if (!TextUtils.isEmpty(strA)) {
                    return strA;
                }
            }
            return string;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return string;
        }
    }
}
