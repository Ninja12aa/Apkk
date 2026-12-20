package com.squareup.picasso;

import android.net.NetworkInfo;
import com.squareup.picasso.p;
import com.squareup.picasso.w;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
class q extends ThreadPoolExecutor {

    private static final class a extends FutureTask implements Comparable {

        /* renamed from: a, reason: collision with root package name */
        private final c f25954a;

        a(c cVar) {
            super(cVar, null);
            this.f25954a = cVar;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            p.f r10 = this.f25954a.r();
            p.f r11 = aVar.f25954a.r();
            return r10 == r11 ? this.f25954a.f25837a - aVar.f25954a.f25837a : r11.ordinal() - r10.ordinal();
        }
    }

    q() {
        super(3, 3, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new w.c());
    }

    private void b(int i10) {
        setCorePoolSize(i10);
        setMaximumPoolSize(i10);
    }

    void a(NetworkInfo networkInfo) {
        int i10;
        if (networkInfo == null || !networkInfo.isConnectedOrConnecting()) {
            b(3);
            return;
        }
        int type = networkInfo.getType();
        if (type != 0) {
            if (type == 1 || type == 6 || type == 9) {
                i10 = 4;
                b(i10);
                return;
            }
            b(3);
            return;
        }
        int subtype = networkInfo.getSubtype();
        switch (subtype) {
            case 1:
            case 2:
                b(1);
                break;
            default:
                switch (subtype) {
                    case 12:
                        break;
                    case 13:
                    case 14:
                    case 15:
                    default:
                        b(3);
                        break;
                }
                b(i10);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                i10 = 2;
                b(i10);
                break;
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        a aVar = new a((c) runnable);
        execute(aVar);
        return aVar;
    }
}
