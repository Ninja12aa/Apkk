package j5;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.controls.c1;
import g3.q;
import java.text.NumberFormat;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
public class q extends LinearLayout implements c1, d3.g, d3.d {

    /* renamed from: a, reason: collision with root package name */
    private k3.w f29673a;

    /* renamed from: b, reason: collision with root package name */
    private d5.c f29674b;

    /* renamed from: c, reason: collision with root package name */
    private TextView f29675c;

    /* renamed from: d, reason: collision with root package name */
    private TextView f29676d;

    /* renamed from: e, reason: collision with root package name */
    private TextView f29677e;

    /* renamed from: f, reason: collision with root package name */
    private SeekBar f29678f;

    /* renamed from: g, reason: collision with root package name */
    private ImageView f29679g;

    /* renamed from: h, reason: collision with root package name */
    private ImageView f29680h;

    /* renamed from: i, reason: collision with root package name */
    private String f29681i;

    /* renamed from: j, reason: collision with root package name */
    private int f29682j;

    /* renamed from: k, reason: collision with root package name */
    private double f29683k;

    /* renamed from: l, reason: collision with root package name */
    private double f29684l;

    /* renamed from: m, reason: collision with root package name */
    private double f29685m;

    /* renamed from: n, reason: collision with root package name */
    private String f29686n;

    /* renamed from: o, reason: collision with root package name */
    private String f29687o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f29688p;

    class a implements SeekBar.OnSeekBarChangeListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f29689a;

        a(View view) {
            this.f29689a = view;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            if (q.this.f29675c.isShown()) {
                q.this.f29675c.setText(q.this.getCurrentValue());
                q.this.f29675c.setX(q.this.s(seekBar));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (q.this.f29674b != null) {
                q.this.f29674b.y(this.f29689a, "ValueChanged");
            }
            if (!q.this.getCurrentValue().equals(q.this.f29681i) && q.this.f29674b != null) {
                q.this.f29674b.x(q.this, true);
            }
            q qVar = q.this;
            qVar.f29681i = qVar.getCurrentValue();
        }
    }

