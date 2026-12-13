package b;

import Z6.r;
import android.print.PageRange;
import android.print.PrintDocumentAdapter;
import android.util.Log;
import androidx.lifecycle.G;
import b5.m;
import c8.e;
import c8.f;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: b.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0415a extends PrintDocumentAdapter.WriteResultCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ File f9298a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0416b f9299b;

    public C0415a(C0416b c0416b, File file) {
        this.f9299b = c0416b;
        this.f9298a = file;
    }

    @Override // android.print.PrintDocumentAdapter.WriteResultCallback
    public final void onWriteFinished(PageRange[] pageRangeArr) {
        byte[] bArr;
        FileInputStream fileInputStream;
        super.onWriteFinished(pageRangeArr);
        int length = pageRangeArr.length;
        C0416b c0416b = this.f9299b;
        File file = this.f9298a;
        if (length == 0) {
            if (!file.delete()) {
                Log.e("PDF", "Unable to delete temporary file");
            }
            c0416b.f9301b.j("No page created");
        }
        G g2 = c0416b.f9301b;
        g2.getClass();
        try {
            bArr = new byte[(int) file.length()];
            fileInputStream = new FileInputStream(file);
            try {
            } finally {
            }
        } catch (IOException e9) {
            g2.j(e9.getMessage());
        }
        if (fileInputStream.read(bArr) == -1) {
            throw new IOException("EOF reached while trying to read the whole file");
        }
        fileInputStream.close();
        f fVar = ((e) g2.f9048b).f9868d;
        m mVar = fVar.f9871b;
        mVar.getClass();
        HashMap hashMap = new HashMap();
        hashMap.put("doc", bArr);
        hashMap.put("job", Integer.valueOf(fVar.f9876g));
        ((r) mVar.f9452c).a("onHtmlRendered", hashMap, null);
        if (file.delete()) {
            return;
        }
        Log.e("PDF", "Unable to delete temporary file");
    }
}
