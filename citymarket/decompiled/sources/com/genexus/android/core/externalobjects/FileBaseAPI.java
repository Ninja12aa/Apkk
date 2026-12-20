package com.genexus.android.core.externalobjects;

import android.net.Uri;
import com.genexus.android.core.externalapi.h;
import com.genexus.android.core.externalapi.m;
import com.genexus.android.core.externalapi.superapps.SuperAppExternalApi;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public abstract class FileBaseAPI extends SuperAppExternalApi {
    public static final a Companion = new a(null);
    public static final String METHOD_CREATE = "Create";
    public static final String METHOD_DELETE = "Delete";
    public static final String METHOD_EXISTS = "Exists";
    public static final String METHOD_GET_ABSOLUTE_NAME = "GetAbsoluteName";
    public static final String METHOD_GET_NAME = "GetName";
    public static final String METHOD_RENAME = "Rename";
    public static final String PROPERTY_ERROR_CODE = "ErrCode";
    public static final String PROPERTY_ERROR_DESCRIPTION = "ErrDescription";
    public static final String PROPERTY_SOURCE = "Source";
    private int errorCode;
    private String errorDescription;
    private String externalSource;
    private final h.d getErrorCode;
    private final h.d getErrorDescription;
    private final h.d getSource;
    private String internalSource;
    private final h.d methodDelete;
    private final h.d methodExists;
    private final h.d methodGetAbsoluteName;
    private final h.d methodGetName;
    private final h.d methodRename;
    private final h.d setSource;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public FileBaseAPI(x2.m mVar) {
        super(mVar);
        this.errorDescription = "";
        this.internalSource = "";
        this.externalSource = "";
        h.d dVar = new h.d() { // from class: com.genexus.android.core.externalobjects.d1
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m34getErrorCode$lambda0;
                m34getErrorCode$lambda0 = FileBaseAPI.m34getErrorCode$lambda0(FileBaseAPI.this, list);
                return m34getErrorCode$lambda0;
            }
        };
        this.getErrorCode = dVar;
        h.d dVar2 = new h.d() { // from class: com.genexus.android.core.externalobjects.e1
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m35getErrorDescription$lambda1;
                m35getErrorDescription$lambda1 = FileBaseAPI.m35getErrorDescription$lambda1(FileBaseAPI.this, list);
                return m35getErrorDescription$lambda1;
            }
        };
        this.getErrorDescription = dVar2;
        h.d dVar3 = new h.d() { // from class: com.genexus.android.core.externalobjects.f1
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m36getSource$lambda2;
                m36getSource$lambda2 = FileBaseAPI.m36getSource$lambda2(FileBaseAPI.this, list);
                return m36getSource$lambda2;
            }
        };
        this.getSource = dVar3;
        h.d dVar4 = new h.d() { // from class: com.genexus.android.core.externalobjects.g1
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m42setSource$lambda3;
                m42setSource$lambda3 = FileBaseAPI.m42setSource$lambda3(FileBaseAPI.this, list);
                return m42setSource$lambda3;
            }
        };
        this.setSource = dVar4;
        h.d dVar5 = new h.d() { // from class: com.genexus.android.core.externalobjects.h1
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m37methodDelete$lambda6;
                m37methodDelete$lambda6 = FileBaseAPI.m37methodDelete$lambda6(FileBaseAPI.this, list);
                return m37methodDelete$lambda6;
            }
        };
        this.methodDelete = dVar5;
        h.d dVar6 = new h.d() { // from class: com.genexus.android.core.externalobjects.i1
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m38methodExists$lambda7;
                m38methodExists$lambda7 = FileBaseAPI.m38methodExists$lambda7(FileBaseAPI.this, list);
                return m38methodExists$lambda7;
            }
        };
        this.methodExists = dVar6;
        h.d dVar7 = new h.d() { // from class: com.genexus.android.core.externalobjects.j1
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m41methodRename$lambda8;
                m41methodRename$lambda8 = FileBaseAPI.m41methodRename$lambda8(FileBaseAPI.this, list);
                return m41methodRename$lambda8;
            }
        };
        this.methodRename = dVar7;
        h.d dVar8 = new h.d() { // from class: com.genexus.android.core.externalobjects.k1
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m40methodGetName$lambda9;
                m40methodGetName$lambda9 = FileBaseAPI.m40methodGetName$lambda9(FileBaseAPI.this, list);
                return m40methodGetName$lambda9;
            }
        };
        this.methodGetName = dVar8;
        h.d dVar9 = new h.d() { // from class: com.genexus.android.core.externalobjects.l1
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m m39methodGetAbsoluteName$lambda10;
                m39methodGetAbsoluteName$lambda10 = FileBaseAPI.m39methodGetAbsoluteName$lambda10(FileBaseAPI.this, list);
                return m39methodGetAbsoluteName$lambda10;
            }
        };
        this.methodGetAbsoluteName = dVar9;
        addReadonlyPropertyHandler(PROPERTY_ERROR_CODE, dVar);
        addReadonlyPropertyHandler(PROPERTY_ERROR_DESCRIPTION, dVar2);
        addPropertyHandler(PROPERTY_SOURCE, dVar3, dVar4);
        addMethodHandler(METHOD_DELETE, 0, dVar5);
        addMethodHandler(METHOD_EXISTS, 0, dVar6);
        addMethodHandler(METHOD_RENAME, 1, dVar7);
        addMethodHandler(METHOD_GET_NAME, 0, dVar8);
        addMethodHandler(METHOD_GET_ABSOLUTE_NAME, 0, dVar9);
        addMethodHandler(METHOD_CREATE, 0, getMethodCreate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getErrorCode$lambda-0, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m34getErrorCode$lambda0(FileBaseAPI fileBaseAPI, List list) {
        aa.k.f(fileBaseAPI, "this$0");
        return com.genexus.android.core.externalapi.m.f7135e.i(Integer.valueOf(fileBaseAPI.errorCode));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getErrorDescription$lambda-1, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m35getErrorDescription$lambda1(FileBaseAPI fileBaseAPI, List list) {
        aa.k.f(fileBaseAPI, "this$0");
        return com.genexus.android.core.externalapi.m.f7135e.i(fileBaseAPI.errorDescription);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getSource$lambda-2, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m36getSource$lambda2(FileBaseAPI fileBaseAPI, List list) {
        aa.k.f(fileBaseAPI, "this$0");
        return com.genexus.android.core.externalapi.m.f7135e.i(fileBaseAPI.externalSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodDelete$lambda-6, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m37methodDelete$lambda6(FileBaseAPI fileBaseAPI, List list) {
        int i10;
        boolean p10;
        aa.k.f(fileBaseAPI, "this$0");
        if (u3.g0.f34473r.i(fileBaseAPI.getSource())) {
            File file = new File(fileBaseAPI.getSource());
            if (file.exists()) {
                p10 = x9.m.p(file);
                i10 = p10 ? 0 : -1;
            } else {
                i10 = 2;
            }
        } else {
            i10 = 1;
        }
        fileBaseAPI.errorCode = i10;
        fileBaseAPI.loadErrorDescription();
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodExists$lambda-7, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m38methodExists$lambda7(FileBaseAPI fileBaseAPI, List list) {
        m.a aVar;
        Boolean bool;
        aa.k.f(fileBaseAPI, "this$0");
        if (u3.g0.f34473r.i(fileBaseAPI.getSource())) {
            fileBaseAPI.errorCode = 0;
            fileBaseAPI.loadErrorDescription();
            File file = new File(fileBaseAPI.getSource());
            aVar = com.genexus.android.core.externalapi.m.f7135e;
            bool = Boolean.valueOf(file.exists());
        } else {
            fileBaseAPI.errorCode = 1;
            fileBaseAPI.loadErrorDescription();
            aVar = com.genexus.android.core.externalapi.m.f7135e;
            bool = Boolean.FALSE;
        }
        return aVar.i(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodGetAbsoluteName$lambda-10, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m39methodGetAbsoluteName$lambda10(FileBaseAPI fileBaseAPI, List list) {
        m.a aVar;
        String str;
        aa.k.f(fileBaseAPI, "this$0");
        if (u3.g0.f34473r.i(fileBaseAPI.getSource())) {
            fileBaseAPI.errorCode = 0;
            fileBaseAPI.loadErrorDescription();
            File file = new File(fileBaseAPI.getSource());
            aVar = com.genexus.android.core.externalapi.m.f7135e;
            str = file.getAbsolutePath();
        } else {
            fileBaseAPI.errorCode = 1;
            fileBaseAPI.loadErrorDescription();
            aVar = com.genexus.android.core.externalapi.m.f7135e;
            str = "";
        }
        return aVar.i(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodGetName$lambda-9, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m40methodGetName$lambda9(FileBaseAPI fileBaseAPI, List list) {
        m.a aVar;
        String str;
        aa.k.f(fileBaseAPI, "this$0");
        if (u3.g0.f34473r.i(fileBaseAPI.getSource())) {
            fileBaseAPI.errorCode = 0;
            fileBaseAPI.loadErrorDescription();
            File file = new File(fileBaseAPI.getSource());
            aVar = com.genexus.android.core.externalapi.m.f7135e;
            str = file.getName();
        } else {
            fileBaseAPI.errorCode = 1;
            fileBaseAPI.loadErrorDescription();
            aVar = com.genexus.android.core.externalapi.m.f7135e;
            str = "";
        }
        return aVar.i(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: methodRename$lambda-8, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m41methodRename$lambda8(FileBaseAPI fileBaseAPI, List list) {
        int i10;
        aa.k.f(fileBaseAPI, "this$0");
        if (u3.g0.f34473r.i(fileBaseAPI.getSource())) {
            File file = new File(fileBaseAPI.getSource());
            i10 = 0;
            if (!file.renameTo(new File(file.getParentFile(), list.get(0).toString()))) {
                i10 = -1;
            }
        } else {
            i10 = 1;
        }
        fileBaseAPI.errorCode = i10;
        fileBaseAPI.loadErrorDescription();
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setSource$lambda-3, reason: not valid java name */
    public static final com.genexus.android.core.externalapi.m m42setSource$lambda3(FileBaseAPI fileBaseAPI, List list) {
        aa.k.f(fileBaseAPI, "this$0");
        fileBaseAPI.setSourceValue(list.get(0).toString());
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    protected final int getErrorCode() {
        return this.errorCode;
    }

    protected final String getErrorDescription() {
        return this.errorDescription;
    }

    protected abstract h.d getMethodCreate();

    protected final h.d getMethodGetAbsoluteName() {
        return this.methodGetAbsoluteName;
    }

    protected final String getSource() {
        return this.internalSource;
    }

    protected abstract void loadErrorDescription();

    protected final void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    protected final void setErrorDescription(String str) {
        aa.k.f(str, "<set-?>");
        this.errorDescription = str;
    }

    public final void setSourceValue(String str) {
        String path;
        aa.k.f(str, "s");
        this.internalSource = str;
        this.externalSource = str;
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if (scheme != null && scheme.equals("file") && (path = parse.getPath()) != null) {
            this.internalSource = path;
        }
        String scheme2 = parse.getScheme();
        if (scheme2 == null || !scheme2.equals(FirebaseAnalytics.Param.CONTENT) || parse.getPath() == null) {
            return;
        }
        File b10 = n5.f.b(u3.g0.f34456a.i(), parse, new File(u3.g0.f34456a.i().getCacheDir().getPath()));
        aa.k.e(b10, "copyDataToFile(Services.…appContext, uri, tempDir)");
        String absolutePath = b10.getAbsolutePath();
        aa.k.e(absolutePath, "tmpFile.absolutePath");
        this.internalSource = absolutePath;
    }
}
