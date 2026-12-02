package k0;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11397a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11398b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f11399c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11401e;

    public /* synthetic */ d(String str, Context context, Object obj, int i6, int i7) {
        this.f11397a = i7;
        this.f11398b = str;
        this.f11399c = context;
        this.f11401e = obj;
        this.f11400d = i6;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f11397a) {
            case 0:
                Object[] objArr = {(c) this.f11401e};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                return f.b(this.f11398b, this.f11399c, Collections.unmodifiableList(arrayList), this.f11400d);
            default:
                try {
                    return f.b(this.f11398b, this.f11399c, (ArrayList) this.f11401e, this.f11400d);
                } catch (Throwable unused) {
                    return new e(-3);
                }
        }
    }
}
