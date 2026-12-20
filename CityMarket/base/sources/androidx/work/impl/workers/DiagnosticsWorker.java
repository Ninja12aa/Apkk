package androidx.work.impl.workers;

import N1.C;
import V1.i;
import V1.m;
import V1.s;
import V1.w;
import Y1.b;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.k;
import androidx.work.l;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsWorker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", Constants.PARAMETERS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(@NotNull Context context, @NotNull WorkerParameters parameters) {
        super(context, parameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    @NotNull
    public final k.a doWork() {
        C cB = C.b(getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(cB, "getInstance(applicationContext)");
        WorkDatabase workDatabase = cB.f4883c;
        Intrinsics.checkNotNullExpressionValue(workDatabase, "workManager.workDatabase");
        s sVarV = workDatabase.v();
        m mVarT = workDatabase.t();
        w wVarW = workDatabase.w();
        i iVarS = workDatabase.s();
        ArrayList arrayListF = sVarV.f(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        ArrayList arrayListM = sVarV.m();
        ArrayList arrayListB = sVarV.b();
        if (!arrayListF.isEmpty()) {
            l lVarE = l.e();
            String str = b.f9876a;
            lVarE.f(str, "Recently completed work:\n\n");
            l.e().f(str, b.a(mVarT, wVarW, iVarS, arrayListF));
        }
        if (!arrayListM.isEmpty()) {
            l lVarE2 = l.e();
            String str2 = b.f9876a;
            lVarE2.f(str2, "Running work:\n\n");
            l.e().f(str2, b.a(mVarT, wVarW, iVarS, arrayListM));
        }
        if (!arrayListB.isEmpty()) {
            l lVarE3 = l.e();
            String str3 = b.f9876a;
            lVarE3.f(str3, "Enqueued work:\n\n");
            l.e().f(str3, b.a(mVarT, wVarW, iVarS, arrayListB));
        }
        k.a.c cVar = new k.a.c();
        Intrinsics.checkNotNullExpressionValue(cVar, "success()");
        return cVar;
    }
}
