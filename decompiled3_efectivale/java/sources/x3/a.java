package x3;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.g;
import com.google.firebase.crashlytics.internal.unity.UnityVersionProvider;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a implements UnityVersionProvider {

    /* renamed from: a, reason: collision with root package name */
    private final Context f15456a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f15457b = false;

    /* renamed from: c, reason: collision with root package name */
    private String f15458c;

    public a(Context context) {
        this.f15456a = context;
    }

    @Override // com.google.firebase.crashlytics.internal.unity.UnityVersionProvider
    public String a() {
        if (!this.f15457b) {
            this.f15458c = g.z(this.f15456a);
            this.f15457b = true;
        }
        String str = this.f15458c;
        if (str != null) {
            return str;
        }
        return null;
    }
}
