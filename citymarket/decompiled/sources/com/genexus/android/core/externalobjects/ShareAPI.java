package com.genexus.android.core.externalobjects;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.genexus.android.core.externalapi.h;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public class ShareAPI extends com.genexus.android.core.externalapi.h {
    private static final String METHOD_SHARE_FILE = "ShareFile";
    private static final String METHOD_SHARE_IMAGE = "ShareImage";
    private static final String METHOD_SHARE_TEXT = "ShareText";
    public static final String OBJECT_NAME = "GeneXus.Social.Share";
    private final h.d mShareFileHandler;

    class a implements h.d {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            x3.u hVar = com.genexus.android.core.externalapi.h.toString(list);
            ShareAPI.this.shareText((String) hVar.get(2), (String) hVar.get(0), (String) hVar.get(1));
            return com.genexus.android.core.externalapi.m.f7137g;
        }
    }

    class b implements h.d {
        b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            x3.u hVar = com.genexus.android.core.externalapi.h.toString(list);
            ShareAPI.this.shareImage((String) hVar.get(3), (String) hVar.get(1), (String) hVar.get(2), (String) hVar.get(0));
            return com.genexus.android.core.externalapi.m.f7137g;
        }
    }

    class c implements h.d {
        c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            String str;
            String str2;
            x3.u hVar = com.genexus.android.core.externalapi.h.toString(list);
            if (hVar.size() >= 3) {
                str = (String) hVar.get(1);
                str2 = (String) hVar.get(2);
            } else {
                str = "";
                str2 = "";
            }
            return ShareAPI.this.shareFile((String) hVar.get(0), str, str2) ? com.genexus.android.core.externalapi.m.f7137g : com.genexus.android.core.externalapi.m.f7138h;
        }
    }

    public ShareAPI(x2.m mVar) {
        super(mVar);
        c cVar = new c();
        this.mShareFileHandler = cVar;
        addMethodHandler(METHOD_SHARE_TEXT, 3, new a());
        addMethodHandler(METHOD_SHARE_IMAGE, 4, new b());
        addMethodHandler(METHOD_SHARE_FILE, 1, cVar);
        addMethodHandler(METHOD_SHARE_FILE, 3, cVar);
    }

    private Uri getSharedFileUri(Context context, String str) {
        if (y3.n2.k(str) && !x3.v.h(str, "file://")) {
            str = "file://" + str;
        }
        Uri parse = Uri.parse(str);
        if (!x3.v.h(str, "file://")) {
            return parse;
        }
        try {
            return o2.a.c(context, new File(str.substring(7)));
        } catch (IOException e10) {
            u3.g0.f34465j.a("Error sharing file", e10);
            return null;
        }
    }

    private String getSharedText(String str, String str2) {
        if (!x3.v.d(str) || !x3.v.d(str2)) {
            return x3.v.d(str) ? str : x3.v.d(str2) ? str2 : "";
        }
        return str + x3.v.f36072a + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shareFile(String str, String str2, String str3) {
        if (!x3.v.d(str)) {
            u3.g0.f34465j.c("Error sharing file, empty Uri");
            return false;
        }
        String c10 = b6.b.c(str);
        if (c10 == null) {
            u3.g0.f34465j.c("Error sharing file, empty Mime Type");
            return false;
        }
        Uri sharedFileUri = getSharedFileUri(getContext(), str);
        if (sharedFileUri != null) {
            startShareActivity(com.genexus.android.core.activities.d0.a(getContext(), sharedFileUri, c10, str3, str2));
            return true;
        }
        u3.g0.f34465j.c("Error sharing file, fileUri cannot be shared : " + str);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shareImage(String str, String str2, String str3, String str4) {
        startShareActivity(com.genexus.android.core.activities.d0.a(getContext(), u3.g0.f34462g.k(getContext(), str4), "image/*", str, getSharedText(str2, str3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shareText(String str, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.SUBJECT", str);
        intent.putExtra("android.intent.extra.TEXT", getSharedText(str2, str3));
        startShareActivity(intent);
    }

    private void startShareActivity(Intent intent) {
        getActivity().startActivityForResult(Intent.createChooser(intent, null), 31);
    }
}
