package com.genexus.android.core.activities;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.c;
import com.genexus.android.core.controls.GxButton;
import com.genexus.android.core.controls.GxLinearLayout;
import com.genexus.android.core.controls.GxRadioGroupThemeable;
import com.genexus.android.core.controls.n;
import com.genexus.android.websockets.WebSocketClient;
import com.google.common.net.HttpHeaders;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import x2.h1;
import y3.f1;
import y3.v1;

/* loaded from: classes.dex */
public class FiltersActivity extends y implements AdapterView.OnItemClickListener, n.g, s4.m {
    private TextView F;
    private TextView G;
    private GxLinearLayout H;
    private GxLinearLayout I;
    private GxButton J;
    private GxButton K;
    private GxRadioGroupThemeable L;
    private h3.a M;
    private int N;
    private r3.b P;
    private com.genexus.android.core.controls.n Q;

    /* renamed from: r, reason: collision with root package name */
    private e3.b0 f6531r;

    /* renamed from: s, reason: collision with root package name */
    private int f6532s;

    /* renamed from: t, reason: collision with root package name */
    private s3.a f6533t;

    /* renamed from: v, reason: collision with root package name */
    private f3.b f6535v;

    /* renamed from: w, reason: collision with root package name */
    private k3.w f6536w;

    /* renamed from: x, reason: collision with root package name */
    private y2.c f6537x;

    /* renamed from: u, reason: collision with root package name */
    private e3.p0 f6534u = null;

    /* renamed from: y, reason: collision with root package name */
    private List f6538y = null;

