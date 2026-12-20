package com.usdk.android;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.citymarket.nuevaapp.R;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.usdk.android.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2674v extends c0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public RadioGroup f26333y;

    /* JADX INFO: renamed from: com.usdk.android.v$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C2674v c2674v = C2674v.this;
            RadioGroup radioGroup = c2674v.f26333y;
            RadioButton radioButton = (RadioButton) radioGroup.findViewById(radioGroup.getCheckedRadioButtonId());
            Boolean boolK = c2674v.k();
            if (radioButton == null) {
                if (MessageVersion.V2_1_0 == c2674v.f26136b.f26085n) {
                    c2674v.j(c2674v.getString(R.string.threeds_no_choice_msg));
                    return;
                } else {
                    c2674v.f26137c.c(boolK);
                    return;
                }
            }
            k0.a aVar = c2674v.f26137c;
            c0.b bVar = new c0.b();
            bVar.f26162a = radioButton.getTag().toString();
            bVar.f26163b = boolK;
            aVar.b(bVar);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_three_ds_single_select, viewGroup, false);
        l(viewInflate);
        n();
        m(this.f26150p);
        m(this.f26152r);
        p();
        e();
        f(viewInflate);
        c0.g(viewInflate, getResources().getConfiguration());
        this.f26333y = (RadioGroup) viewInflate.findViewById(R.id.radio_group);
        LinkedHashMap<String, String> linkedHashMap = this.f26135a.f26274O;
        if (linkedHashMap != null) {
            for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
                RadioButton radioButton = new RadioButton(getContext());
                radioButton.setText(entry.getValue());
                radioButton.setId(Math.abs(entry.getKey().hashCode()));
                radioButton.setTag(entry.getKey());
                this.f26333y.addView(radioButton);
                this.f26140f.c();
            }
        }
        super.onCreateView(layoutInflater, viewGroup, bundle);
        a aVar = new a();
        this.f26150p.setOnClickListener(aVar);
        this.f26152r.setOnClickListener(aVar);
        return viewInflate;
    }
}
