package p316te;

import androidx.datastore.preferences.protobuf.C1443e;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import org.jetbrains.annotations.NotNull;
import p045cd.b;
import p174kotlin.Metadata;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.time.Duration;
import p174kotlin.time.DurationUnit;
import p395ye.y;

/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\n\b\u0001\u0010\u0002 \u0000*\u0002H\u00012\b\u0012\u0004\u0012\u0002H\u00020\u00032\u00060\u0004j\u0002`\u0005B\u001d\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\r\u0010\u000e\u001a\u00020\u000fH\u0010¢\u0006\u0002\b\u0010R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/TimeoutCoroutine;", "U", "T", "Lkotlinx/coroutines/internal/ScopeCoroutine;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", CrashHianalyticsData.TIME, "", "uCont", "Lkotlin/coroutines/Continuation;", "<init>", "(JLkotlin/coroutines/Continuation;)V", "run", "", "nameString", "", "nameString$kotlinx_coroutines_core", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class T0<U, T extends U> extends y<T> implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f36269e;

    public T0(long j10, @NotNull b<? super U> bVar) {
        super(bVar.getF37585b(), bVar);
        this.f36269e = j10;
    }

    @Override // p316te.C3311w0
    @NotNull
    public final String Y() {
        return super.Y() + "(timeMillis=" + this.f36269e + ')';
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    /* JADX WARN: Instruction removed from duplicated block: B:13:0x002d, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        String string;
        CoroutineContext coroutineContext = this.f36282c;
        O oB = P.b(coroutineContext);
        F f10 = (F) coroutineContext.j(F.f36250c);
        String str = f10 != null ? f10.f36251b : null;
        Q q10 = oB instanceof Q ? (Q) oB : null;
        long j10 = this.f36269e;
        if (q10 != null) {
            Duration.a aVar = Duration.f32970b;
            p174kotlin.time.b.f(j10, DurationUnit.MILLISECONDS);
            string = q10.r();
            if (string == null) {
                string = "Timed out waiting for " + j10 + " ms";
            }
        } else {
            string = "Timed out waiting for " + j10 + " ms";
        }
        if (str != null) {
            StringBuilder sbQ = C1443e.q("Coroutine \"", str, "\" ");
            if (string.length() > 0) {
                char lowerCase = Character.toLowerCase(string.charAt(0));
                String strSubstring = string.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                string = lowerCase + strSubstring;
            }
            sbQ.append(string);
            string = sbQ.toString();
        }
        z(new S0(string, this));
    }
}
