package androidx.preference;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.res.k;
import com.google.android.gms.common.api.Api;
import java.util.List;
import m0.c;
import m0.e;
import m0.g;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public class Preference implements Comparable<Preference> {
    private List A;
    private b B;
    private final View.OnClickListener C;

    /* renamed from: a, reason: collision with root package name */
    private Context f4012a;

    /* renamed from: b, reason: collision with root package name */
    private int f4013b;

    /* renamed from: c, reason: collision with root package name */
    private int f4014c;

    /* renamed from: d, reason: collision with root package name */
    private CharSequence f4015d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f4016e;

    /* renamed from: f, reason: collision with root package name */
    private int f4017f;

    /* renamed from: g, reason: collision with root package name */
    private String f4018g;

    /* renamed from: h, reason: collision with root package name */
    private Intent f4019h;

    /* renamed from: i, reason: collision with root package name */
    private String f4020i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f4021j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f4022k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f4023l;

    /* renamed from: m, reason: collision with root package name */
    private String f4024m;

    /* renamed from: n, reason: collision with root package name */
    private Object f4025n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f4026o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f4027p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f4028q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f4029r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f4030s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f4031t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f4032u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f4033v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f4034w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f4035x;

    /* renamed from: y, reason: collision with root package name */
    private int f4036y;

    /* renamed from: z, reason: collision with root package name */
    private int f4037z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Preference.this.y(view);
        }
    }

    public interface b {
        CharSequence a(Preference preference);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f30736g, R.attr.preferenceStyle));
    }

    protected boolean A(int i10) {
        if (!E()) {
            return false;
        }
        if (i10 == h(~i10)) {
            return true;
        }
        j();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected boolean B(String str) {
        if (!E()) {
            return false;
        }
        Object obj = null;
        if (TextUtils.equals(str, i(null))) {
            return true;
        }
        j();
        obj.getClass();
        throw null;
    }

    public final void C(b bVar) {
        this.B = bVar;
        r();
    }

    public boolean D() {
        return !p();
    }

    protected boolean E() {
        return false;
    }

    public boolean a(Object obj) {
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(Preference preference) {
        int i10 = this.f4013b;
        int i11 = preference.f4013b;
        if (i10 != i11) {
            return i10 - i11;
        }
        CharSequence charSequence = this.f4015d;
        CharSequence charSequence2 = preference.f4015d;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.f4015d.toString());
    }

    public Context c() {
        return this.f4012a;
    }

    StringBuilder d() {
        StringBuilder sb2 = new StringBuilder();
        CharSequence n10 = n();
        if (!TextUtils.isEmpty(n10)) {
            sb2.append(n10);
            sb2.append(PolyshapeWriter.KEY_SEPERATOR);
        }
        CharSequence l10 = l();
        if (!TextUtils.isEmpty(l10)) {
            sb2.append(l10);
            sb2.append(PolyshapeWriter.KEY_SEPERATOR);
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2;
    }

    public String e() {
        return this.f4020i;
    }

    public Intent f() {
        return this.f4019h;
    }

    protected boolean g(boolean z10) {
        if (!E()) {
            return z10;
        }
        j();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected int h(int i10) {
        if (!E()) {
            return i10;
        }
        j();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected String i(String str) {
        if (!E()) {
            return str;
        }
        j();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    public m0.a j() {
        return null;
    }

    public m0.b k() {
        return null;
    }

    public CharSequence l() {
        return m() != null ? m().a(this) : this.f4016e;
    }

    public final b m() {
        return this.B;
    }

    public CharSequence n() {
        return this.f4015d;
    }

    public boolean o() {
        return !TextUtils.isEmpty(this.f4018g);
    }

    public boolean p() {
        return this.f4021j && this.f4026o && this.f4027p;
    }

    public boolean q() {
        return this.f4022k;
    }

    protected void r() {
    }

    public void s(boolean z10) {
        List list = this.A;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Preference) list.get(i10)).u(this, z10);
        }
    }

    protected void t() {
    }

    public String toString() {
        return d().toString();
    }

    public void u(Preference preference, boolean z10) {
        if (this.f4026o == z10) {
            this.f4026o = !z10;
            s(D());
            r();
        }
    }

    protected Object v(TypedArray typedArray, int i10) {
        return null;
    }

    public void w(Preference preference, boolean z10) {
        if (this.f4027p == z10) {
            this.f4027p = !z10;
            s(D());
            r();
        }
    }

    public void x() {
        if (p() && q()) {
            t();
            k();
            if (this.f4019h != null) {
                c().startActivity(this.f4019h);
            }
        }
    }

    protected void y(View view) {
        x();
    }

    protected boolean z(boolean z10) {
        if (!E()) {
            return false;
        }
        if (z10 == g(!z10)) {
            return true;
        }
        j();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    public Preference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Preference(Context context, AttributeSet attributeSet, int i10, int i11) {
        boolean hasValue;
        int i12;
        this.f4013b = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f4014c = 0;
        this.f4021j = true;
        this.f4022k = true;
        this.f4023l = true;
        this.f4026o = true;
        this.f4027p = true;
        this.f4028q = true;
        this.f4029r = true;
        this.f4030s = true;
        this.f4032u = true;
        this.f4035x = true;
        this.f4036y = e.f30741a;
        this.C = new a();
        this.f4012a = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f30789p0, i10, i11);
        this.f4017f = k.n(obtainStyledAttributes, g.N0, g.f30792q0, 0);
        this.f4018g = k.o(obtainStyledAttributes, g.Q0, g.f30810w0);
        this.f4015d = k.p(obtainStyledAttributes, g.Y0, g.f30804u0);
        this.f4016e = k.p(obtainStyledAttributes, g.X0, g.f30813x0);
        this.f4013b = k.d(obtainStyledAttributes, g.S0, g.f30816y0, Api.BaseClientBuilder.API_PRIORITY_OTHER);
        this.f4020i = k.o(obtainStyledAttributes, g.M0, g.D0);
        this.f4036y = k.n(obtainStyledAttributes, g.R0, g.f30801t0, e.f30741a);
        this.f4037z = k.n(obtainStyledAttributes, g.Z0, g.f30819z0, 0);
        this.f4021j = k.b(obtainStyledAttributes, g.L0, g.f30798s0, true);
        this.f4022k = k.b(obtainStyledAttributes, g.U0, g.f30807v0, true);
        this.f4023l = k.b(obtainStyledAttributes, g.T0, g.f30795r0, true);
        this.f4024m = k.o(obtainStyledAttributes, g.J0, g.A0);
        int i13 = g.G0;
        this.f4029r = k.b(obtainStyledAttributes, i13, i13, this.f4022k);
        int i14 = g.H0;
        this.f4030s = k.b(obtainStyledAttributes, i14, i14, this.f4022k);
        if (!obtainStyledAttributes.hasValue(g.I0)) {
            i12 = obtainStyledAttributes.hasValue(g.B0) ? g.B0 : i12;
            this.f4035x = k.b(obtainStyledAttributes, g.V0, g.C0, true);
            hasValue = obtainStyledAttributes.hasValue(g.W0);
            this.f4031t = hasValue;
            if (hasValue) {
                this.f4032u = k.b(obtainStyledAttributes, g.W0, g.E0, true);
            }
            this.f4033v = k.b(obtainStyledAttributes, g.O0, g.F0, false);
            int i15 = g.P0;
            this.f4028q = k.b(obtainStyledAttributes, i15, i15, true);
            int i16 = g.K0;
            this.f4034w = k.b(obtainStyledAttributes, i16, i16, false);
            obtainStyledAttributes.recycle();
        }
        i12 = g.I0;
        this.f4025n = v(obtainStyledAttributes, i12);
        this.f4035x = k.b(obtainStyledAttributes, g.V0, g.C0, true);
        hasValue = obtainStyledAttributes.hasValue(g.W0);
        this.f4031t = hasValue;
        if (hasValue) {
        }
        this.f4033v = k.b(obtainStyledAttributes, g.O0, g.F0, false);
        int i152 = g.P0;
        this.f4028q = k.b(obtainStyledAttributes, i152, i152, true);
        int i162 = g.K0;
        this.f4034w = k.b(obtainStyledAttributes, i162, i162, false);
        obtainStyledAttributes.recycle();
    }
}
