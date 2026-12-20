package g4;

import android.widget.TextView;
import n5.p;
import u3.d0;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f28142a;

    /* renamed from: b, reason: collision with root package name */
    private final d0 f28143b;

    private class a extends p.a {

        /* renamed from: b, reason: collision with root package name */
        private final String f28144b;

        public a(String str) {
            this.f28144b = str;
        }

        @Override // n5.p.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public CharSequence d() {
            return o.this.f28143b.a(this.f28144b);
        }

        @Override // n5.p.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void h(CharSequence charSequence) {
            if (charSequence != null) {
                o.this.f28142a.setText(charSequence);
            }
        }
    }

    public o(TextView textView, d0 d0Var) {
        this.f28142a = textView;
        this.f28143b = d0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.CharSequence] */
    public void c(String str) {
        String str2;
        TextView textView;
        d0 d0Var = this.f28143b;
        if (d0Var == null) {
            textView = this.f28142a;
            str2 = str;
        } else if (d0Var.b()) {
            n5.p.f(new a(str));
            return;
        } else {
            textView = this.f28142a;
            str2 = this.f28143b.a(str);
        }
        textView.setText(str2);
    }
}
