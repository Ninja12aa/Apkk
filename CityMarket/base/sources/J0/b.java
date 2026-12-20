package J0;

import B.q;
import E0.C0583d;
import E0.L;
import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import p253q.C3166k;

/* JADX INFO: compiled from: InputConnectionCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f3371a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(InputConnection inputConnection, boolean z10, c cVar) {
        super(inputConnection, z10);
        this.f3371a = cVar;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        Bundle bundle2;
        d dVarA = d.a(inputContentInfo);
        q qVar = (q) this.f3371a;
        qVar.getClass();
        boolean z10 = false;
        if ((i10 & 1) != 0) {
            try {
                dVarA.f3372a.b();
                Parcelable parcelable = (Parcelable) dVarA.f3372a.c();
                bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle2.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e10) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e10);
            }
        } else {
            bundle2 = bundle;
        }
        ClipDescription description = dVarA.f3372a.getDescription();
        d.b bVar = dVarA.f3372a;
        C0583d.a aVar = new C0583d.a(new ClipData(description, new ClipData.Item(bVar.a())), 2);
        Uri uriK = bVar.k();
        C0583d.c cVar = aVar.f1568a;
        cVar.c(uriK);
        cVar.setExtras(bundle2);
        z10 = L.j((C3166k) qVar.f284b, cVar.b()) == null;
        if (z10) {
            return true;
        }
        return super.commitContent(inputContentInfo, i10, bundle);
    }
}