    /* renamed from: z, reason: collision with root package name */
    private List f6539z = null;
    private List A = null;
    private List B = null;
    private List C = null;
    private List D = null;
    private List E = null;
    private List O = null;
    private final String R = WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED;
    private final String S = WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED;
    private final String T = "2";
    private final String U = "";
    private RadioGroup.OnCheckedChangeListener V = new b();
    private DialogInterface.OnClickListener W = new c();
    private final View.OnClickListener X = new d();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ListView listView = (ListView) FiltersActivity.this.findViewById(i2.t.f29100j);
            FiltersActivity.this.f6533t.o();
            FiltersActivity filtersActivity = FiltersActivity.this;
            filtersActivity.w0(listView, filtersActivity.f6533t, "");
        }
    }

    class b implements RadioGroup.OnCheckedChangeListener {
        b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i10) {
            RadioButton radioButton;
            int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
            if (checkedRadioButtonId == -1 || (radioButton = (RadioButton) FiltersActivity.this.findViewById(checkedRadioButtonId)) == null) {
                return;
            }
            FiltersActivity.this.N = radioGroup.indexOfChild(radioButton);
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            int indexOf = FiltersActivity.this.f6538y.indexOf(FiltersActivity.this.M);
            FiltersActivity filtersActivity = FiltersActivity.this;
            filtersActivity.E0(indexOf, i10 == 0 ? "" : (String) filtersActivity.O.get(i10));
            FiltersActivity.this.f6537x.notifyDataSetChanged();
            FiltersActivity.this.G0(indexOf, Integer.toString(i10));
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0108  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x015a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void a(List list, List list2, int i10, h3.a aVar) {
            String str;
            String str2;
            List list3;
            String str3;
            String str4;
            String str5;
            e3.h b10 = y3.f0.b(FiltersActivity.this.f6531r, aVar.getName());
            k3.w c10 = y3.f0.c(b10, FiltersActivity.this.f6531r.i());
            if (!c10.X0().equals("EnumCombo")) {
                if (c10.X0().equals("DateBox")) {
                    if (aVar.g().equalsIgnoreCase("Standard")) {
                        list3 = FiltersActivity.this.D;
                        str5 = (String) list3.get(i10);
                        str4 = "";
                    } else {
                        if (aVar.g().equalsIgnoreCase(HttpHeaders.RANGE)) {
                            String[] c11 = u3.g0.f34473r.c((String) FiltersActivity.this.D.get(i10), '&');
                            str = c11[0];
                            str2 = c11[1];
                            str3 = str;
                            str4 = str2;
                            str5 = "";
                        }
                        str5 = "";
                        str4 = str5;
                    }
                } else if (aVar.g().equalsIgnoreCase("Standard")) {
                    list3 = FiltersActivity.this.f6539z;
                    str5 = (String) list3.get(i10);
                    str4 = "";
                } else {
                    if (aVar.g().equalsIgnoreCase(HttpHeaders.RANGE)) {
                        str = (String) FiltersActivity.this.f6539z.get(i10);
                        str2 = (String) FiltersActivity.this.A.get(i10);
                        str3 = str;
                        str4 = str2;
                        str5 = "";
                    }
                    str5 = "";
                    str4 = str5;
                }
                if (!aVar.g().equalsIgnoreCase("Standard")) {
                    if (FiltersActivity.this.C.get(i10) == null) {
                        FiltersActivity.this.f6533t.r(aVar.getName(), str5);
                        return;
                    }
                    list.add(aVar.getName());
                    list2.add((String) FiltersActivity.this.f6539z.get(i10));
                    FiltersActivity.this.f6533t.r(aVar.getName(), FiltersActivity.this.C.get(i10));
                    return;
                }
                if (aVar.g().equalsIgnoreCase(HttpHeaders.RANGE)) {
                    if (FiltersActivity.this.C.get(i10) == null) {
                        FiltersActivity.this.f6533t.r(aVar.getName(), str3, str4);
                        return;
                    }
                    list.add(aVar.getName() + HttpHeaders.FROM);
                    list.add(aVar.getName() + "To");
                    String[] c12 = u3.g0.f34473r.c((String) FiltersActivity.this.C.get(i10), '&');
                    String[] c13 = u3.g0.f34473r.c(c12[0], '=');
                    String[] c14 = u3.g0.f34473r.c(c12[1], '=');
                    list2.add((String) FiltersActivity.this.f6539z.get(i10));
                    list2.add((String) FiltersActivity.this.A.get(i10));
                    if (c13.length == 1) {
                        FiltersActivity.this.f6533t.r(aVar.getName(), "", c14[1]);
                        return;
                    } else if (c14.length == 1) {
                        FiltersActivity.this.f6533t.r(aVar.getName(), c13[1], "");
                        return;
                    } else {
                        FiltersActivity.this.f6533t.r(aVar.getName(), c13[1], c14[1]);
                        return;
                    }
                }
                return;
            }
            if (b10.W()) {
                Iterator it = u3.g0.f34456a.getDefinition().l(b10.Q0().c()).m0().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str5 = "";
                        break;
                    }
                    e3.x xVar = (e3.x) it.next();
                    if (xVar.a().equalsIgnoreCase((String) FiltersActivity.this.f6539z.get(i10))) {
                        str5 = xVar.b();
                        break;
                    }
                }
                str4 = "";
            }
            str5 = "";
            str4 = str5;
            str3 = str4;
            if (!aVar.g().equalsIgnoreCase("Standard")) {
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FiltersActivity.this.f6533t.o();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i10 = 0;
            for (h3.a aVar : FiltersActivity.this.f6538y) {
                if (((String) FiltersActivity.this.f6539z.get(i10)).length() > 0 || ((String) FiltersActivity.this.A.get(i10)).length() > 0) {
                    a(arrayList, arrayList2, i10, aVar);
                }
                i10++;
            }
            String d10 = y3.f0.d(arrayList, arrayList2);
            if (FiltersActivity.this.f6531r.k().size() > 1) {
                FiltersActivity.this.f6533t.s(FiltersActivity.this.N);
            }
            Intent intent = new Intent();
            f1.m(intent, "GxUri", s3.a.class, FiltersActivity.this.f6533t);
            intent.putExtra("FiltersFK", d10);
            intent.putExtra("DataSourceId", FiltersActivity.this.f6532s);
            FiltersActivity.this.setResult(-1, intent);
            FiltersActivity.this.finish();
        }
    }

    private void A0(s3.a aVar) {
        if (this.f6531r.k().size() <= 1) {
            this.N = 0;
            this.I.setVisibility(8);
            this.F.setVisibility(8);
            this.G.setVisibility(8);
            return;
        }
        setTitle(getText(i2.w.f29186n));
        this.F.setVisibility(0);
        this.F.setText(getText(i2.w.f29184m));
        this.G.setVisibility(0);
        this.G.setText(getText(i2.w.H));
        this.E = new ArrayList();
        Iterator<E> it = this.f6531r.k().iterator();
        while (it.hasNext()) {
            this.E.add(((e3.m0) it.next()).getName());
        }
        this.N = 0;
        if (aVar.g() != null) {
            this.N = aVar.g().g();
        }
        t0();
    }

    private void B0(String str, String str2) {
        this.P.b(str, str2);
    }

    private void C0(Context context, int i10, CharSequence[] charSequenceArr, int i11, DialogInterface.OnClickListener onClickListener) {
        c.a aVar = new c.a(this);
        aVar.setTitle(getResources().getText(i10));
        aVar.setSingleChoiceItems(charSequenceArr, i11, onClickListener);
        aVar.create().show();
    }

    private void D0(int i10, String str, String str2) {
        E0(i10, str);
        G0(i10, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0(int i10, String str) {
        this.f6539z.remove(i10);
        this.f6539z.add(i10, str);
    }

    private void F0(int i10, String str) {
        this.A.remove(i10);
        this.A.add(i10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0(int i10, String str) {
        this.D.remove(i10);
        this.D.add(i10, str);
    }

    private h1 p() {
        return h1.a(this, this.f6535v);
    }

    private e3.p0 s0(e3.h hVar) {
        k3.w c10 = y3.f0.c(hVar, this.f6531r.g().a());
        this.f6536w = c10;
        e3.p0 j12 = c10.j1();
        this.f6534u = j12;
        if (j12 != null) {
            v1.c(p(), this.f6534u);
        }
        return this.f6534u;
    }

    private void t0() {
        CharSequence[] charSequenceArr = (CharSequence[]) this.E.toArray(new CharSequence[0]);
        int length = charSequenceArr.length;
        RadioButton[] radioButtonArr = new RadioButton[length];
        this.L.removeAllViews();
        for (int i10 = 0; i10 < length; i10++) {
            androidx.appcompat.widget.w wVar = new androidx.appcompat.widget.w(this);
            radioButtonArr[i10] = wVar;
            this.L.addView(wVar);
            radioButtonArr[i10].setText(charSequenceArr[i10]);
            if (i10 == this.N) {
                radioButtonArr[i10].setChecked(true);
            }
        }
        p3.j i11 = u3.g0.f34475t.i("TextBlock");
        if (i11 != null) {
            this.L.setThemeClass(i11);
        }
        this.L.setOnCheckedChangeListener(this.V);
    }

    private void u0(String str, String str2, String str3, String str4) {
        v0(str, str2, str3, null, str4);
    }

    private void v0(String str, String str2, String str3, String str4, String str5) {
        this.f6539z.add(str);
        this.A.add(str2);
        this.B.add(str3);
        this.C.add(str4);
        this.D.add(str5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ad A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void w0(ListView listView, s3.a aVar, String str) {
        String str2;
        String str3;
        String obj;
        k3.w c10;
        String d10;
        String valueOf;
        int size;
        this.f6538y = new ArrayList();
        this.f6539z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.D = new ArrayList();
        for (h3.a aVar2 : this.f6531r.getFilter().d()) {
            this.f6538y.add(aVar2);
            Object[] e10 = aVar.e(aVar2);
            if (e10 != null) {
                if (aVar2.g().equalsIgnoreCase("Standard")) {
                    str2 = e10[0].toString();
                    str3 = "";
                } else if (aVar2.g().equalsIgnoreCase(HttpHeaders.RANGE)) {
                    obj = e10[0].toString();
                    str3 = e10[1].toString();
                    str2 = "";
                    e3.h b10 = y3.f0.b(this.f6531r, aVar2.getName());
                    c10 = y3.f0.c(b10, this.f6531r.i());
                    if (c10.X0().equals("EnumCombo")) {
                        if (c10.X0().equals("Check Box")) {
                            d10 = aVar2.d();
                            valueOf = u3.g0.f34473r.g(str2) ? WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED : "2";
                            u0(str2, "", d10, valueOf);
                            break;
                            break;
                        }
                        if (c10.X0().equals("DateBox")) {
                            String T0 = c10.b1().T0();
                            if (aVar2.g().equalsIgnoreCase("Standard")) {
                                u3.a0 a0Var = u3.g0.f34473r;
                                u0(a0Var.E(a0Var.getDate(str2), T0), "", aVar2.d(), str2);
                            } else if (aVar2.g().equalsIgnoreCase(HttpHeaders.RANGE)) {
                                u3.a0 a0Var2 = u3.g0.f34473r;
                                String E = a0Var2.E(a0Var2.getDate(obj), T0);
                                u3.a0 a0Var3 = u3.g0.f34473r;
                                u0(E, a0Var3.E(a0Var3.getDate(str3), T0), aVar2.b() + "&" + aVar2.c(), obj + "&" + str3);
                            }
                        } else if (aVar2.g().equalsIgnoreCase("Standard")) {
                            String c11 = x3.m.c(str, aVar2.getName());
                            String str4 = null;
                            if (c11.length() > 0) {
                                if (str2.length() <= 0 || c11.equalsIgnoreCase(str2)) {
                                    str2 = null;
                                }
                                str4 = str2;
                                str2 = c11;
                            }
                            v0(str2, "", aVar2.d(), str4, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
                        } else if (aVar2.g().equalsIgnoreCase(HttpHeaders.RANGE)) {
                            String c12 = x3.m.c(str, aVar2.getName() + HttpHeaders.FROM);
                            String c13 = x3.m.c(str, aVar2.getName() + "To");
                            if (c12.length() > 0 || c13.length() > 0) {
                                u0(c12, c13, aVar2.b() + "&" + aVar2.c(), WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
                                List list = this.C;
                                if (list != null && (size = list.size() - 1) != -1) {
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList.add(aVar2.getName() + HttpHeaders.FROM);
                                    arrayList.add(aVar2.getName() + "To");
                                    arrayList2.add(obj);
                                    arrayList2.add(str3);
                                    String d11 = y3.f0.d(arrayList, arrayList2);
                                    this.C.remove(size);
                                    this.C.add(size, d11);
                                }
                            } else {
                                u0(obj, str3, aVar2.b() + "&" + aVar2.c(), WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
                            }
                        }
                    } else if (b10.W()) {
                        int i10 = 0;
                        for (e3.x xVar : u3.g0.f34456a.getDefinition().l(b10.Q0().c()).m0()) {
                            if (xVar.b().equalsIgnoreCase(str2)) {
                                str2 = xVar.a();
                                d10 = aVar2.d();
                                valueOf = String.valueOf(i10 + 1);
                                u0(str2, "", d10, valueOf);
                                break;
                            }
                            i10++;
                        }
                        x0();
                    }
                } else {
                    str2 = "";
                    str3 = str2;
                }
                obj = str3;
                e3.h b102 = y3.f0.b(this.f6531r, aVar2.getName());
                c10 = y3.f0.c(b102, this.f6531r.i());
                if (c10.X0().equals("EnumCombo")) {
                }
            } else {
                y0(aVar2);
            }
        }
        y2.c cVar = new y2.c(this, this.f6538y, this.f6539z, this.A);
        this.f6537x = cVar;
        listView.setAdapter((ListAdapter) cVar);
        this.f6537x.notifyDataSetChanged();
        A0(aVar);
        z0();
    }

    private void x0() {
        u0("", "", "", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
    }

    private void y0(h3.a aVar) {
        e3.h b10 = y3.f0.b(this.f6531r, aVar.getName());
        k3.w c10 = y3.f0.c(b10, this.f6531r.i());
        String d10 = aVar.d();
        String b11 = aVar.b();
        String c11 = aVar.c();
        if (c10.X0().equals("EnumCombo")) {
            if (!b10.W()) {
                return;
            }
            int i10 = 0;
            for (e3.x xVar : u3.g0.f34456a.getDefinition().l(b10.Q0().c()).m0()) {
                if (xVar.getName().equalsIgnoreCase(d10) || xVar.b().equalsIgnoreCase(d10)) {
                    u0("", "", d10, String.valueOf(i10 + 1));
                    return;
                }
                i10++;
            }
        } else {
            if (c10.X0().equals("Check Box")) {
                x0();
                G0(this.D.size() - 1, u3.g0.f34473r.g(d10) ? WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED : "2");
                return;
            }
            if (c10.X0().equals("DateBox")) {
                String T0 = c10.b1().T0();
                if (aVar.g().equalsIgnoreCase("Standard")) {
                    u3.a0 a0Var = u3.g0.f34473r;
                    if (a0Var.E(a0Var.getDate(d10), T0).length() > 0) {
                        u0("", "", d10, d10);
                        return;
                    }
                } else {
                    if (!aVar.g().equalsIgnoreCase(HttpHeaders.RANGE)) {
                        return;
                    }
                    u3.a0 a0Var2 = u3.g0.f34473r;
                    String E = a0Var2.E(a0Var2.getDate(b11), T0);
                    u3.a0 a0Var3 = u3.g0.f34473r;
                    String E2 = a0Var3.E(a0Var3.getDate(c11), T0);
                    if (E.length() > 0 && E2.length() > 0) {
                        u0("", "", b11 + "&" + c11, b11 + "&" + c11);
                        return;
                    }
                }
            } else if (!aVar.g().equalsIgnoreCase("Standard")) {
                if (!aVar.g().equalsIgnoreCase(HttpHeaders.RANGE)) {
                    return;
                }
                String b12 = aVar.b();
                String c12 = aVar.c();
                if (b12.length() > 0 && c12.length() > 0) {
                    u0("", "", b11 + "&" + c11, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
                    return;
                }
            } else if (d10.length() > 0) {
                u0("", "", d10, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
                return;
            }
        }
        x0();
    }

    private void z0() {
        if (this.f6531r.getFilter().d().size() == 0) {
            setTitle(getText(i2.w.H));
            ((ListView) findViewById(i2.t.f29100j)).setVisibility(8);
            this.F.setVisibility(8);
            this.G.setVisibility(8);
            this.I.setGravity(48);
        }
    }

    @Override // com.genexus.android.core.controls.n.g
    public void f(String str, String str2) {
        D0(this.f6538y.indexOf(this.M), str2, str);
        this.f6537x.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        int indexOf = this.f6538y.indexOf(this.M);
        if (i11 != -1 || i10 != 3) {
            if (i11 != -1) {
                return;
            }
            Bundle extras = intent.getExtras();
            String string = extras.getString("RangeBegin");
            String string2 = extras.getString("RangeEnd");
            if (this.f6536w.X0().equals("DateBox")) {
                String T0 = this.f6536w.b1().T0();
                if (this.M.g().equalsIgnoreCase("Standard")) {
                    u3.a0 a0Var = u3.g0.f34473r;
                    E0(indexOf, a0Var.E(a0Var.getDate(string), T0));
                } else if (this.M.g().equalsIgnoreCase(HttpHeaders.RANGE)) {
                    u3.a0 a0Var2 = u3.g0.f34473r;
                    String E = a0Var2.E(a0Var2.getDate(string), T0);
                    u3.a0 a0Var3 = u3.g0.f34473r;
                    String E2 = a0Var3.E(a0Var3.getDate(string2), T0);
                    E0(indexOf, E);
                    F0(indexOf, E2);
                    G0(indexOf, string + "&" + string2);
                }
            } else if (this.M.g().equalsIgnoreCase("Standard")) {
                E0(indexOf, string);
            } else if (this.M.g().equalsIgnoreCase(HttpHeaders.RANGE)) {
                E0(indexOf, string);
                F0(indexOf, string2);
                String string3 = extras.getString("FilterRangeFk");
                if (string3 != null && string3.length() > 0) {
                    this.C.remove(indexOf);
                    this.C.add(indexOf, string3);
                }
            }
        } else if (intent != null) {
            e3.x0 y10 = u3.g0.f34456a.getDefinition().y(intent.getStringExtra("MetaBCName"));
            if (y10 != null) {
                List o12 = y10.a().f27214c.o1();
                boolean z10 = false;
                for (int i12 = 0; i12 < o12.size(); i12++) {
                    e3.h hVar = (e3.h) o12.get(i12);
                    String a10 = y3.f0.a(hVar.getName(), this.f6534u);
                    String stringExtra = intent.getStringExtra(hVar.getName());
                    if (this.M.getName().equalsIgnoreCase(a10)) {
                        this.C.remove(indexOf);
                        this.C.add(indexOf, stringExtra);
                    }
                    B0(a10, stringExtra);
                }
                if (y10.a().f27214c.n1() != null) {
                    e3.h n12 = y10.a().f27214c.n1();
                    String a11 = y3.f0.a(n12.getName(), this.f6534u);
                    String stringExtra2 = intent.getStringExtra(n12.getName());
                    D0(indexOf, stringExtra2, stringExtra2);
                    B0(a11, intent.getStringExtra(n12.getName()));
                    int i13 = 0;
                    while (true) {
                        if (i13 >= this.f6538y.size()) {
                            i13 = 0;
                            break;
                        } else {
                            if (a11.equalsIgnoreCase(((h3.a) this.f6538y.get(i13)).getName())) {
                                z10 = true;
                                break;
                            }
                            i13++;
                        }
                    }
                    if (z10) {
                        D0(i13, stringExtra2, stringExtra2);
                    }
                }
            }
        }
        this.f6537x.notifyDataSetChanged();
    }

    @Override // com.genexus.android.core.activities.y, androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        ActivityHelper.E(this);
        super.onCreate(bundle);
        ActivityHelper.q(this, bundle);
        setContentView(i2.u.f29137g);
        ActivityHelper.V(this);
        ActivityHelper.d(this, null);
        Intent intent = getIntent();
        this.f6535v = f3.b.c(intent);
        this.f6531r = (e3.b0) f1.d(intent, "DataSource", e3.b0.class);
        this.f6532s = intent.getIntExtra("DataSourceId", 0);
        this.f6533t = (s3.a) f1.d(intent, "GxUri", s3.a.class);
        String stringExtra = intent.getStringExtra("FiltersFK");
        this.P = r3.d.e();
        ListView listView = (ListView) findViewById(i2.t.f29100j);
        listView.setItemsCanFocus(false);
        listView.setOnItemClickListener(this);
        this.H = (GxLinearLayout) findViewById(i2.t.f29102k);
        this.F = (TextView) findViewById(i2.t.f29119s0);
        this.G = (TextView) findViewById(i2.t.f29121t0);
        this.I = (GxLinearLayout) findViewById(i2.t.J);
        this.L = (GxRadioGroupThemeable) findViewById(i2.t.X);
        w0(listView, this.f6533t, stringExtra);
        GxButton gxButton = (GxButton) findViewById(i2.t.D);
        this.J = gxButton;
        gxButton.setOnClickListener(this.X);
        GxButton gxButton2 = (GxButton) findViewById(i2.t.C);
        this.K = gxButton2;
        gxButton2.setOnClickListener(new a());
        y3.f0.h(this.J, this.K, i2.w.f29197s0, i2.w.O);
        y3.f0.i(this.H, this.I, null, null, this.L, this.J, this.K);
    }

    @Override // com.genexus.android.core.activities.y, androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onDestroy() {
        ActivityHelper.t(this);
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        h3.a aVar = (h3.a) adapterView.getItemAtPosition(i10);
        this.M = aVar;
        String name = aVar.getName();
        String g10 = this.M.g();
        String str = (String) this.f6539z.get(i10);
        String str2 = (String) this.A.get(i10);
        String str3 = (String) this.B.get(i10);
        String str4 = (String) this.D.get(i10);
        String str5 = (String) this.C.get(i10);
        e3.h b10 = y3.f0.b(this.f6531r, name);
        k3.w c10 = y3.f0.c(b10, this.f6531r.i());
        this.f6536w = c10;
        CharSequence[] charSequenceArr = new CharSequence[0];
        if (c10.X0().equals("EnumCombo")) {
            List g11 = y3.f0.g(this.f6536w, this);
            this.O = g11;
            C0(this, i2.w.f29184m, (CharSequence[]) g11.toArray(charSequenceArr), Integer.parseInt(str4), this.W);
            return;
        }
        if (this.f6536w.X0().equals("Check Box")) {
            List f10 = y3.f0.f(this.f6536w, this);
            this.O = f10;
            C0(this, i2.w.f29184m, (CharSequence[]) f10.toArray(charSequenceArr), Integer.parseInt(str4), this.W);
            return;
        }
        if (this.f6536w.X0().equals("DateBox")) {
            if (g10.equalsIgnoreCase("Standard")) {
                this.Q = new com.genexus.android.core.controls.n(this, null, this.f6536w);
                this.Q.K(this.f6536w.d1().c(), this.f6536w.b1().T0());
                this.Q.setGxValue(str4);
                this.Q.M(this);
                return;
            }
            if (!g10.equalsIgnoreCase(HttpHeaders.RANGE)) {
                return;
            }
            if (str.length() > 0 || str2.length() > 0) {
                String[] c11 = u3.g0.f34473r.c(str4, '&');
                String str6 = c11[0];
                str2 = c11[1];
                str = str6;
            }
        } else if (!g10.equalsIgnoreCase(HttpHeaders.RANGE) && s0(b10) != null) {
            return;
        }
        k.g(p(), this.f6531r, name, str, str2, str3, str5);
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ActivityHelper.v(this, intent);
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    protected void onPause() {
        ActivityHelper.w(this);
        super.onPause();
    }

    @Override // com.genexus.android.core.activities.y, androidx.fragment.app.e, android.app.Activity
    protected void onResume() {
        super.onResume();
        ActivityHelper.y(this);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onStart() {
        super.onStart();
        ActivityHelper.A(this);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onStop() {
        ActivityHelper.B(this);
        super.onStop();
    }
}
