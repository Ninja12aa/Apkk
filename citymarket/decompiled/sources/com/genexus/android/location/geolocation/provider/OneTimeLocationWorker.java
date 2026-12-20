package com.genexus.android.location.geolocation.provider;

import aa.k;
import android.content.Context;
import android.location.Location;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.e;
import h4.c;
import ia.g;
import ia.h0;
import ia.t0;
import n9.n;
import n9.o;
import n9.u;
import r9.d;
import r9.i;
import t9.h;
import t9.l;
import u3.g0;
import z9.p;

/* loaded from: classes.dex */
public abstract class OneTimeLocationWorker extends Worker {

    static final class a extends l implements p {

        /* renamed from: e, reason: collision with root package name */
        Object f7753e;

        /* renamed from: f, reason: collision with root package name */
        int f7754f;

        /* renamed from: com.genexus.android.location.geolocation.provider.OneTimeLocationWorker$a$a, reason: collision with other inner class name */
        public static final class C0124a implements c {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f7756a;

            C0124a(d dVar) {
                this.f7756a = dVar;
            }

            @Override // h4.c
            public void onLocationChanged(Location location) {
                if (location == null) {
                    d dVar = this.f7756a;
                    n.a aVar = n.f31755a;
                    dVar.i(n.a(ListenableWorker.a.a()));
                } else {
                    ListenableWorker.a d10 = ListenableWorker.a.d(new e.a().h("oneTimeLocation", x3.c.e(location.getLatitude(), location.getLongitude())).a());
                    k.e(d10, "success(\n               …                        )");
                    this.f7756a.i(n.a(d10));
                    g0.f34464i.a().onLocationChanged(location);
                }
            }
        }

        a(d dVar) {
            super(2, dVar);
        }

        @Override // t9.a
        public final d a(Object obj, d dVar) {
            return OneTimeLocationWorker.this.new a(dVar);
        }

        @Override // t9.a
        public final Object f(Object obj) {
            Object c10;
            d b10;
            Object c11;
            c10 = s9.d.c();
            int i10 = this.f7754f;
            if (i10 == 0) {
                o.b(obj);
                OneTimeLocationWorker oneTimeLocationWorker = OneTimeLocationWorker.this;
                this.f7753e = oneTimeLocationWorker;
                this.f7754f = 1;
                b10 = s9.c.b(this);
                i iVar = new i(b10);
                oneTimeLocationWorker.d().b(new C0124a(iVar));
                oneTimeLocationWorker.d().a();
                obj = iVar.a();
                c11 = s9.d.c();
                if (obj == c11) {
                    h.c(this);
                }
                if (obj == c10) {
                    return c10;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o.b(obj);
            }
            return obj;
        }

        @Override // z9.p
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object n(h0 h0Var, d dVar) {
            return ((a) a(h0Var, dVar)).f(u.f31761a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneTimeLocationWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        k.f(context, "context");
        k.f(workerParameters, "workerParams");
    }

    public abstract v5.e d();

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        return (ListenableWorker.a) g.c(t0.a(), new a(null));
    }
}
