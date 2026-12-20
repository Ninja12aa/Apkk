package com.usdk.android;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.citymarket.nuevaapp.R;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.emvco.threeds.core.ui.ButtonType;

/* JADX INFO: renamed from: com.usdk.android.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2671s extends c0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public View f26305A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f26306B = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public String f26307C;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Button f26308y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Button f26309z;

    /* JADX INFO: renamed from: com.usdk.android.s$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Log.d("L", "Continue button has been pressed");
            C2671s c2671s = C2671s.this;
            Boolean boolK = c2671s.k();
            k0.a aVar = c2671s.f26137c;
            c0.b bVar = new c0.b();
            bVar.f26163b = boolK;
            bVar.f26165d = HiAnalyticsConstant.KeyAndValue.NUMBER_01;
            aVar.b(bVar);
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.s$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C2671s c2671s = C2671s.this;
            Log.d("L", "oobApp button has been pressed");
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(c2671s.f26307C));
                intent.addFlags(268435456);
                Log.d("L", "Opening app: " + c2671s.f26307C);
                c2671s.startActivity(intent);
            } catch (Exception e10) {
                Log.e("L", "It is impossible to open URL: " + c2671s.f26307C, e10);
                Boolean boolK = c2671s.k();
                k0.a aVar = c2671s.f26137c;
                c0.b bVar = new c0.b();
                bVar.f26163b = boolK;
                bVar.f26165d = HiAnalyticsConstant.KeyAndValue.NUMBER_01;
                bVar.f26164c = HiAnalyticsConstant.KeyAndValue.NUMBER_01;
                aVar.b(bVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0069  */
    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String strC;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_three_ds_oob, viewGroup, false);
        this.f26305A = viewInflate.findViewById(R.id.challenge_info_text_part);
        l(viewInflate);
        n();
        p();
        e();
        f(viewInflate);
        this.f26308y = (Button) viewInflate.findViewById(R.id.continue_btn);
        S s10 = this.f26140f;
        ButtonType buttonType = ButtonType.CONTINUE;
        s10.b(buttonType);
        this.f26308y.setText(this.f26135a.f26267H);
        this.f26309z = (Button) viewInflate.findViewById(R.id.app_label_btn);
        MessageVersion messageVersion = this.f26136b.f26085n;
        MessageVersion messageVersion2 = MessageVersion.V2_3_0;
        if (messageVersion.compareTo(messageVersion2) < 0) {
            strC = null;
        } else {
            String str = this.f26135a.f26266G;
            if (str == null) {
                str = "";
            }
            if (TextUtils.isEmpty(str)) {
                strC = null;
            } else {
                strC = this.f26135a.f26266G;
                if (strC == null) {
                    strC = "";
                }
            }
        }
        MessageVersion messageVersion3 = this.f26136b.f26085n;
        MessageVersion messageVersion4 = MessageVersion.V2_2_0;
        if (messageVersion3 == messageVersion4 && this.f26135a.f() != null && !TextUtils.isEmpty(this.f26135a.f().c())) {
            strC = this.f26135a.f().c();
        }
        if (strC != null) {
            this.f26309z.setVisibility(0);
            this.f26140f.b(buttonType);
            this.f26309z.setText(strC);
        } else {
            this.f26308y.setVisibility(0);
        }
        if (this.f26136b.f26085n.compareTo(messageVersion2) >= 0 && !TextUtils.isEmpty(this.f26135a.f26268I)) {
            String str2 = this.f26135a.f26266G;
            this.f26307C = str2 != null ? str2 : "";
        }
        if (this.f26136b.f26085n == messageVersion4 && this.f26135a.f() != null && !TextUtils.isEmpty(this.f26135a.f().d())) {
            this.f26307C = this.f26135a.f().d();
        }
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f26308y.setOnClickListener(new a());
        this.f26309z.setOnClickListener(new b());
        if (bundle != null) {
            Log.d("L", "OOB state has been restored");
            this.f26306B = true;
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onResume() {
        super.onResume();
        if (!this.f26306B || this.f26136b.f26085n.compareTo(MessageVersion.V2_2_0) < 0) {
            return;
        }
        Log.d("L", "Automatically submitted OOB challenge");
        Boolean boolK = k();
        k0.a aVar = this.f26137c;
        c0.b bVar = new c0.b();
        bVar.f26163b = boolK;
        bVar.f26165d = "02";
        aVar.b(bVar);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onStop() {
        super.onStop();
        this.f26306B = true;
        if (this.f26136b.f26085n == MessageVersion.V2_1_0) {
            String str = this.f26135a.f26260A;
            if (str == null) {
                str = "";
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f26305A.setVisibility(8);
            this.f26148n.setVisibility(0);
        }
    }
}
