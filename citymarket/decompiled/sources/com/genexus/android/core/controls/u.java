package com.genexus.android.core.controls;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.SpinnerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class u extends androidx.appcompat.widget.a0 implements a1, AdapterView.OnItemSelectedListener {

    /* renamed from: j, reason: collision with root package name */
    private d5.c f7022j;

    /* renamed from: k, reason: collision with root package name */
    private k3.w f7023k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f7024l;

    /* renamed from: m, reason: collision with root package name */
    private List f7025m;

    public u(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        this.f7025m = null;
        this.f7022j = cVar;
        this.f7023k = wVar;
        this.f7024l = false;
        setOnItemSelectedListener(this);
    }

    private String j(String str) {
        List<e3.x> list = this.f7025m;
        if (list == null) {
            return "";
        }
        for (e3.x xVar : list) {
            if (str.equalsIgnoreCase(xVar.a())) {
                return xVar.b();
            }
        }
        return "";
    }

    private int k(String str) {
        List list = this.f7025m;
        if (list != null) {
            Iterator it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (str.equalsIgnoreCase(((e3.x) it.next()).b())) {
                    return i10;
                }
                i10++;
            }
        }
        return 0;
    }

    @Override // com.genexus.android.core.controls.a1
    public k3.w getDefinition() {
        return this.f7023k;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return (String) getTag();
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        String str = (String) getSelectedItem();
        return str != null ? j(str) : "";
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return new GxTextView(getContext(), this.f7023k);
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return isEnabled();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
        d5.c cVar = this.f7022j;
        if (cVar != null) {
            cVar.x(this, this.f7024l);
        }
        this.f7024l = true;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }

    @Override // com.genexus.android.core.controls.a1
    public void setComboValues(List<? extends e3.x> list) {
        this.f7025m = list;
        ArrayList arrayList = new ArrayList();
        Iterator<? extends e3.x> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a());
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(getContext(), R.layout.simple_spinner_item, arrayList);
        arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        setAdapter((SpinnerAdapter) arrayAdapter);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        if (((ArrayAdapter) getAdapter()) != null && getCount() > 0) {
            int selectedItemPosition = getSelectedItemPosition();
            int k10 = k(str);
            if (k10 == -1) {
                k10 = 0;
            }
            if (k10 == selectedItemPosition) {
                return;
            }
            this.f7024l = false;
            setSelection(k10);
        }
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }
}
