package p293s7;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProcessDetailsProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ls7/h;", "", "<init>", "()V", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final h f35830a = new h();

    private h() {
    }

    public static v a(h hVar, String processName, int i10, int i11, int i12) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        hVar.getClass();
        Intrinsics.checkNotNullParameter(processName, "processName");
        v.b bVar = new v.b();
        if (processName == null) {
            throw new NullPointerException("Null processName");
        }
        bVar.f22029a = processName;
        bVar.f22030b = i10;
        byte b10 = (byte) (bVar.f22033e | 1);
        bVar.f22031c = i11;
        bVar.f22032d = false;
        bVar.f22033e = (byte) (((byte) (b10 | 2)) | 4);
        v vVarA = bVar.a();
        Intrinsics.checkNotNullExpressionValue(vVarA, "build(...)");
        return vVarA;
    }

    @NotNull
    public static ArrayList b(@NotNull Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            runningAppProcesses = EmptyList.f31207a;
        }
        ArrayList arrayListG = CollectionsKt.G(runningAppProcesses);
        ArrayList<ActivityManager.RunningAppProcessInfo> arrayList = new ArrayList();
        for (Object obj : arrayListG) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i10) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(q.m(arrayList, 10));
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : arrayList) {
            v.b bVar = new v.b();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                throw new NullPointerException("Null processName");
            }
            bVar.f22029a = str2;
            bVar.f22030b = runningAppProcessInfo.pid;
            byte b10 = (byte) (bVar.f22033e | 1);
            bVar.f22031c = runningAppProcessInfo.importance;
            bVar.f22033e = (byte) (b10 | 2);
            bVar.f22032d = Intrinsics.a(str2, str);
            bVar.f22033e = (byte) (bVar.f22033e | 4);
            arrayList2.add(bVar.a());
        }
        return arrayList2;
    }

    @NotNull
    public final CrashlyticsReport.f.d.a.c c(@NotNull Context context) {
        Object next;
        String processName;
        Intrinsics.checkNotNullParameter(context, "context");
        int iMyPid = Process.myPid();
        Iterator it = b(context).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((CrashlyticsReport.f.d.a.c) next).b() != iMyPid);
        CrashlyticsReport.f.d.a.c cVar = (CrashlyticsReport.f.d.a.c) next;
        if (cVar != null) {
            return cVar;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 33) {
            processName = Process.myProcessName();
            Intrinsics.c(processName);
        } else if (i10 < 28 || (processName = Application.getProcessName()) == null) {
            processName = "";
        }
        return a(this, processName, iMyPid, 0, 12);
    }
}
