package c8;

import Z6.q;
import android.print.PrintDocumentInfo;
import b5.m;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final class a implements q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9855a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9856b;

    public /* synthetic */ a(Object obj, int i9) {
        this.f9855a = i9;
        this.f9856b = obj;
    }

    @Override // Z6.q
    public final void a(Object obj, String str, String str2) {
        switch (this.f9855a) {
            case 0:
                ((f) this.f9856b).a(str2);
                break;
            case 1:
                Map hashMap = new HashMap();
                if (str2 == null) {
                    str2 = "An unknown error occurred";
                }
                if (obj instanceof Map) {
                    hashMap = (Map) obj;
                }
                ((TaskCompletionSource) ((m) this.f9856b).f9451b).setException(new g7.e(str, str2, hashMap));
                break;
            default:
                ((CountDownLatch) this.f9856b).countDown();
                break;
        }
    }

    @Override // Z6.q
    public final void b() {
        switch (this.f9855a) {
            case 0:
                ((f) this.f9856b).a("notImplemented");
                break;
            case 1:
                break;
            default:
                ((CountDownLatch) this.f9856b).countDown();
                break;
        }
    }

    @Override // Z6.q
    public final void c(Object obj) {
        switch (this.f9855a) {
            case 0:
                boolean z8 = obj instanceof byte[];
                f fVar = (f) this.f9856b;
                if (!z8) {
                    fVar.a("Unknown data received");
                    break;
                } else {
                    fVar.f9873d = (byte[]) obj;
                    fVar.f9875f.onLayoutFinished(new PrintDocumentInfo.Builder(fVar.f9874e).setContentType(0).build(), true);
                    break;
                }
            case 1:
                ((TaskCompletionSource) ((m) this.f9856b).f9451b).setResult(obj);
                break;
            default:
                ((CountDownLatch) this.f9856b).countDown();
                break;
        }
    }

    private final void d() {
    }
}
