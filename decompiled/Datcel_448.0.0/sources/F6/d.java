package F6;

import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2255a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2256b;

    public /* synthetic */ d(Object obj, int i9) {
        this.f2255a = i9;
        this.f2256b = obj;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        Object obj2 = this.f2256b;
        switch (this.f2255a) {
            case 0:
                ((c) obj2).invoke(obj);
                break;
            case 1:
                ((c) obj2).invoke(obj);
                break;
            case 2:
                int i9 = HiddenActivity.f8861c;
                ((Y.c) obj2).invoke(obj);
                break;
            case 3:
                int i10 = HiddenActivity.f8861c;
                ((Y.c) obj2).invoke(obj);
                break;
            case 4:
                int i11 = HiddenActivity.f8861c;
                ((Y.c) obj2).invoke(obj);
                break;
            case 5:
                int i12 = HiddenActivity.f8861c;
                ((Y.c) obj2).invoke(obj);
                break;
            default:
                ((TaskCompletionSource) obj2).setResult(obj);
                break;
        }
    }
}
