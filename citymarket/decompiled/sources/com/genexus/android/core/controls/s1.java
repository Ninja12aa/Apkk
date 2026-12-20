package com.genexus.android.core.controls;

import android.app.Activity;
import android.app.SearchManager;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.SearchView;
import com.google.firebase.analytics.FirebaseAnalytics;
import g3.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class s1 extends SearchView implements d3.g, d3.d {

    /* renamed from: b0, reason: collision with root package name */
    private d5.c f6991b0;

    /* renamed from: c0, reason: collision with root package name */
    private k3.w f6992c0;

    /* renamed from: d0, reason: collision with root package name */
    private Context f6993d0;

    /* renamed from: e0, reason: collision with root package name */
    private Activity f6994e0;

    /* renamed from: f0, reason: collision with root package name */
    private boolean f6995f0;

    /* renamed from: g0, reason: collision with root package name */
    private boolean f6996g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f6997h0;

    /* renamed from: i0, reason: collision with root package name */
    private boolean f6998i0;

    /* renamed from: j0, reason: collision with root package name */
    private String f6999j0;

    /* renamed from: k0, reason: collision with root package name */
    private final Handler f7000k0;

    /* renamed from: l0, reason: collision with root package name */
    private String f7001l0;

    /* renamed from: m0, reason: collision with root package name */
    private final SearchView.m f7002m0;

    /* renamed from: n0, reason: collision with root package name */
    private final SearchView.n f7003n0;

    /* renamed from: o0, reason: collision with root package name */
    private final View.OnClickListener f7004o0;

    /* renamed from: p0, reason: collision with root package name */
    private final View.OnFocusChangeListener f7005p0;

    /* renamed from: q0, reason: collision with root package name */
    private p3.j f7006q0;

    class a implements SearchView.m {

        /* renamed from: com.genexus.android.core.controls.s1$a$a, reason: collision with other inner class name */
        class RunnableC0115a implements Runnable {
            RunnableC0115a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                u3.g0.f34465j.b(" call panel SearchTextChanged event with query " + s1.this.f7001l0);
                s1 s1Var = s1.this;
                s1Var.t0(s1Var.f7001l0);
            }
        }

        a() {
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean a(String str) {
            if (s1.this.f6995f0 && !str.equalsIgnoreCase(s1.this.f7001l0)) {
                s1.this.f7001l0 = str;
                s1.this.f7000k0.removeCallbacksAndMessages(null);
                s1.this.f7000k0.postDelayed(new RunnableC0115a(), 350L);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean b(String str) {
            String gxValue = s1.this.getGxValue();
            u3.g0.f34465j.b("click search query submit, value : " + gxValue);
            if (s1.this.s0(gxValue)) {
                return true;
            }
            s1.this.t0(gxValue);
            return false;
        }
    }

    class b implements SearchView.n {
        b() {
        }

        @Override // androidx.appcompat.widget.SearchView.n
        public boolean a(int i10) {
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.n
        public boolean b(int i10) {
            return false;
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String gxValue = s1.this.getGxValue();
            if ((view instanceof SearchView) && s1.this.f6995f0 && !s1.this.f6998i0) {
                ((SearchView) view).setIconified(true);
            }
            if (!s1.this.f6995f0 || s1.this.f6998i0) {
                return;
            }
            s1.this.s0(gxValue);
        }
    }

    class d implements View.OnFocusChangeListener {

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f7012a;

            a(View view) {
                this.f7012a = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (s1.this.f6995f0 || s1.this.f6998i0) {
                    return;
                }
                s1.this.v0(this.f7012a.findFocus());
            }
        }

        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                view.postDelayed(new a(view), 200L);
            }
        }
    }

    private s1(Context context, Activity activity) {
        super(context);
        this.f6995f0 = false;
        this.f6996g0 = false;
        this.f6997h0 = "";
        this.f6998i0 = false;
        this.f6999j0 = "";
        this.f7000k0 = new Handler(Looper.myLooper());
        this.f7001l0 = "";
        this.f7002m0 = new a();
        this.f7003n0 = new b();
        this.f7004o0 = new c();
        this.f7005p0 = new d();
        this.f6993d0 = context;
        this.f6994e0 = activity;
    }

    public static s1 u0(Activity activity, MenuItem menuItem, t1 t1Var) {
        s1 s1Var = new s1(c4.a.b(activity), activity);
        s1Var.setIconifiedByDefault(true);
        s1Var.setSearchableInfo(((SearchManager) activity.getSystemService(FirebaseAnalytics.Event.SEARCH)).getSearchableInfo(activity.getComponentName()));
        s1Var.setOnQueryTextListener(s1Var.f7002m0);
        s1Var.setOnSuggestionListener(s1Var.f7003n0);
        s1Var.setOnSearchClickListener(s1Var.f7004o0);
        s1Var.setOnQueryTextFocusChangeListener(s1Var.f7005p0);
        s1Var.setIconified(false);
        menuItem.setActionView(s1Var);
        s1Var.f6995f0 = t1Var.d();
        s1Var.f6998i0 = true;
        return s1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(view, 0);
        }
    }

    @Override // d3.d
    public /* synthetic */ void B(String str, q.b bVar) {
        d3.c.c(this, str, bVar);
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        this.f7006q0 = jVar;
        SearchView.SearchAutoComplete searchAutoComplete = (SearchView.SearchAutoComplete) findViewById(f.f.J);
        if (searchAutoComplete != null) {
            n5.t.N(searchAutoComplete, jVar);
        }
        if (this.f6998i0) {
            n5.t.J(this, jVar, n5.a.b(this.f6992c0));
        }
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
        return getQuery().toString();
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return true;
    }

    @Override // d3.d
    public /* synthetic */ q.b r(String str) {
        return d3.c.b(this, str);
    }

    public boolean s0(String str) {
        if (x3.v.d(this.f6997h0)) {
            Context context = this.f6993d0;
            if (context instanceof s4.o) {
                s4.o oVar = (s4.o) context;
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                u3.g0.f34465j.b("call to panel : " + this.f6997h0 + " with parm " + str);
                if (x3.v.d(this.f6999j0)) {
                    u3.g0.f34465j.b("call to panel , add extra parameters: " + this.f6999j0);
                    if (oVar.i0() != null) {
                        r3.b m10 = oVar.i0().m();
                        String[] split = this.f6999j0.split(",", -1);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str2 : split) {
                            arrayList2.add(new e3.b(str2, str2, null));
                        }
                        List f10 = x2.h.f(arrayList2, m10);
                        u3.g0.f34465j.b("call to panel , add extra parameters values: " + f10.toString());
                        arrayList.addAll(f10);
                    }
                }
                p3.j jVar = this.f7006q0;
                com.genexus.android.core.activities.k.q(oVar.p(), this.f6997h0, arrayList, new t1(this.f6992c0, str, jVar != null ? jVar.getName() : ""));
                return true;
            }
        }
        return false;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        d0(str, false);
    }

    public void setLastRunQueryString(String str) {
        this.f7001l0 = str;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }

    public void t0(String str) {
        Activity activity = this.f6994e0;
        if (activity == null || !(activity instanceof s4.o)) {
            return;
        }
        u3.g0.f34465j.b("call SearchTextChanged event");
        x2.n0 n0Var = new x2.n0("GeneXus.SD.Search", "SearchTextChanged");
        n0Var.e(Arrays.asList(str), n0Var.h((s4.o) activity), null);
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        if (!str.equalsIgnoreCase("DoSearch")) {
            return null;
        }
        String gxValue = getGxValue();
        u3.g0.f34465j.b("do search : " + gxValue);
        s0(gxValue);
        return null;
    }

    public s1(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        this.f6995f0 = false;
        this.f6996g0 = false;
        this.f6997h0 = "";
        this.f6998i0 = false;
        this.f6999j0 = "";
        this.f7000k0 = new Handler(Looper.myLooper());
        this.f7001l0 = "";
        a aVar = new a();
        this.f7002m0 = aVar;
        b bVar = new b();
        this.f7003n0 = bVar;
        c cVar2 = new c();
        this.f7004o0 = cVar2;
        d dVar = new d();
        this.f7005p0 = dVar;
        this.f6993d0 = context;
        this.f6991b0 = cVar;
        this.f6992c0 = wVar;
        setFocusableInTouchMode(true);
        setOnQueryTextListener(aVar);
        setOnSuggestionListener(bVar);
        setOnSearchClickListener(cVar2);
        setOnQueryTextFocusChangeListener(dVar);
        this.f6995f0 = this.f6992c0.W0().k("@SearchBoxSearchType").equalsIgnoreCase("Dynamic");
        this.f6996g0 = this.f6992c0.W0().y0("@SearchBoxSearchAutocomplete", false);
        this.f6997h0 = l3.i.a(this.f6992c0.W0().k("@SearchBoxResultsPanel"));
        this.f6999j0 = this.f6992c0.W0().k("@SearchBoxResultsPanelParam");
        if (this.f6995f0 && x3.v.d(this.f6997h0)) {
            setIconifiedByDefault(true);
        } else {
            setIconifiedByDefault(false);
        }
    }
}
