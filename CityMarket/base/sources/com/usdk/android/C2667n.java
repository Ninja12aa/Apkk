package com.usdk.android;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import com.citymarket.nuevaapp.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.usdk.android.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2667n extends c0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList f26244y;

    /* JADX INFO: renamed from: com.usdk.android.n$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C2667n c2667n = C2667n.this;
            Boolean boolK = c2667n.k();
            ArrayList arrayList = new ArrayList();
            for (CheckBox checkBox : c2667n.f26244y) {
                if (checkBox.isChecked()) {
                    arrayList.add(checkBox.getTag().toString());
                }
            }
            if (arrayList.isEmpty()) {
                if (MessageVersion.V2_1_0 == c2667n.f26136b.f26085n) {
                    c2667n.j(c2667n.getString(R.string.threeds_no_choice_msg));
                    return;
                } else {
                    c2667n.f26137c.c(boolK);
                    return;
                }
            }
            k0.a aVar = c2667n.f26137c;
            c0.b bVar = new c0.b();
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb2.append((String) it.next());
                if (it.hasNext()) {
                    sb2.append(",");
                }
            }
            bVar.f26162a = sb2.toString();
            bVar.f26163b = boolK;
            aVar.b(bVar);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_three_ds_multi_select, viewGroup, false);
        l(viewInflate);
        n();
        m(this.f26150p);
        m(this.f26152r);
        p();
        e();
        f(viewInflate);
        c0.g(viewInflate, getResources().getConfiguration());
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.selection_container);
        this.f26244y = new ArrayList();
        LinkedHashMap<String, String> linkedHashMap = this.f26135a.f26274O;
        if (linkedHashMap != null) {
            for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
                CheckBox checkBox = new CheckBox(getContext());
                checkBox.setText(entry.getValue());
                checkBox.setId(Math.abs(entry.getKey().hashCode()));
                checkBox.setTag(entry.getKey());
                linearLayout.addView(checkBox);
                this.f26244y.add(checkBox);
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
