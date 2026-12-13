package A6;

import I7.p;
import Q7.C;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcelable;
import android.provider.DocumentsContract;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l0.AbstractActivityC0918A;
import org.apache.tika.metadata.TikaCoreProperties;
import r2.AbstractC1198l;
import u7.AbstractC1330t;
import x7.C1502k;
import y7.o;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class i extends B7.i implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f149a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f150b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0918A f151c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f153e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f154f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Intent intent, c cVar, AbstractActivityC0918A abstractActivityC0918A, int i9, boolean z8, String str, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f149a = intent;
        this.f150b = cVar;
        this.f151c = abstractActivityC0918A;
        this.f152d = i9;
        this.f153e = z8;
        this.f154f = str;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        String str = this.f154f;
        return new i(this.f149a, this.f150b, this.f151c, this.f152d, this.f153e, str, interfaceC1572f);
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((C) obj, (InterfaceC1572f) obj2);
        C1502k c1502k = C1502k.f17666a;
        iVar.invokeSuspend(c1502k);
        return c1502k;
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        String str;
        List list;
        String separator;
        String concat;
        List list2;
        A7.a aVar = A7.a.f168a;
        p8.a.B(obj);
        C1502k c1502k = C1502k.f17666a;
        c cVar = this.f150b;
        Intent intent = this.f149a;
        if (intent == null) {
            cVar.b("unknown_activity", "Unknown activity error, please fill an issue.");
            return c1502k;
        }
        ArrayList arrayList = new ArrayList();
        ClipData clipData = intent.getClipData();
        int i9 = this.f152d;
        boolean z8 = this.f153e;
        AbstractActivityC0918A context = this.f151c;
        if (clipData != null) {
            ClipData clipData2 = intent.getClipData();
            kotlin.jvm.internal.k.c(clipData2);
            int itemCount = clipData2.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                ClipData clipData3 = intent.getClipData();
                kotlin.jvm.internal.k.c(clipData3);
                Uri uri = clipData3.getItemAt(i10).getUri();
                kotlin.jvm.internal.k.c(uri);
                j.a(context, j.b(context, uri, i9), z8, arrayList);
            }
            cVar.c(arrayList);
            return c1502k;
        }
        if (intent.getData() == null) {
            Bundle extras = intent.getExtras();
            if (extras == null || !extras.containsKey("selectedItems")) {
                cVar.b("unknown_activity", "Unknown activity error, please fill an issue.");
                return c1502k;
            }
            Bundle extras2 = intent.getExtras();
            kotlin.jvm.internal.k.c(extras2);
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
                    j.a(context, (Uri) it.next(), z8, arrayList);
                }
            }
            cVar.c(arrayList);
            return c1502k;
        }
        Uri data = intent.getData();
        kotlin.jvm.internal.k.c(data);
        Uri b9 = j.b(context, data, i9);
        if (!this.f154f.equals("dir")) {
            j.a(context, b9, z8, arrayList);
            if (arrayList.isEmpty()) {
                cVar.b("unknown_path", "Failed to retrieve path.");
                return c1502k;
            }
            cVar.c(arrayList);
            return c1502k;
        }
        Uri buildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(b9, DocumentsContract.getTreeDocumentId(b9));
        kotlin.jvm.internal.k.e(buildDocumentUriUsingTree, "buildDocumentUriUsingTree(...)");
        kotlin.jvm.internal.k.f(context, "context");
        int i11 = Build.VERSION.SDK_INT;
        Collection collection = o.f17859a;
        if (i11 >= 30 || !kotlin.jvm.internal.k.a(buildDocumentUriUsingTree.getAuthority(), "com.android.providers.downloads.documents")) {
            String treeDocumentId = DocumentsContract.getTreeDocumentId(buildDocumentUriUsingTree);
            kotlin.jvm.internal.k.c(treeDocumentId);
            List O5 = P7.h.O(treeDocumentId, new String[]{TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER}, 0, 6);
            if (O5.size() > 1) {
                String str2 = (String) O5.get(0);
                String str3 = (String) O5.get(1);
                str = "primary".equalsIgnoreCase(str2) ? Environment.getExternalStorageDirectory() + "/" + str3 : AbstractC1330t.e("/storage/", str2, "/", str3);
            } else {
                str = Environment.getExternalStorageDirectory() + "/" + y7.g.U(O5);
            }
            String separator2 = File.separator;
            kotlin.jvm.internal.k.e(separator2, "separator");
            if (P7.p.A(str, separator2)) {
                str = P7.h.F(str);
            }
            String treeDocumentId2 = DocumentsContract.getTreeDocumentId(buildDocumentUriUsingTree);
            kotlin.jvm.internal.k.c(treeDocumentId2);
            Pattern compile = Pattern.compile(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
            kotlin.jvm.internal.k.e(compile, "compile(...)");
            P7.h.M(0);
            Matcher matcher = compile.matcher(treeDocumentId2);
            if (matcher.find()) {
                ArrayList arrayList3 = new ArrayList(10);
                int i12 = 0;
                do {
                    arrayList3.add(treeDocumentId2.subSequence(i12, matcher.start()).toString());
                    i12 = matcher.end();
                } while (matcher.find());
                arrayList3.add(treeDocumentId2.subSequence(i12, treeDocumentId2.length()).toString());
                list = arrayList3;
            } else {
                list = AbstractC1198l.m(treeDocumentId2.toString());
            }
            if (!list.isEmpty()) {
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    if (((String) listIterator.previous()).length() != 0) {
                        collection = y7.g.Y(listIterator.nextIndex() + 1, list);
                        break;
                    }
                }
            }
            String[] strArr = (String[]) collection.toArray(new String[0]);
            if (strArr.length >= 2) {
                separator = strArr[1];
            } else {
                separator = File.separator;
                kotlin.jvm.internal.k.e(separator, "separator");
            }
            String separator3 = File.separator;
            kotlin.jvm.internal.k.e(separator3, "separator");
            if (P7.p.A(separator, separator3)) {
                separator = P7.h.F(separator);
            }
            concat = (separator.length() <= 0 || str.endsWith(separator)) ? str : P7.p.D(separator, separator3) ? str.concat(separator) : AbstractC1330t.d(str, separator3, separator);
        } else {
            String documentId = DocumentsContract.getDocumentId(buildDocumentUriUsingTree);
            concat = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
            if (!kotlin.jvm.internal.k.a(documentId, "downloads")) {
                kotlin.jvm.internal.k.c(documentId);
                Pattern compile2 = Pattern.compile("^ms[df]:.*");
                kotlin.jvm.internal.k.e(compile2, "compile(...)");
                if (compile2.matcher(documentId).matches()) {
                    concat = AbstractC1330t.d(concat, "/", j.f(buildDocumentUriUsingTree, context));
                } else if (P7.p.D(documentId, "raw:")) {
                    Pattern compile3 = Pattern.compile(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
                    kotlin.jvm.internal.k.e(compile3, "compile(...)");
                    P7.h.M(0);
                    Matcher matcher2 = compile3.matcher(documentId);
                    if (matcher2.find()) {
                        ArrayList arrayList4 = new ArrayList(10);
                        int i13 = 0;
                        do {
                            arrayList4.add(documentId.subSequence(i13, matcher2.start()).toString());
                            i13 = matcher2.end();
                        } while (matcher2.find());
                        arrayList4.add(documentId.subSequence(i13, documentId.length()).toString());
                        list2 = arrayList4;
                    } else {
                        list2 = AbstractC1198l.m(documentId.toString());
                    }
                    if (!list2.isEmpty()) {
                        ListIterator listIterator2 = list2.listIterator(list2.size());
                        while (true) {
                            if (!listIterator2.hasPrevious()) {
                                break;
                            }
                            if (((String) listIterator2.previous()).length() != 0) {
                                collection = y7.g.Y(listIterator2.nextIndex() + 1, list2);
                                break;
                            }
                        }
                    }
                    concat = ((String[]) collection.toArray(new String[0]))[1];
                } else {
                    concat = null;
                }
            }
        }
        if (concat != null) {
            cVar.c(concat);
            return c1502k;
        }
        cVar.b("unknown_path", "Failed to retrieve directory path.");
        return c1502k;
    }
}