    public q(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        if (layoutInflater != null) {
            layoutInflater.inflate(m.f29612d, (ViewGroup) this, true);
        }
        this.f29674b = cVar;
        setLayoutDefinition(wVar);
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getCurrentValue() {
        int l10 = this.f29673a.b1().l();
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setGroupingUsed(false);
        numberFormat.setMaximumFractionDigits(l10);
        return numberFormat.format(this.f29683k + (this.f29685m == 0.0d ? this.f29678f.getProgress() / Math.pow(10.0d, l10) : this.f29678f.getProgress() * this.f29685m));
    }

    private void q(k3.w wVar) {
        int i10;
        int l10 = wVar.b1().l();
        double d10 = this.f29685m;
        if (d10 == 0.0d) {
            double d11 = l10;
            i10 = ((int) (this.f29684l * Math.pow(10.0d, d11))) - ((int) (this.f29683k * Math.pow(10.0d, d11)));
        } else if (d10 <= 0.0d) {
            return;
        } else {
            i10 = (int) ((this.f29684l - this.f29683k) / d10);
        }
        this.f29682j = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int s(SeekBar seekBar) {
        Point i10 = ActivityHelper.i(this.f29674b.p().e().getWindowManager());
        float f10 = this.f29674b.p().e().getResources().getDisplayMetrics().density / 10.0f;
        int progress = seekBar.getProgress();
        int thumbOffset = seekBar.getThumbOffset();
        return (((((int) seekBar.getX()) + ((progress * (seekBar.getWidth() - (thumbOffset * 2))) / seekBar.getMax())) + (thumbOffset / 2)) - (i10.x / 2)) + ((int) ((100 - ((progress * 100) / r4)) * f10));
    }

    private void setCurrentValue(String str) {
        int l10 = this.f29673a.b1().l();
        double parseDouble = Double.parseDouble(str);
        double d10 = this.f29685m;
        this.f29678f.setProgress((int) (d10 == 0.0d ? (parseDouble - this.f29683k) * Math.pow(10.0d, l10) : (parseDouble - this.f29683k) / d10));
    }

    private void setLayoutDefinition(k3.w wVar) {
        this.f29673a = wVar;
        k3.m W0 = wVar.W0();
        if (W0 == null) {
            return;
        }
        this.f29683k = g0.f34473r.u(W0.k("@SDSliderMinValue"), 0.0d);
        this.f29684l = g0.f34473r.u(W0.k("@SDSliderMaxValue"), 10.0d);
        this.f29685m = g0.f34473r.u(W0.k("@SDSliderStep"), 0.0d);
        if (this.f29683k > this.f29684l) {
            u();
        }
        q(wVar);
        this.f29687o = W0.k("@SDSliderMinValueImageIndicator");
        this.f29687o = W0.k("@SDSliderMaxValueImageIndicator");
        this.f29688p = W0.R("@SDSliderDisplayValue");
    }

    private void t() {
        this.f29678f = (SeekBar) findViewById(l.f29601m);
        this.f29675c = (TextView) findViewById(l.f29605q);
        this.f29676d = (TextView) findViewById(l.f29607s);
        this.f29677e = (TextView) findViewById(l.f29606r);
        this.f29679g = (ImageView) findViewById(l.f29599k);
        this.f29680h = (ImageView) findViewById(l.f29598j);
        this.f29676d.setVisibility(8);
        this.f29677e.setVisibility(8);
        if (this.f29688p) {
            this.f29675c.setText(getCurrentValue());
            this.f29675c.setX(s(this.f29678f));
        } else {
            this.f29675c.setVisibility(8);
        }
        this.f29678f.setMax(this.f29682j);
        this.f29678f.incrementProgressBy(1);
        this.f29676d.setText(String.valueOf(this.f29683k));
        this.f29677e.setText(String.valueOf(this.f29684l));
        if (x3.v.d(this.f29686n)) {
            Drawable o10 = g0.f34462g.o(getContext(), l3.i.g(this.f29686n));
            this.f29679g.setVisibility(0);
            this.f29679g.setImageDrawable(o10);
        }
        if (x3.v.d(this.f29687o)) {
            Drawable o11 = g0.f34462g.o(getContext(), l3.i.g(this.f29687o));
            this.f29680h.setVisibility(0);
            this.f29680h.setImageDrawable(o11);
        }
        this.f29681i = "";
        this.f29678f.setOnSeekBarChangeListener(new a(this));
    }

    private void u() {
        this.f29683k = 0.0d;
        this.f29684l = 10.0d;
        this.f29685m = 1.0d;
    }

    private void w() {
        q(this.f29673a);
        this.f29678f.setMax(this.f29682j);
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        ImageView imageView;
        Drawable o10;
        ImageView imageView2;
        if (bVar == null) {
            return;
        }
        String gxValue = getGxValue();
        if ("MinValue".equalsIgnoreCase(str)) {
            this.f29683k = bVar.e(0.0d);
        } else if ("MaxValue".equalsIgnoreCase(str)) {
            this.f29684l = bVar.e(10.0d);
        } else {
            if (!"Step".equalsIgnoreCase(str)) {
                if ("MinValueImage".equalsIgnoreCase(str)) {
                    String l10 = bVar.l();
                    this.f29686n = l10;
                    if (!x3.v.d(l10)) {
                        imageView = this.f29679g;
                        imageView.setVisibility(8);
                        return;
                    } else {
                        o10 = g0.f34462g.o(getContext(), l3.i.g(this.f29686n));
                        this.f29679g.setVisibility(0);
                        imageView2 = this.f29679g;
                        imageView2.setImageDrawable(o10);
                        return;
                    }
                }
                if ("MaxValueImage".equalsIgnoreCase(str)) {
                    String l11 = bVar.l();
                    this.f29687o = l11;
                    if (!x3.v.d(l11)) {
                        imageView = this.f29680h;
                        imageView.setVisibility(8);
                        return;
                    } else {
                        o10 = g0.f34462g.o(getContext(), l3.i.g(this.f29687o));
                        this.f29680h.setVisibility(0);
                        imageView2 = this.f29680h;
                        imageView2.setImageDrawable(o10);
                        return;
                    }
                }
                return;
            }
            this.f29685m = bVar.e(0.0d);
        }
        w();
        setCurrentValue(gxValue);
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        Drawable thumb;
        Drawable findDrawableByLayerId;
        Drawable findDrawableByLayerId2;
        Integer t10 = n5.t.t(jVar.k("SDSliderSelectedBarColor"));
        Integer t11 = n5.t.t(jVar.k("SDSliderUnselectedBarColor"));
        Integer t12 = n5.t.t(jVar.k("SDSliderThumbColor"));
        if (t10 == null) {
            t10 = n5.t.r(getContext(), i.f29584a);
        }
        if (t12 == null) {
            t12 = n5.t.r(getContext(), i.f29584a);
        }
        if (t11 == null) {
            t11 = n5.t.r(getContext(), i.f29585b);
        }
        LayerDrawable layerDrawable = (LayerDrawable) n5.d.a(LayerDrawable.class, this.f29678f.getProgressDrawable());
        if (t10 != null && layerDrawable != null && (findDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.progress)) != null) {
            layerDrawable.setDrawableByLayerId(R.id.progress, n5.e.a(findDrawableByLayerId2, t10.intValue()));
        }
        if (t11 != null && layerDrawable != null && (findDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background)) != null) {
            layerDrawable.setDrawableByLayerId(R.id.background, n5.e.a(findDrawableByLayerId, t11.intValue()));
        }
        if (t12 != null && (thumb = this.f29678f.getThumb()) != null) {
            this.f29678f.setThumb(n5.e.a(thumb, t12.intValue()));
        }
        invalidate();
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return getTag().toString();
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        return getCurrentValue();
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        setEnabled(false);
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return isEnabled();
    }

    @Override // d3.d
    public q.b r(String str) {
        if ("MinValue".equalsIgnoreCase(str)) {
            return q.b.z(this.f29683k);
        }
        if ("MaxValue".equalsIgnoreCase(str)) {
            return q.b.z(this.f29684l);
        }
        if ("Step".equalsIgnoreCase(str)) {
            return q.b.z(this.f29685m);
        }
        if ("MinValueImage".equalsIgnoreCase(str)) {
            return q.b.G(this.f29686n);
        }
        if ("MaxValueImage".equalsIgnoreCase(str)) {
            return q.b.G(this.f29687o);
        }
        return null;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        this.f29678f.setEnabled(z10);
        this.f29676d.setEnabled(z10);
        this.f29677e.setEnabled(z10);
        this.f29675c.setEnabled(z10);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        setCurrentValue(str);
        this.f29681i = getCurrentValue();
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }

    @Override // d3.d
    public /* synthetic */ q.b z(String str, List list) {
        return d3.c.a(this, str, list);
    }
}
