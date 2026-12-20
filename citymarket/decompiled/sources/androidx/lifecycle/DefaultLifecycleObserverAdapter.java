package androidx.lifecycle;

import androidx.lifecycle.i;
import com.google.firebase.messaging.Constants;

/* loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements m {

    /* renamed from: a, reason: collision with root package name */
    private final d f3817a;

    /* renamed from: b, reason: collision with root package name */
    private final m f3818b;

    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3819a;

        static {
            int[] iArr = new int[i.a.values().length];
            try {
                iArr[i.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[i.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[i.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[i.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[i.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[i.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f3819a = iArr;
        }
    }

    public DefaultLifecycleObserverAdapter(d dVar, m mVar) {
        aa.k.f(dVar, "defaultLifecycleObserver");
        this.f3817a = dVar;
        this.f3818b = mVar;
    }

    @Override // androidx.lifecycle.m
    public void c(o oVar, i.a aVar) {
        aa.k.f(oVar, "source");
        aa.k.f(aVar, Constants.FirelogAnalytics.PARAM_EVENT);
        switch (a.f3819a[aVar.ordinal()]) {
            case 1:
                this.f3817a.b(oVar);
                break;
            case 2:
                this.f3817a.g(oVar);
                break;
            case 3:
                this.f3817a.a(oVar);
                break;
            case 4:
                this.f3817a.d(oVar);
                break;
            case 5:
                this.f3817a.e(oVar);
                break;
            case 6:
                this.f3817a.f(oVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        m mVar = this.f3818b;
        if (mVar != null) {
            mVar.c(oVar, aVar);
        }
    }
}
