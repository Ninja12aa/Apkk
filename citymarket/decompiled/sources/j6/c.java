package j6;

import android.content.Context;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import g3.q;
import java.util.List;
import k3.w;
import p3.j;
import p3.l;
import u3.g0;

/* loaded from: classes.dex */
public class c extends LottieAnimationView implements j5.h, d3.d {

    /* renamed from: q, reason: collision with root package name */
    private final Context f29730q;

    /* renamed from: r, reason: collision with root package name */
    private final w f29731r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f29732s;

    public c(Context context, d5.c cVar, w wVar) {
        super(context);
        this.f29732s = false;
        this.f29730q = context;
        this.f29731r = wVar;
    }

    private void Y() {
        float progress = getProgress();
        if (progress != 0.0f && progress < 0.9f) {
            this.f29732s = true;
        }
        R();
    }

    private void Z() {
        if (getProgress() == 0.0f || !this.f29732s) {
            S();
        } else {
            T();
        }
        this.f29732s = false;
    }

    private void a0(String str, boolean z10) {
        l e10 = g0.f34475t.e();
        if (e10 == null) {
            g0.f34465j.c("No current theme set for animation: " + str);
            return;
        }
        j e11 = e10.e(str);
        if (e11 == null) {
            g0.f34465j.c("Animation class not found: " + str);
            return;
        }
        if (e11.k("idAnimationType").equals("idNative")) {
            g0.f34465j.c("Animation class can't be Native: " + str);
            return;
        }
        String c10 = g0.f34457b.c(str);
        if (!g0.f34457b.b(c10)) {
            g0.f34465j.c("Lottie file not found: " + c10);
            return;
        }
        setAnimation(c10);
        g0.f34465j.b("setAnimation " + str);
        g0.f34465j.b("getProgress " + getProgress());
        setProgress(0.0f);
        setScaleType(ImageView.ScaleType.FIT_CENTER);
        setRepeatCount(z10 ? -1 : 0);
    }

    private void setProgress(double d10) {
        this.f29732s = true;
        setProgress((float) d10);
    }

    @Override // d3.d
    public /* synthetic */ void B(String str, q.b bVar) {
        d3.c.c(this, str, bVar);
    }

    @Override // d3.d
    public /* synthetic */ q.b r(String str) {
        return d3.c.b(this, str);
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        if ("Play".equalsIgnoreCase(str)) {
            if (list.size() >= 2) {
                setProgress((float) ((q.b) list.get(0)).e(0.0d));
                setMaxProgress((float) ((q.b) list.get(1)).e(1.0d));
            }
            if (list.size() >= 1) {
                setProgress(0.0f);
                setMaxProgress((float) ((q.b) list.get(0)).e(1.0d));
            }
            Z();
            return null;
        }
        if ("Pause".equalsIgnoreCase(str)) {
            Y();
            return null;
        }
        if ("SetAnimation".equalsIgnoreCase(str) && list.size() >= 2) {
            a0(((q.b) list.get(0)).l(), ((q.b) list.get(1)).b().booleanValue());
            return null;
        }
        if (!"SetProgress".equalsIgnoreCase(str) || list.size() < 1) {
            return null;
        }
        setProgress(((q.b) list.get(0)).e(0.0d));
        return null;
    }
}
