package k4;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.genexus.android.core.controls.GxTextBlockTextView;
import com.genexus.android.core.controls.a0;
import java.util.Map;
import k3.w;
import n5.j;
import n5.t;
import u3.g0;

/* loaded from: classes.dex */
public class a extends a0 implements d3.b, View.OnClickListener, b {

    /* renamed from: m, reason: collision with root package name */
    private final w f30120m;

    /* renamed from: n, reason: collision with root package name */
    private final d5.c f30121n;

    /* renamed from: o, reason: collision with root package name */
    private Uri f30122o;

    /* renamed from: p, reason: collision with root package name */
    private d f30123p;

    /* renamed from: q, reason: collision with root package name */
    private final GxTextBlockTextView f30124q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f30125r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f30126s;

    public a(Context context, d5.c cVar, w wVar) {
        super(context, wVar);
        this.f30125r = false;
        this.f30126s = false;
        this.f30120m = wVar;
        this.f30121n = cVar;
        this.f30123p = new d(getContext(), cVar, this);
        setOnClickListener(this);
        GxTextBlockTextView gxTextBlockTextView = new GxTextBlockTextView(context);
        this.f30124q = gxTextBlockTextView;
        gxTextBlockTextView.setVisibility(8);
        addView(gxTextBlockTextView, new FrameLayout.LayoutParams(-1, -1, 17));
        gxTextBlockTextView.setGravity(17);
        if (g0.f34473r.i(wVar.l1())) {
            gxTextBlockTextView.setText(wVar.l1());
        }
        M();
    }

    private void N(String str) {
        if ("PhotoEditor".equals(str)) {
            g0.f34462g.a(getContext(), this, this.f30122o.toString(), true, false);
        } else if ("VideoView".equals(str) || "AudioView".equals(str)) {
            setImageDrawable(g0.f34471p.d(getContext(), "VideoView".equals(str) ? "ViewVideo" : "ViewAudio"));
        }
    }

    private void O(String str) {
        String str2;
        str.hashCode();
        switch (str) {
            case "AudioView":
                str2 = "audioStub";
                break;
            case "PhotoEditor":
                str2 = "imageStub";
                break;
            case "VideoView":
                str2 = "videoStub";
                break;
            default:
                throw new IllegalArgumentException("Invalid media control does not have a valid Control Type");
        }
        y4.c.f(this, g0.f34471p.d(getContext(), str2), true);
    }

    private void P(Uri uri, boolean z10) {
        Uri uri2 = this.f30122o;
        this.f30122o = uri;
        if (!j.a(uri, uri2)) {
            this.f30121n.x(this, z10);
        }
        if (uri == null) {
            O(getControlType());
        } else {
            N(getControlType());
        }
        M();
    }

    @Override // com.genexus.android.core.controls.a0, d3.g
    public void C(p3.j jVar) {
        super.C(jVar);
        this.f30125r = false;
        p3.j a10 = y4.c.a(this, "placeholder_image");
        if (a10 != null) {
            if (g0.f34473r.i(a10.r1("placeholder_image"))) {
                this.f30125r = true;
            }
        }
        t.P(this.f30124q, jVar);
        M();
    }

    protected void M() {
        Uri uri;
        if (!o() || this.f30120m.l1().equalsIgnoreCase(this.f30120m.getCaption()) || !isEnabled() || (((uri = this.f30122o) != null && g0.f34473r.i(uri.toString())) || g0.f34473r.i(super.getGxValue()))) {
            this.f30124q.setVisibility(8);
            if (!this.f30126s || this.f30125r) {
                return;
            }
        } else {
            this.f30126s = true;
            this.f30124q.setVisibility(0);
            if (!this.f30125r) {
                setImageViewVisibility(4);
                return;
            } else if (!this.f30120m.w1() && this.f30120m.Q0() != 0) {
                this.f30124q.setGravity(this.f30120m.Q0());
            }
        }
        setImageViewVisibility(0);
    }

    @Override // d3.b
    public String getControlId() {
        return this.f30120m.getName();
    }

    @Override // com.genexus.android.core.controls.a0, k4.b
    public String getControlType() {
        return this.f30120m.X0();
    }

    @Override // com.genexus.android.core.controls.a0, com.genexus.android.core.controls.c1
    public String getGxValue() {
        Uri uri = this.f30122o;
        if (uri != null) {
            return uri.toString();
        }
        return null;
    }

    @Override // k4.b
    public void j(Uri uri, boolean z10, boolean z11) {
        if (z10) {
            P(uri, z11);
        } else {
            g0.f34465j.i(getClass().getName(), "Failed to copy data to a local file.");
        }
        setLoading(false);
        M();
    }

    @Override // d3.b
    public void k(Map map) {
        Uri uri = (Uri) map.get("OutputMediaFile");
        this.f30122o = uri;
        if (uri != null) {
            P(uri, false);
        }
    }

    @Override // d3.b
    public void m(Map map) {
        map.put("OutputMediaFile", this.f30122o);
    }

    @Override // com.genexus.android.core.controls.a0, com.genexus.android.core.controls.c1
    public boolean o() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f30123p.g();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f30123p.d();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        M();
    }

    @Override // com.genexus.android.core.controls.a0, com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        P((str == null || TextUtils.isEmpty(str)) ? null : Uri.parse(str), false);
    }

    @Override // k4.b
    public void setLoadingForCopying(boolean z10) {
        setLoading(z10);
    }
}
