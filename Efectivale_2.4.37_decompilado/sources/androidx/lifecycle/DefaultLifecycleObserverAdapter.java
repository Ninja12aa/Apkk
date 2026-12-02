package androidx.lifecycle;

import androidx.lifecycle.e;
import kotlin.Metadata;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements LifecycleEventObserver {

    /* renamed from: b, reason: collision with root package name */
    private final DefaultLifecycleObserver f3722b;

    /* renamed from: e, reason: collision with root package name */
    private final LifecycleEventObserver f3723e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3724a;

        static {
            int[] iArr = new int[e.a.values().length];
            try {
                iArr[e.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[e.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[e.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[e.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f3724a = iArr;
        }
    }

    public DefaultLifecycleObserverAdapter(DefaultLifecycleObserver defaultLifecycleObserver, LifecycleEventObserver lifecycleEventObserver) {
        s5.h.f(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f3722b = defaultLifecycleObserver;
        this.f3723e = lifecycleEventObserver;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void c(LifecycleOwner lifecycleOwner, e.a aVar) {
        s5.h.f(lifecycleOwner, "source");
        s5.h.f(aVar, "event");
        switch (a.f3724a[aVar.ordinal()]) {
            case 1:
                this.f3722b.b(lifecycleOwner);
                break;
            case 2:
                this.f3722b.onStart(lifecycleOwner);
                break;
            case 3:
                this.f3722b.a(lifecycleOwner);
                break;
            case 4:
                this.f3722b.d(lifecycleOwner);
                break;
            case 5:
                this.f3722b.onStop(lifecycleOwner);
                break;
            case 6:
                this.f3722b.onDestroy(lifecycleOwner);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        LifecycleEventObserver lifecycleEventObserver = this.f3723e;
        if (lifecycleEventObserver != null) {
            lifecycleEventObserver.c(lifecycleOwner, aVar);
        }
    }
}
