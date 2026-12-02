package x3;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.g;
import com.google.firebase.crashlytics.internal.unity.UnityVersionProvider;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements UnityVersionProvider {

    /* renamed from: a, reason: collision with root package name */
    private final Context f15470a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f15471b = false;

    /* renamed from: c, reason: collision with root package name */
    private String f15472c;

    public a(Context context) {
        this.f15470a = context;
    }

    @Override // com.google.firebase.crashlytics.internal.unity.UnityVersionProvider
    public String a() {
        if (!this.f15471b) {
            this.f15472c = g.z(this.f15470a);
            this.f15471b = true;
        }
        String str = this.f15472c;
        if (str != null) {
            return str;
        }
        return null;
    }
}
