package androidx.appcompat.app;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: AlertController.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlertController f11010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f11011b;

    public c(AlertController.b bVar, AlertController alertController) {
        this.f11011b = bVar;
        this.f11010a = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        AlertController.b bVar = this.f11011b;
        DialogInterface.OnClickListener onClickListener = bVar.f10998w;
        AlertController alertController = this.f11010a;
        onClickListener.onClick(alertController.f10935b, i10);
        if (bVar.f10969G) {
            return;
        }
        alertController.f10935b.dismiss();
    }
}
