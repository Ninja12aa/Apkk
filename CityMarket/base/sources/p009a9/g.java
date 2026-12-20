package p009a9;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.DocumentsContract;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.q;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.G;

/* JADX INFO: compiled from: FileUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@e(c = "com.mr.flutter.plugin.filepicker.FileUtils$processFiles$1", f = "FileUtils.kt", l = {}, m = "invokeSuspend", v = 2)
public final class g extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f10640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f10641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f10642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f10644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f10645f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Intent intent, c cVar, Activity activity, int i10, boolean z10, String str, b<? super g> bVar) {
        super(2, bVar);
        this.f10640a = intent;
        this.f10641b = cVar;
        this.f10642c = activity;
        this.f10643d = i10;
        this.f10644e = z10;
        this.f10645f = str;
    }

    @Override // p077ed.a
    public final b<Unit> create(Object obj, b<?> bVar) {
        return new g(this.f10640a, this.f10641b, this.f10642c, this.f10643d, this.f10644e, this.f10645f, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((g) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        c cVar = this.f10641b;
        Intent intent = this.f10640a;
        if (intent == null) {
            cVar.b("unknown_activity", "Unknown activity error, please fill an issue.");
            return Unit.f31176a;
        }
        ArrayList arrayList = new ArrayList();
        try {
            ClipData clipData = intent.getClipData();
            int i10 = this.f10643d;
            boolean z10 = this.f10644e;
            Activity activity = this.f10642c;
            if (clipData != null) {
                ClipData clipData2 = intent.getClipData();
                Intrinsics.c(clipData2);
                int itemCount = clipData2.getItemCount();
                for (int i11 = 0; i11 < itemCount; i11++) {
                    ClipData clipData3 = intent.getClipData();
                    Intrinsics.c(clipData3);
                    Uri uri = clipData3.getItemAt(i11).getUri();
                    f fVar = f.f10638a;
                    Intrinsics.c(uri);
                    f.a(fVar, activity, f.b(fVar, activity, uri, i10), z10, arrayList);
                }
                cVar.c(arrayList);
            } else if (intent.getData() != null) {
                f fVar2 = f.f10638a;
                Uri data = intent.getData();
                Intrinsics.c(data);
                Uri uriB = f.b(fVar2, activity, data, i10);
                if (Intrinsics.a(this.f10645f, "dir")) {
                    Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uriB, DocumentsContract.getTreeDocumentId(uriB));
                    Intrinsics.checkNotNullExpressionValue(uriBuildDocumentUriUsingTree, "buildDocumentUriUsingTree(...)");
                    String strF = f.f(activity, uriBuildDocumentUriUsingTree);
                    if (strF != null) {
                        cVar.c(strF);
                    } else {
                        cVar.b("unknown_path", "Failed to retrieve directory path.");
                    }
                } else {
                    f.a(fVar2, activity, uriB, z10, arrayList);
                    if (arrayList.isEmpty()) {
                        cVar.b("unknown_path", "Failed to retrieve path.");
                    } else {
                        cVar.c(arrayList);
                    }
                }
            } else {
                Bundle extras = intent.getExtras();
                if (extras == null || !extras.containsKey("selectedItems")) {
                    cVar.b("unknown_activity", "Unknown activity error, please fill an issue.");
                } else {
                    f fVar3 = f.f10638a;
                    Bundle extras2 = intent.getExtras();
                    Intrinsics.c(extras2);
                    fVar3.getClass();
                    ArrayList parcelableArrayList = Build.VERSION.SDK_INT >= 33 ? extras2.getParcelableArrayList("selectedItems", Parcelable.class) : extras2.getParcelableArrayList("selectedItems");
                    if (parcelableArrayList != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : parcelableArrayList) {
                            if (obj2 instanceof Uri) {
                                arrayList2.add(obj2);
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            f.a(f.f10638a, activity, (Uri) it.next(), z10, arrayList);
                        }
                    }
                    cVar.c(arrayList);
                }
            }
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            cVar.b("file_picker_error", message);
        }
        return Unit.f31176a;
    }
}
