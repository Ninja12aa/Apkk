package s4;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import androidx.appcompat.app.c;
import com.genexus.android.core.controls.a0;
import com.genexus.android.core.controls.r1;
import com.google.firebase.analytics.FirebaseAnalytics;
import i2.w;
import java.util.LinkedHashMap;
import java.util.Map;
import n5.p;
import u3.g0;
import x3.v;
import y3.f1;
import y3.n0;
import y3.s2;
import y3.x1;

/* loaded from: classes.dex */
public class s extends n {
    private d4.c I;
    private ProgressDialog J;

    class a implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f33815a;

        a(boolean z10) {
            this.f33815a = z10;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.f33815a) {
                s.this.getActivity().finish();
            }
        }
    }

    private class b extends p.b implements n0 {

        /* renamed from: b, reason: collision with root package name */
        private LinkedHashMap f33817b;

        /* renamed from: c, reason: collision with root package name */
        private int f33818c;

        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                b.this.r();
            }
        }

        public b() {
            this.f33817b = p(s.this.I.k());
        }

        private void o(c3.g gVar) {
            if (s.this.getActivity() == null) {
                return;
            }
            if (s.this.J != null) {
                s.this.J.dismiss();
            }
            if (!gVar.f()) {
                String b10 = gVar.b();
                x2.d.g(null);
                if (g0.f34456a.get().A().r(s.this.p(), gVar.d(), gVar.b(), null) == x1.b.NOT_HANDLED) {
                    s.this.y0(b10, false);
                    return;
                }
                return;
            }
            String e10 = gVar.e();
            if (!g0.f34473r.i(e10)) {
                r();
                return;
            }
            c.a aVar = new c.a(s.this.getActivity());
            aVar.setMessage(e10);
            aVar.setPositiveButton(w.f29173g0, new a());
            aVar.show();
        }

        private LinkedHashMap p(r3.b bVar) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (e3.h hVar : bVar.getLevel().f27142s) {
                if (hVar.d1()) {
                    String k10 = bVar.k(hVar.getName());
                    if (v.d(k10)) {
                        Uri parse = Uri.parse(k10);
                        String scheme = parse.getScheme();
                        if ("file".equals(scheme) || FirebaseAnalytics.Param.CONTENT.equals(scheme)) {
                            if (bVar.B(hVar.getName())) {
                                linkedHashMap.put(hVar.getName(), parse);
                            }
                        }
                    }
                }
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r() {
            u3.t tVar = g0.f34468m;
            androidx.fragment.app.e activity = s.this.getActivity();
            s sVar = s.this;
            tVar.c(activity, sVar.getString(f3.d.c(sVar.I.n())));
            x2.d.o(s.this.getActivity(), false, null);
        }

        private void s(String str) {
            Message obtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putString("Message", str);
            obtain.setData(bundle);
            w(obtain);
        }

        private void t() {
            Message obtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putInt("Step", this.f33818c);
            obtain.setData(bundle);
            w(obtain);
        }

        private void u(int i10) {
            Message obtain = Message.obtain();
            Bundle bundle = new Bundle();
            bundle.putInt("Total", i10);
            obtain.setData(bundle);
            w(obtain);
        }

        private c3.g y(r3.b bVar) {
            if (bVar == null) {
                return null;
            }
            short n10 = s.this.I.n();
            c3.a m10 = s.this.I.m();
            if (n10 != 3 && n10 != 1) {
                if (n10 == 2) {
                    return m10.delete();
                }
                throw new IllegalArgumentException(String.format("Unknown mode: %s", Short.valueOf(n10)));
            }
            x3.r z10 = z();
            if (!z10.f()) {
                return c3.g.a(z10.e());
            }
            s(g0.f34473r.q(w.P));
            return m10.f(bVar);
        }

        private x3.r z() {
            s3.b o10 = s.this.I.o();
            Context i10 = g0.f34456a.i();
            r3.b k10 = s.this.I.k();
            for (Map.Entry entry : this.f33817b.entrySet()) {
                String str = (String) entry.getKey();
                Uri uri = (Uri) entry.getValue();
                a0 i11 = s2.i((View) s.this.Z().l(str));
                s(s.this.getResources().getText(w.f29165c0).toString());
                x3.r i12 = b6.b.i(i10, uri, str, i11 != null ? i11.getControlType() : null, i11 != null ? i11.getMaximumUploadSizeMode() : -1, o10, k10, s.this.I.m().getName(), this);
                if (!i12.f()) {
                    return i12;
                }
            }
            return x3.r.g();
        }

        @Override // y3.n0
        public void a(int i10) {
            u(i10);
        }

        @Override // y3.n0
        public void b(int i10) {
            this.f33818c = i10;
            t();
        }

        @Override // n5.p.a
        public void i() {
            if (r1.f(s.this.getActivity())) {
                return;
            }
            int i10 = w.P;
            if (s.this.I.n() == 2) {
                i10 = w.f29174h;
            }
            s.this.J = new ProgressDialog(s.this.getActivity());
            s.this.J.setTitle(i10);
            s.this.J.setCancelable(false);
            s.this.J.setProgressNumberFormat(null);
            if (this.f33817b.size() != 0) {
                s.this.J.setProgressStyle(1);
            } else {
                s.this.J.setProgressStyle(0);
                s.this.J.setIndeterminate(true);
            }
            s.this.J.show();
        }

        @Override // n5.p.a
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public c3.g d() {
            return y(s.this.I.k());
        }

        @Override // n5.p.a
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public void h(c3.g gVar) {
            if (gVar == null) {
                return;
            }
            o(gVar);
        }

        public void w(Message message) {
            m(message);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // n5.p.b
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public void k(Message message) {
            if (s.this.J == null || !s.this.J.isShowing()) {
                return;
            }
            Bundle data = message.getData();
            String string = data.getString("Message");
            if (string != null) {
                s.this.J.setTitle(string);
            }
            int i10 = data.getInt("Total");
            if (i10 > 0) {
                s.this.J.setProgressStyle(1);
                s.this.J.setMax(i10);
            }
            int i11 = data.getInt("Step");
            if (i11 > 0) {
                s.this.J.setProgress(i11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(String str, boolean z10) {
        if (getActivity() == null) {
            return;
        }
        c.a aVar = new c.a(getActivity());
        aVar.setTitle(w.f29177i0);
        aVar.setCancelable(false);
        aVar.setMessage(str);
        aVar.setPositiveButton(w.f29173g0, new a(z10));
        try {
            aVar.show();
        } catch (Exception unused) {
        }
    }

    @Override // s4.n
    protected short e0() {
        return (short) 2;
    }

    @Override // s4.n
    public void s0(Intent intent) {
        intent.putExtra("Mode", this.I.n());
        f1.m(intent, "com.artech.actions.WorkWithAction.INSERTED_ENTITY", r3.b.class, this.I.k());
    }

    @Override // s4.n, d4.j
    public void setController(d4.k kVar) {
        if (!(kVar instanceof d4.c)) {
            throw new IllegalArgumentException("Controller for LayoutFragmentEditBC is not of the correct type.");
        }
        this.I = (d4.c) kVar;
    }

    public void x0() {
        n5.p.f(new b());
    }
}
