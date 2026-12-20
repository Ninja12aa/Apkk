package m4;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.genexus.android.core.controls.GxImageViewStatic;
import com.genexus.android.core.controls.c1;
import g3.q;
import java.util.List;
import java.util.Map;
import k3.w;
import u3.g0;
import x3.v;
import y3.n2;

/* loaded from: classes.dex */
public class k extends FrameLayout implements c1, d3.b, d3.d, k4.b {

    /* renamed from: a, reason: collision with root package name */
    private m f31044a;

    /* renamed from: b, reason: collision with root package name */
    private final ViewGroup.LayoutParams f31045b;

    /* renamed from: c, reason: collision with root package name */
    private final w f31046c;

    /* renamed from: d, reason: collision with root package name */
    private final d5.c f31047d;

    /* renamed from: e, reason: collision with root package name */
    private final k4.d f31048e;

    /* renamed from: f, reason: collision with root package name */
    private Uri f31049f;

    /* renamed from: g, reason: collision with root package name */
    private int f31050g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f31051h;

    /* renamed from: i, reason: collision with root package name */
    private int f31052i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f31053j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f31054k;

    /* renamed from: l, reason: collision with root package name */
    private String f31055l;

    /* renamed from: m, reason: collision with root package name */
    private String f31056m;

    /* renamed from: n, reason: collision with root package name */
    private String f31057n;

    /* renamed from: o, reason: collision with root package name */
    private String f31058o;

