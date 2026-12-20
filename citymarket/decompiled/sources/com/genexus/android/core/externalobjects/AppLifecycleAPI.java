package com.genexus.android.core.externalobjects;

import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.externalapi.h;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class AppLifecycleAPI extends com.genexus.android.core.externalapi.h {
    private static final MyLifecycleObserver APPLICATION_LIFECYCLE_OBSERVER = new MyLifecycleObserver();
    private static final int APPLICATION_STATE_ACTIVE = 0;
    private static final int APPLICATION_STATE_BACKGROUND = 2;
    private static final int APPLICATION_STATE_INACTIVE = 1;
    private static final int APPLICATION_STATE_NOT_RUNNING = 3;
    private static final String EVENT_APP_STATE_CHANGED = "AppStateChanged";
    public static final String OBJECT_NAME = "GeneXus.SD.AppLifecycle";
    private static final String PROPERTY_APPLICATION_STATE = "ApplicationState";
    private final h.d mGetApplicationState;

    private static class MyLifecycleObserver implements androidx.lifecycle.d {

        /* renamed from: a, reason: collision with root package name */
        private final x2.n0 f7149a;

        /* renamed from: b, reason: collision with root package name */
        private int f7150b;

        class a implements a3.l, ActivityHelper.a, a3.j {

            /* renamed from: a, reason: collision with root package name */
            private boolean f7151a;

            /* renamed from: b, reason: collision with root package name */
            private boolean f7152b;

            /* renamed from: c, reason: collision with root package name */
            private boolean f7153c;

            a() {
            }

            private void d() {
                if (this.f7151a && this.f7152b && this.f7153c) {
                    MyLifecycleObserver.this.i(0);
                }
            }

            @Override // com.genexus.android.core.activities.ActivityHelper.a
            public void a() {
                this.f7152b = true;
                d();
                ActivityHelper.D(this);
            }

            @Override // a3.j
            public void b(s4.j jVar) {
                this.f7153c = true;
                d();
                u3.g0.f34456a.getLifecycle().s(this);
            }

            @Override // a3.l
            public void c(u3.d dVar) {
                this.f7151a = true;
                d();
                u3.g0.f34456a.getLifecycle().u(this);
            }
        }

        private MyLifecycleObserver() {
            this.f7149a = new x2.n0(AppLifecycleAPI.OBJECT_NAME, AppLifecycleAPI.EVENT_APP_STATE_CHANGED);
            this.f7150b = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(int i10) {
            int i11 = this.f7150b;
            if (i11 != i10) {
                this.f7150b = i10;
                this.f7149a.c(Arrays.asList(Integer.valueOf(i11), Integer.valueOf(i10)));
            }
        }

        @Override // androidx.lifecycle.d
        public /* synthetic */ void a(androidx.lifecycle.o oVar) {
            androidx.lifecycle.c.d(this, oVar);
        }

        @Override // androidx.lifecycle.d
        public void b(androidx.lifecycle.o oVar) {
            a aVar = new a();
            u3.g0.f34456a.getLifecycle().q(aVar);
            ActivityHelper.c(aVar);
            u3.g0.f34456a.getLifecycle().o(aVar);
        }

        @Override // androidx.lifecycle.d
        public /* synthetic */ void d(androidx.lifecycle.o oVar) {
            androidx.lifecycle.c.c(this, oVar);
        }

        @Override // androidx.lifecycle.d
        public void e(androidx.lifecycle.o oVar) {
            if (x2.d.B()) {
                return;
            }
            i(2);
        }

        @Override // androidx.lifecycle.d
        public void f(androidx.lifecycle.o oVar) {
            i(3);
        }

        @Override // androidx.lifecycle.d
        public void g(androidx.lifecycle.o oVar) {
            if (this.f7150b != 3) {
                i(0);
            }
        }

        public int j() {
            return this.f7150b;
        }
    }

    public AppLifecycleAPI(x2.m mVar) {
        super(mVar);
        h.d dVar = new h.d() { // from class: com.genexus.android.core.externalobjects.r
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$0;
                lambda$new$0 = AppLifecycleAPI.lambda$new$0(list);
                return lambda$new$0;
            }
        };
        this.mGetApplicationState = dVar;
        addReadonlyPropertyHandler(PROPERTY_APPLICATION_STATE, dVar);
    }

    public static void initialize() {
        androidx.lifecycle.x.l().getLifecycle().a(APPLICATION_LIFECYCLE_OBSERVER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$0(List list) {
        return com.genexus.android.core.externalapi.m.i(Integer.valueOf(APPLICATION_LIFECYCLE_OBSERVER.j()));
    }
}
