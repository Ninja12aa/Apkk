package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views;

import aa.k;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.i;
import androidx.lifecycle.m;
import androidx.lifecycle.o;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m7.e;
import p7.h;
import q7.g;

/* loaded from: classes3.dex */
public final class YouTubePlayerView extends q7.b implements m {

    /* renamed from: a, reason: collision with root package name */
    private final List f25746a;

    /* renamed from: b, reason: collision with root package name */
    private final b f25747b;

    /* renamed from: c, reason: collision with root package name */
    private final q7.a f25748c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f25749d;

    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25750a;

        static {
            int[] iArr = new int[i.a.values().length];
            try {
                iArr[i.a.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i.a.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[i.a.ON_DESTROY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[i.a.ON_CREATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[i.a.ON_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[i.a.ON_PAUSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[i.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f25750a = iArr;
        }
    }

    public static final class b implements n7.b {
        b() {
        }

        @Override // n7.b
        public void a(View view, z9.a aVar) {
            k.f(view, "fullscreenView");
            k.f(aVar, "exitFullscreen");
            if (YouTubePlayerView.this.f25746a.isEmpty()) {
                throw new IllegalStateException("To enter fullscreen you need to first register a FullscreenListener.");
            }
            Iterator it = YouTubePlayerView.this.f25746a.iterator();
            while (it.hasNext()) {
                ((n7.b) it.next()).a(view, aVar);
            }
        }

        @Override // n7.b
        public void b() {
            if (YouTubePlayerView.this.f25746a.isEmpty()) {
                throw new IllegalStateException("To enter fullscreen you need to first register a FullscreenListener.");
            }
            Iterator it = YouTubePlayerView.this.f25746a.iterator();
            while (it.hasNext()) {
                ((n7.b) it.next()).b();
            }
        }
    }

    public static final class c extends n7.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25752a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ YouTubePlayerView f25753b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f25754c;

        c(String str, YouTubePlayerView youTubePlayerView, boolean z10) {
            this.f25752a = str;
            this.f25753b = youTubePlayerView;
            this.f25754c = z10;
        }

        @Override // n7.a, n7.c
        public void j(e eVar) {
            k.f(eVar, "youTubePlayer");
            String str = this.f25752a;
            if (str != null) {
                h.a(eVar, this.f25753b.f25748c.getCanPlay$core_release() && this.f25754c, str, 0.0f);
            }
            eVar.h(this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public YouTubePlayerView(Context context) {
        this(context, null, 0);
        k.f(context, "context");
    }

    private final void l() {
        this.f25748c.n();
    }

    private final void m() {
        this.f25748c.o();
    }

    @Override // androidx.lifecycle.m
    public void c(o oVar, i.a aVar) {
        k.f(oVar, "source");
        k.f(aVar, Constants.FirelogAnalytics.PARAM_EVENT);
        int i10 = a.f25750a[aVar.ordinal()];
        if (i10 == 1) {
            l();
        } else if (i10 == 2) {
            m();
        } else {
            if (i10 != 3) {
                return;
            }
            n();
        }
    }

    public final boolean getEnableAutomaticInitialization() {
        return this.f25749d;
    }

    public final boolean j(n7.b bVar) {
        k.f(bVar, "fullscreenListener");
        return this.f25746a.add(bVar);
    }

    public final void k(n7.c cVar, o7.a aVar) {
        k.f(cVar, "youTubePlayerListener");
        k.f(aVar, "playerOptions");
        if (this.f25749d) {
            throw new IllegalStateException("YouTubePlayerView: If you want to initialize this view manually, you need to set 'enableAutomaticInitialization' to false.");
        }
        this.f25748c.k(cVar, true, aVar);
    }

    public final void n() {
        this.f25748c.p();
    }

    public final void setCustomPlayerUi(View view) {
        k.f(view, "view");
        this.f25748c.setCustomPlayerUi(view);
    }

    public final void setEnableAutomaticInitialization(boolean z10) {
        this.f25749d = z10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YouTubePlayerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        ViewGroup.LayoutParams b10;
        k.f(context, "context");
        this.f25746a = new ArrayList();
        b bVar = new b();
        this.f25747b = bVar;
        q7.a aVar = new q7.a(context, bVar, null, 0, 12, null);
        this.f25748c = aVar;
        b10 = g.b();
        addView(aVar, b10);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, l7.b.f30579a, 0, 0);
        k.e(obtainStyledAttributes, "context.theme.obtainStyl….YouTubePlayerView, 0, 0)");
        this.f25749d = obtainStyledAttributes.getBoolean(l7.b.f30581c, true);
        boolean z10 = obtainStyledAttributes.getBoolean(l7.b.f30580b, false);
        boolean z11 = obtainStyledAttributes.getBoolean(l7.b.f30582d, true);
        String string = obtainStyledAttributes.getString(l7.b.f30583e);
        obtainStyledAttributes.recycle();
        if (z10 && string == null) {
            throw new IllegalStateException("YouTubePlayerView: videoId is not set but autoPlay is set to true. This combination is not allowed.");
        }
        c cVar = new c(string, this, z10);
        if (this.f25749d) {
            aVar.k(cVar, z11, o7.a.f32155b.a());
        }
    }
}
