package R;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class e implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5639a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f5640b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f5641c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5642d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5643e;

    public /* synthetic */ e(String str, Context context, Object obj, int i9, int i10) {
        this.f5639a = i10;
        this.f5640b = str;
        this.f5641c = context;
        this.f5643e = obj;
        this.f5642d = i9;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f5639a) {
            case 0:
                Object[] objArr = {(d) this.f5643e};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                return h.b(this.f5640b, this.f5641c, Collections.unmodifiableList(arrayList), this.f5642d);
            default:
                try {
                    return h.b(this.f5640b, this.f5641c, (ArrayList) this.f5643e, this.f5642d);
                } catch (Throwable unused) {
                    return new g(-3);
                }
        }
    }
}
