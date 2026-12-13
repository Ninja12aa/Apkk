package b;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.util.Log;
import androidx.lifecycle.G;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: b.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0416b extends PrintDocumentAdapter.LayoutResultCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f9300a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f9301b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PrintDocumentAdapter f9302c;

    public C0416b(Context context, G g2, PrintDocumentAdapter printDocumentAdapter) {
        this.f9300a = context;
        this.f9301b = g2;
        this.f9302c = printDocumentAdapter;
    }

    @Override // android.print.PrintDocumentAdapter.LayoutResultCallback
    public final void onLayoutFinished(PrintDocumentInfo printDocumentInfo, boolean z8) {
        G g2 = this.f9301b;
        try {
            File createTempFile = File.createTempFile("printing", "pdf", this.f9300a.getCacheDir());
            try {
                this.f9302c.onWrite(new PageRange[]{PageRange.ALL_PAGES}, ParcelFileDescriptor.open(createTempFile, 805306368), new CancellationSignal(), new C0415a(this, createTempFile));
            } catch (FileNotFoundException e9) {
                if (!createTempFile.delete()) {
                    Log.e("PDF", "Unable to delete temporary file");
                }
                g2.j(e9.getMessage());
            }
        } catch (IOException e10) {
            g2.j(e10.getMessage());
        }
    }
}
