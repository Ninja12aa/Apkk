package j6;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import java.text.NumberFormat;
import u3.g0;

/* loaded from: classes.dex */
public class b extends AlertDialog {

    /* renamed from: a, reason: collision with root package name */
    private ProgressBar f29709a;

    /* renamed from: b, reason: collision with root package name */
    private TextView f29710b;

    /* renamed from: c, reason: collision with root package name */
    private int f29711c;

    /* renamed from: d, reason: collision with root package name */
    private String f29712d;

    /* renamed from: e, reason: collision with root package name */
    private NumberFormat f29713e;

    /* renamed from: f, reason: collision with root package name */
    private int f29714f;

    /* renamed from: g, reason: collision with root package name */
    private int f29715g;

    /* renamed from: h, reason: collision with root package name */
    private int f29716h;

    /* renamed from: i, reason: collision with root package name */
    private int f29717i;

    /* renamed from: j, reason: collision with root package name */
    private int f29718j;

    /* renamed from: k, reason: collision with root package name */
    private Drawable f29719k;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f29720l;

    /* renamed from: m, reason: collision with root package name */
    private CharSequence f29721m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f29722n;

    /* renamed from: o, reason: collision with root package name */
    private CharSequence f29723o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f29724p;

    /* renamed from: q, reason: collision with root package name */
    private Handler f29725q;

    /* renamed from: r, reason: collision with root package name */
    private final Context f29726r;

    /* renamed from: s, reason: collision with root package name */
    private LottieAnimationView f29727s;

    /* renamed from: t, reason: collision with root package name */
    private String f29728t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f29729u;

    public b(Context context) {
        super(context);
        this.f29711c = 0;
        this.f29726r = context;
        c();
    }

    private void c() {
        this.f29712d = "%1d/%2d";
        NumberFormat percentInstance = NumberFormat.getPercentInstance();
        this.f29713e = percentInstance;
        percentInstance.setMaximumFractionDigits(0);
    }

    private void d() {
        Handler handler;
        if (this.f29711c == 1 && (handler = this.f29725q) != null && !handler.hasMessages(0)) {
            this.f29725q.sendEmptyMessage(0);
        }
        if (this.f29722n) {
            return;
        }
        e();
    }

    private boolean n() {
        return (g0.f34473r.i(this.f29723o) || g0.f34473r.i(this.f29721m)) ? false : true;
    }

    public void a(int i10) {
        ProgressBar progressBar = this.f29709a;
        if (progressBar == null) {
            this.f29717i += i10;
        } else {
            progressBar.incrementProgressBy(i10);
            d();
        }
    }

    public void b(int i10) {
        ProgressBar progressBar = this.f29709a;
        if (progressBar == null) {
            this.f29718j += i10;
        } else {
            progressBar.incrementSecondaryProgressBy(i10);
            d();
        }
    }

    public void e() {
        LottieAnimationView lottieAnimationView = this.f29727s;
        if (lottieAnimationView != null) {
            if (!this.f29722n) {
                lottieAnimationView.setMaxProgress((this.f29715g + 1) / this.f29714f);
            }
            this.f29727s.S();
        }
    }

    public void f(String str, boolean z10) {
        String c10 = g0.f34457b.c(str);
        LottieAnimationView lottieAnimationView = this.f29727s;
        if (lottieAnimationView == null) {
            this.f29728t = str;
            this.f29729u = z10;
        } else {
            lottieAnimationView.setAnimation(c10);
            this.f29727s.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.f29727s.setRepeatCount(z10 ? -1 : 0);
        }
    }

    public void g(boolean z10) {
        ProgressBar progressBar = this.f29709a;
        if (progressBar != null) {
            progressBar.setIndeterminate(z10);
        } else {
            this.f29722n = z10;
        }
    }

    public void h(Drawable drawable) {
        ProgressBar progressBar = this.f29709a;
        if (progressBar != null) {
            progressBar.setIndeterminateDrawable(drawable);
        } else {
            this.f29720l = drawable;
        }
    }

    public void i(int i10) {
        ProgressBar progressBar = this.f29709a;
        if (progressBar == null) {
            this.f29714f = i10;
        } else {
            progressBar.setMax(i10);
            d();
        }
    }

    public void j(int i10) {
        ProgressBar progressBar;
        if (!this.f29724p || (progressBar = this.f29709a) == null) {
            this.f29715g = i10;
        } else {
            progressBar.setProgress(i10);
            d();
        }
    }

    public void k(Drawable drawable) {
        ProgressBar progressBar = this.f29709a;
        if (progressBar != null) {
            progressBar.setProgressDrawable(drawable);
        } else {
            this.f29719k = drawable;
        }
    }

    public void l(int i10) {
        this.f29711c = i10;
    }

    public void m(int i10) {
        ProgressBar progressBar = this.f29709a;
        if (progressBar == null) {
            this.f29716h = i10;
        } else {
            progressBar.setSecondaryProgress(i10);
            d();
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        LayoutInflater from = LayoutInflater.from(this.f29726r);
        View inflate = from.inflate(i.f29744a, (ViewGroup) null);
        boolean n10 = n();
        if (n10) {
            inflate = from.inflate(i.f29745b, (ViewGroup) null);
        }
        this.f29727s = (LottieAnimationView) inflate.findViewById(h.f29742a);
        this.f29710b = (TextView) inflate.findViewById(h.f29743b);
        if (!n10) {
            setView(inflate);
        }
        int i10 = this.f29714f;
        if (i10 > 0) {
            i(i10);
        }
        int i11 = this.f29715g;
        if (i11 > 0) {
            j(i11);
        }
        int i12 = this.f29716h;
        if (i12 > 0) {
            m(i12);
        }
        int i13 = this.f29717i;
        if (i13 > 0) {
            a(i13);
        }
        int i14 = this.f29718j;
        if (i14 > 0) {
            b(i14);
        }
        Drawable drawable = this.f29719k;
        if (drawable != null) {
            k(drawable);
        }
        Drawable drawable2 = this.f29720l;
        if (drawable2 != null) {
            h(drawable2);
        }
        CharSequence charSequence = this.f29721m;
        if (charSequence != null) {
            setMessage(charSequence);
        }
        String str = this.f29728t;
        if (str != null) {
            f(str, this.f29729u);
            e();
        }
        g(this.f29722n);
        d();
        super.onCreate(bundle);
        if (n()) {
            setContentView(inflate, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        this.f29724p = true;
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        this.f29724p = false;
    }

    @Override // android.app.AlertDialog
    public void setMessage(CharSequence charSequence) {
        TextView textView = this.f29710b;
        if (textView != null) {
            textView.setText(charSequence);
        } else {
            this.f29721m = charSequence;
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f29723o = charSequence;
    }
}
