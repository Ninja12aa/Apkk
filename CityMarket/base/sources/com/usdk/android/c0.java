package com.usdk.android;

import android.app.AlertDialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.ComponentCallbacksC1470g;
import com.citymarket.nuevaapp.R;
import java.util.ArrayList;
import org.emvco.threeds.core.ui.ButtonType;
import p107gc.G0;
import p107gc.N0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c0 extends ComponentCallbacksC1470g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2669p f26135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public L f26136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k0.a f26137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f26138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public K f26139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S f26140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f26141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f26142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f26143i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f26144j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f26145k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f26146l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f26147m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f26148n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public EditText f26149o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Button f26150p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Button f26151q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Button f26152r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Button f26153s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public CheckBox f26154t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View f26155u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View f26156v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public TextView f26157w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TextView f26158x;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f26159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextView f26160b;

        public a(TextView textView, TextView textView2) {
            this.f26159a = textView;
            this.f26160b = textView2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i10;
            TextView textView = this.f26159a;
            int visibility = textView.getVisibility();
            c0 c0Var = c0.this;
            TextView textView2 = this.f26160b;
            if (visibility == 8) {
                textView.setVisibility(0);
                i10 = R.string.up_arrow;
            } else {
                textView.setVisibility(8);
                i10 = R.string.down_arrow;
            }
            textView2.setText(c0Var.getString(i10));
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f26162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Boolean f26163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f26164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f26165d;
    }

    public static void g(View view, Configuration configuration) {
        if (configuration.orientation == 2) {
            view.findViewById(R.id.portrait_part).setVisibility(8);
            view.findViewById(R.id.landscape_part).setVisibility(0);
        } else {
            view.findViewById(R.id.portrait_part).setVisibility(0);
            view.findViewById(R.id.landscape_part).setVisibility(8);
        }
    }

    public static void i(TextView textView, String str) {
        if (textView != null) {
            if (TextUtils.isEmpty(str)) {
                textView.setVisibility(8);
            } else {
                textView.setText(str);
            }
        }
    }

    public final void e() {
        S s10;
        ButtonType buttonType;
        for (View view : this.f26138d) {
            if (view instanceof Button) {
                if ("SUBMIT_BUTTON".equals(view.getTag())) {
                    s10 = this.f26140f;
                    buttonType = ButtonType.SUBMIT;
                } else if ("RESEND_BUTTON".equals(view.getTag())) {
                    s10 = this.f26140f;
                    buttonType = ButtonType.RESEND;
                }
                s10.b(buttonType);
            } else if (view instanceof EditText) {
                Te.d dVar = this.f26140f.f26105c;
                if (dVar != null && (dVar instanceof N0)) {
                }
            } else if (!(view instanceof TextView)) {
                Log.w("3DSv2SDK", "UICustomization does not support " + view.getClass() + " type!");
            } else if ("HEADER_LABEL".equals(view.getTag())) {
                Te.c cVar = this.f26140f.f26104b;
                if (cVar != null && (cVar instanceof G0)) {
                }
            } else {
                this.f26140f.c();
            }
        }
        if (this.f26154t != null) {
            this.f26140f.c();
        }
    }

    public final void f(View view) {
        C2655b c2655b = this.f26136b.f26081j;
        if (c2655b != null && c2655b.f26130b != null) {
            ((ImageView) view.findViewById(R.id.issuer_img)).setImageBitmap(this.f26136b.f26081j.f26130b);
        }
        C2655b c2655b2 = this.f26136b.f26082k;
        if (c2655b2 == null || c2655b2.f26130b == null) {
            return;
        }
        ((ImageView) view.findViewById(R.id.payment_system_img)).setImageBitmap(this.f26136b.f26082k.f26130b);
    }

    public final void h(View view, TextView textView, TextView textView2, TextView textView3) {
        if (textView.getVisibility() != 0 || TextUtils.isEmpty(textView2.getText())) {
            view.setVisibility(8);
        } else {
            view.setOnClickListener(new a(textView2, textView3));
        }
    }

    public final void j(String str) {
        AlertDialog.Builder message = new AlertDialog.Builder(getActivity()).setMessage(str);
        message.setPositiveButton(getString(R.string.threeds_ok_label), new b0(this));
        message.create();
        message.show();
    }

    public final Boolean k() {
        if (this.f26154t.getVisibility() == 0) {
            return Boolean.valueOf(this.f26154t.isChecked());
        }
        return null;
    }

    public final void l(View view) {
        TextView textView = (TextView) view.findViewById(R.id.info_header);
        this.f26141g = textView;
        if (textView != null) {
            textView.setTag("HEADER_LABEL");
        }
        o(this.f26141g);
        ImageView imageView = (ImageView) view.findViewById(R.id.warning_icon);
        if (imageView != null && this.f26135a.f26292u == ChallengeInfoTextIndicator.DISPLAY) {
            imageView.setVisibility(0);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.info_text);
        this.f26142h = textView2;
        o(textView2);
        TextView textView3 = (TextView) view.findViewById(R.id.add_info_text);
        this.f26148n = textView3;
        if (textView3 != null) {
            if (this.f26136b.f26085n == MessageVersion.V2_1_0) {
                o(textView3);
            } else {
                textView3.setVisibility(8);
            }
        }
        TextView textView4 = (TextView) view.findViewById(R.id.info_label);
        this.f26143i = textView4;
        if (textView4 != null) {
            o(textView4);
        }
        TextView textView5 = (TextView) view.findViewById(R.id.why_info_label);
        this.f26144j = textView5;
        o(textView5);
        TextView textView6 = (TextView) view.findViewById(R.id.why_info_text);
        this.f26145k = textView6;
        o(textView6);
        TextView textView7 = (TextView) view.findViewById(R.id.expand_info_label);
        this.f26146l = textView7;
        o(textView7);
        TextView textView8 = (TextView) view.findViewById(R.id.expand_info_text);
        this.f26147m = textView8;
        o(textView8);
        EditText editText = (EditText) view.findViewById(R.id.challenge_edit_text);
        this.f26149o = editText;
        o(editText);
        Button button = (Button) view.findViewById(R.id.portrait_submit_btn);
        this.f26150p = button;
        if (button != null) {
            button.setTag("SUBMIT_BUTTON");
            o(this.f26150p);
        }
        Button button2 = (Button) view.findViewById(R.id.portrait_resend_btn);
        this.f26151q = button2;
        if (button2 != null) {
            button2.setTag("RESEND_BUTTON");
            o(this.f26151q);
        }
        Button button3 = (Button) view.findViewById(R.id.landscape_submit_btn);
        this.f26152r = button3;
        if (button3 != null) {
            button3.setTag("SUBMIT_BUTTON");
            o(this.f26152r);
        }
        Button button4 = (Button) view.findViewById(R.id.landscape_resend_btn);
        this.f26153s = button4;
        if (button4 != null) {
            button4.setTag("RESEND_BUTTON");
            o(this.f26153s);
        }
        this.f26154t = (CheckBox) view.findViewById(R.id.whitelisting_checkbox);
        this.f26155u = view.findViewById(R.id.why_info_label1_area);
        this.f26157w = (TextView) view.findViewById(R.id.why_info_label1_expandability_indicator);
        this.f26156v = view.findViewById(R.id.expand_info_label1_area);
        this.f26158x = (TextView) view.findViewById(R.id.expand_info_label1_expandability_indicator);
    }

    public final void m(Button button) {
        button.setText(this.f26135a.f26294w);
    }

    public final void n() {
        i(this.f26141g, this.f26135a.f26295x);
        TextView textView = this.f26143i;
        String str = this.f26135a.f26296y;
        if (str == null) {
            str = "";
        }
        i(textView, str);
        TextView textView2 = this.f26142h;
        String str2 = this.f26135a.f26297z;
        textView2.setText(str2 != null ? str2 : "");
    }

    public final void o(View view) {
        if (view != null) {
            this.f26138d.add(view);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if ((this instanceof v0) || (this instanceof C2671s)) {
            return;
        }
        g(getView(), configuration);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f26138d = new ArrayList();
        k0 k0Var = ((ChallengeActivity) getActivity()).f26042w;
        L l9 = k0Var.f26189f;
        this.f26136b = l9;
        C2669p c2669p = (C2669p) k0Var.f26191h;
        this.f26135a = c2669p;
        this.f26140f = l9.f26083l;
        c2669p.getClass();
        this.f26137c = k0Var.f26194k;
    }

    public final void p() {
        String str;
        TextView textView = this.f26148n;
        if (this.f26136b.f26085n == MessageVersion.V2_1_0) {
            str = this.f26135a.f26260A;
            if (str == null) {
                str = "";
            }
        } else {
            str = null;
        }
        i(textView, str);
        TextView textView2 = this.f26144j;
        String str2 = this.f26135a.f26261B;
        if (str2 == null) {
            str2 = "";
        }
        i(textView2, str2);
        TextView textView3 = this.f26145k;
        String str3 = this.f26135a.f26262C;
        if (str3 == null) {
            str3 = "";
        }
        i(textView3, str3);
        TextView textView4 = this.f26146l;
        String str4 = this.f26135a.f26264E;
        if (str4 == null) {
            str4 = "";
        }
        i(textView4, str4);
        TextView textView5 = this.f26147m;
        String str5 = this.f26135a.f26265F;
        i(textView5, str5 != null ? str5 : "");
        String str6 = this.f26135a.f26263D;
        i(this.f26154t, str6);
        if (TextUtils.isEmpty(str6)) {
            this.f26154t.setVisibility(8);
        }
        h(this.f26155u, this.f26144j, this.f26145k, this.f26157w);
        h(this.f26156v, this.f26146l, this.f26147m, this.f26158x);
    }
}
