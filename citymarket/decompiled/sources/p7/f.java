package p7;

import aa.k;
import com.google.firebase.messaging.Constants;

/* loaded from: classes3.dex */
public final class f extends n7.a {

    /* renamed from: a, reason: collision with root package name */
    private boolean f32672a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f32673b;

    /* renamed from: c, reason: collision with root package name */
    private m7.c f32674c;

    /* renamed from: d, reason: collision with root package name */
    private String f32675d;

    /* renamed from: e, reason: collision with root package name */
    private float f32676e;

    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32677a;

        static {
            int[] iArr = new int[m7.d.values().length];
            try {
                iArr[m7.d.ENDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m7.d.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m7.d.PLAYING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32677a = iArr;
        }
    }

    @Override // n7.a, n7.c
    public void a(m7.e eVar, String str) {
        k.f(eVar, "youTubePlayer");
        k.f(str, "videoId");
        this.f32675d = str;
    }

    @Override // n7.a, n7.c
    public void b(m7.e eVar, m7.c cVar) {
        k.f(eVar, "youTubePlayer");
        k.f(cVar, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        if (cVar == m7.c.HTML_5_PLAYER) {
            this.f32674c = cVar;
        }
    }

    @Override // n7.a, n7.c
    public void d(m7.e eVar, float f10) {
        k.f(eVar, "youTubePlayer");
        this.f32676e = f10;
    }

    @Override // n7.a, n7.c
    public void g(m7.e eVar, m7.d dVar) {
        k.f(eVar, "youTubePlayer");
        k.f(dVar, "state");
        int i10 = a.f32677a[dVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            this.f32673b = false;
        } else {
            if (i10 != 3) {
                return;
            }
            this.f32673b = true;
        }
    }

    public final void k() {
        this.f32672a = true;
    }

    public final void l() {
        this.f32672a = false;
    }

    public final void m(m7.e eVar) {
        k.f(eVar, "youTubePlayer");
        String str = this.f32675d;
        if (str == null) {
            return;
        }
        boolean z10 = this.f32673b;
        if (z10 && this.f32674c == m7.c.HTML_5_PLAYER) {
            h.a(eVar, this.f32672a, str, this.f32676e);
        } else if (!z10 && this.f32674c == m7.c.HTML_5_PLAYER) {
            eVar.d(str, this.f32676e);
        }
        this.f32674c = null;
    }
}