    public k(Context context, d5.c cVar, w wVar) {
        super(context);
        this.f31050g = 0;
        this.f31051h = true;
        this.f31052i = 100;
        this.f31053j = false;
        this.f31054k = false;
        this.f31055l = "";
        this.f31056m = "";
        this.f31057n = "";
        this.f31058o = "";
        this.f31046c = wVar;
        this.f31047d = cVar;
        this.f31048e = new k4.d(context, cVar, this);
        this.f31045b = new FrameLayout.LayoutParams(-1, -1, wVar.Q0());
        q(wVar.W0());
        setOnClickListener(new View.OnClickListener() { // from class: m4.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                k.this.w(view);
            }
        });
    }

    private int getCurrentPosition() {
        m mVar = this.f31044a;
        if (mVar != null) {
            this.f31050g = mVar.g();
        }
        return this.f31050g;
    }

    private String h(String str, String str2) {
        if (!g0.f34473r.i(str) || str.equalsIgnoreCase("(none)")) {
            return null;
        }
        if (!g0.f34473r.i(str2)) {
            return str;
        }
        return str + "." + str2;
    }

    private String n(String str) {
        return "@VideoControl" + str;
    }

    private void s() {
        m mVar = this.f31044a;
        if (mVar != null) {
            mVar.destroy();
            this.f31044a = null;
        }
        removeAllViews();
        GxImageViewStatic gxImageViewStatic = new GxImageViewStatic(getContext(), null, null);
        Drawable c10 = this.f31055l.isEmpty() ? null : g0.f34471p.c(getContext(), this.f31055l);
        if (c10 == null) {
            c10 = g0.f34471p.d(getContext(), "videoStub");
        }
        y4.c.f(gxImageViewStatic, c10, true);
        addView(gxImageViewStatic, this.f31045b);
    }

    private void setCurrentPosition(int i10) {
        m mVar = this.f31044a;
        if (mVar != null) {
            this.f31050g = i10;
            mVar.c(i10);
        }
    }

    private void t() {
        if (!n2.k(this.f31049f.toString()) && !this.f31049f.toString().contains("://")) {
            this.f31049f = Uri.parse(g0.f34456a.get().f27247h.i(this.f31049f.toString()));
        }
        m mVar = this.f31044a;
        if (mVar instanceof i) {
            mVar.h(this.f31049f);
            return;
        }
        if (mVar != null) {
            mVar.destroy();
        }
        removeAllViews();
        i iVar = new i(getContext(), this.f31046c, this.f31049f, this.f31050g, this.f31051h, this.f31052i, this.f31053j, this.f31054k, this.f31056m, this.f31048e, this);
        this.f31044a = iVar;
        addView((View) n5.d.a(i.class, iVar), this.f31045b);
    }

    private void u() {
        if (n.a(this.f31049f.toString()) == null) {
            s();
            g0.f34465j.i("VideoControl", "Invalid YouTube video URL.");
            return;
        }
        m mVar = this.f31044a;
        if (mVar instanceof l) {
            mVar.h(this.f31049f);
            return;
        }
        if (mVar != null) {
            mVar.destroy();
        }
        removeAllViews();
        l lVar = new l(getContext(), this.f31049f, this.f31053j);
        this.f31044a = lVar;
        addView((View) n5.d.a(l.class, lVar), this.f31045b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(View view) {
        if (o()) {
            Uri uri = this.f31049f;
            if (uri == null || uri.toString().isEmpty()) {
                this.f31048e.g();
            }
        }
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        if (this.f31044a == null) {
            g0.f34465j.c("VideoView is not set up yet");
            return;
        }
        str.hashCode();
        switch (str) {
            case "ShowPlaybackControls":
            case "ThumbnailAtt":
            case "PlayInFullScreen":
            case "PlaceholderImage":
                return;
            case "Autoplay":
                boolean booleanValue = bVar.b().booleanValue();
                this.f31053j = booleanValue;
                this.f31044a.a(booleanValue);
                return;
            case "PlaybackRate":
                int h10 = bVar.h();
                this.f31052i = h10;
                this.f31044a.b(h10);
                return;
            default:
                throw new IllegalArgumentException(String.format("Unknown run-time property %s", str));
        }
    }

    @Override // d3.b
    public String getControlId() {
        return this.f31046c.getName();
    }

    @Override // k4.b
    public String getControlType() {
        return "VideoView";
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
        Uri uri = this.f31049f;
        if (uri == null) {
            return null;
        }
        return uri.toString();
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return this;
    }

    @Override // k4.b
    public void j(Uri uri, boolean z10, boolean z11) {
        if (z10) {
            setGxValue(uri == null ? null : uri.toString());
        } else {
            g0.f34465j.i(getClass().getName(), "Failed to copy data to a local file.");
        }
    }

    @Override // d3.b
    public void k(Map map) {
        Object obj = map.get("CurrentPosition");
        setCurrentPosition(obj == null ? 0 : ((Integer) obj).intValue());
    }

    @Override // d3.b
    public void m(Map map) {
        map.put("CurrentPosition", Integer.valueOf(getCurrentPosition()));
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return isEnabled() && !this.f31046c.u1((short) 2, (short) 1);
    }

    public void q(k3.m mVar) {
        this.f31051h = !mVar.k(n("ShowPlaybackControls")).equalsIgnoreCase("Never");
        this.f31052i = mVar.y(n("PlaybackRate"));
        this.f31053j = mVar.R(n("Autoplay"));
        this.f31054k = mVar.k(n("PlayInFullScreen")).equalsIgnoreCase("Yes");
        this.f31056m = mVar.k(n("ThumbnailAtt"));
        String k10 = mVar.k(n("ThumbnailFieldSpecifier"));
        this.f31057n = k10;
        this.f31058o = h(this.f31056m, k10);
        this.f31055l = l3.i.g(mVar.k(n("PlaceholderImage")));
    }

    @Override // d3.d
    public q.b r(String str) {
        str.hashCode();
        switch (str) {
            case "ShowPlaybackControls":
                return q.b.G(this.f31051h ? "interaction" : "never");
            case "ThumbnailAtt":
                return q.b.G(this.f31056m);
            case "PlayInFullScreen":
                return q.b.G(this.f31054k ? "yes" : "no");
            case "Autoplay":
                return q.b.t(this.f31053j);
            case "PlaybackRate":
                return q.b.E(this.f31052i);
            case "PlaceholderImage":
                return q.b.G(this.f31055l);
            default:
                throw new IllegalArgumentException(String.format("Unknown property %s", str));
        }
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        Uri uri = this.f31049f;
        String uri2 = uri == null ? "" : uri.toString();
        if (TextUtils.isEmpty(str)) {
            s();
        }
        if ((v.d(str) || v.d(uri2)) && !uri2.equalsIgnoreCase(str)) {
            this.f31049f = str == null ? null : Uri.parse(str);
            this.f31047d.v(this, true, str);
            if (n.d(str)) {
                u();
            } else {
                t();
            }
        }
    }

    @Override // k4.b
    public void setLoadingForCopying(boolean z10) {
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        if (this.f31044a == null) {
            g0.f34465j.c("VideoView is not set up yet");
            return null;
        }
        str.hashCode();
        switch (str) {
            case "Play":
                this.f31044a.e();
                return null;
            case "Seek":
                if (list.size() == 1) {
                    int h10 = ((q.b) list.get(0)).h();
                    this.f31044a.c(h10 >= 0 ? h10 : 0);
                    return null;
                }
                break;
            case "Stop":
                this.f31044a.d();
                return null;
            case "Pause":
                this.f31044a.f();
                return null;
        }
        throw new IllegalArgumentException(String.format("Unknown method %s/%s", str, Integer.valueOf(list.size())));
    }
}
