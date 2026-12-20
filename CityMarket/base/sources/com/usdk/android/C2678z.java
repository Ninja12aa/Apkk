package com.usdk.android;

import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: renamed from: com.usdk.android.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2678z extends c0 {

    /* JADX INFO: renamed from: com.usdk.android.z$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C2678z.q(C2678z.this);
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.z$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C2678z.this.f26137c.a();
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.z$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C2678z.q(C2678z.this);
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.z$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C2678z.this.f26137c.a();
        }
    }

    /* JADX INFO: renamed from: com.usdk.android.z$e */
    public class e implements K.c {
        public e() {
        }

        @Override // com.usdk.android.K.c
        public final void a() {
            Log.d("S", "Code has not been received: Time out");
        }

        @Override // com.usdk.android.K.c
        public final void a(String str) {
            Log.d("S", "Code has been received");
            C2678z.this.f26149o.setText(str);
        }
    }

    public static void q(C2678z c2678z) {
        String string = c2678z.f26149o.getText().toString();
        Boolean boolK = c2678z.k();
        if (string.isEmpty()) {
            if (MessageVersion.V2_1_0 == c2678z.f26136b.f26085n) {
                c2678z.j(c2678z.getString(R.string.threeds_no_answer_msg));
                return;
            } else {
                c2678z.f26137c.c(boolK);
                return;
            }
        }
        ((InputMethodManager) c2678z.getActivity().getSystemService("input_method")).hideSoftInputFromWindow(c2678z.f26149o.getWindowToken(), 0);
        k0.a aVar = c2678z.f26137c;
        c0.b bVar = new c0.b();
        bVar.f26162a = string;
        bVar.f26163b = boolK;
        aVar.b(bVar);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_three_ds_text, viewGroup, false);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        l(viewInflate);
        n();
        c0.i(this.f26151q, this.f26135a.f26293v);
        m(this.f26150p);
        c0.i(this.f26153s, this.f26135a.f26293v);
        m(this.f26152r);
        p();
        e();
        f(viewInflate);
        c0.g(viewInflate, getResources().getConfiguration());
        if ((this.f26135a.f() != null ? this.f26135a.f().f26220d : null) == ChallengeDataEntryMasking.YES) {
            this.f26149o.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        this.f26152r.setOnClickListener(new a());
        this.f26153s.setOnClickListener(new b());
        this.f26150p.setOnClickListener(new c());
        this.f26151q.setOnClickListener(new d());
        return viewInflate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onDetach() {
        super.onDetach();
        K k10 = this.f26139e;
        if (k10 != null) {
            try {
                getContext().unregisterReceiver(k10);
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC1470g
    public final void onViewCreated(@NonNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        K k10 = new K(new e());
        this.f26139e = k10;
        k10.a(getContext());
    }
}
