package L1;

import com.facebook.appevents.UserDataStore;
import com.facebook.appevents.suggestedevents.ViewOnClickListener;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2331S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ String f2332T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ String f2333U;

    public /* synthetic */ a(int i5, String str, String str2) {
        this.f2331S = i5;
        this.f2332T = str;
        this.f2333U = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2331S) {
            case 0:
                ViewOnClickListener.Companion.queryHistoryAndProcess$lambda$0(this.f2332T, this.f2333U);
                break;
            default:
                UserDataStore.writeDataIntoCache$lambda$0(this.f2332T, this.f2333U);
                break;
        }
    }
}
