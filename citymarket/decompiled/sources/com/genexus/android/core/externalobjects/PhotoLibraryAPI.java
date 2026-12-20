package com.genexus.android.core.externalobjects;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import com.genexus.android.core.externalapi.h;
import com.google.firebase.analytics.FirebaseAnalytics;
import i2.g;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import n5.f;
import org.apache.commons.io.FilenameUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class PhotoLibraryAPI extends com.genexus.android.core.externalapi.h {
    private static final String METHOD_CHOOSE_IMAGE = "ChooseImage";
    private static final String METHOD_CHOOSE_IMAGES = "ChooseImages";
    private static final String METHOD_CHOOSE_VIDEO = "ChooseVideo";
    private static final String METHOD_SAVE_IMAGE = "Save";
    private static final String METHOD_SAVE_VIDEO = "SaveVideo";
    public static final String OBJECT_NAME = "GeneXus.SD.Media.PhotoLibrary";
    private static final String[] PERMISSIONS = {"android.permission.WRITE_EXTERNAL_STORAGE"};
    private f.a mCopyDataToFileListener;
    private f.a mCopyDataToFileListener2;
    private final h.d mMethodChooseMedia;
    private final h.d mMethodSaveMedia;
    private g.c mSaveMediaDownloadListener;
    private List<Uri> mSelectedMediaUris;
    private List<Uri> mUrisToCopy;

    class a implements h.d {
        a() {
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            String str = (String) list.get(0);
            if (!x3.v.d(str)) {
                return com.genexus.android.core.externalapi.m.f7138h;
            }
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            if (scheme == null) {
                u3.g0.f34465j.b(String.format("%s has a no scheme declared.", parse));
                return com.genexus.android.core.externalapi.m.f7138h;
            }
            if ("file".equalsIgnoreCase(scheme)) {
                b6.b.b(PhotoLibraryAPI.this.getContext(), parse, FilenameUtils.getName(str));
                return com.genexus.android.core.externalapi.m.f7136f;
            }
            if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                i2.g.e(parse, PhotoLibraryAPI.this.getContext(), PhotoLibraryAPI.this.mSaveMediaDownloadListener);
                return com.genexus.android.core.externalapi.m.f7137g;
            }
            if (!FirebaseAnalytics.Param.CONTENT.equalsIgnoreCase(scheme)) {
                return com.genexus.android.core.externalapi.m.f7138h;
            }
            n5.f.c(PhotoLibraryAPI.this.getContext(), parse, PhotoLibraryAPI.this.getContext().getCacheDir(), PhotoLibraryAPI.this.mCopyDataToFileListener2);
            return com.genexus.android.core.externalapi.m.f7137g;
        }
    }

    class b implements h.e {
        b() {
        }

        @Override // com.genexus.android.core.externalapi.h.e
        public com.genexus.android.core.externalapi.m a(int i10, int i11, Intent intent) {
            return PhotoLibraryAPI.this.handlePickMediaResult(i10, i11, intent);
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public com.genexus.android.core.externalapi.m invoke(List list) {
            String O;
            c6.a aVar;
            O = PhotoLibraryAPI.this.getAction().O();
            O.hashCode();
            switch (O) {
                case "ChooseImages":
                    aVar = c6.a.f5773j;
                    break;
                case "ChooseImage":
                    aVar = c6.a.f5770g;
                    break;
                case "ChooseVideo":
                    aVar = c6.a.f5771h;
                    break;
                default:
                    throw new RuntimeException(String.format("Invalid method name: %s", O));
            }
            return PhotoLibraryAPI.this.launchMediaPicker(aVar);
        }
    }

    class c implements g.c {
        c() {
        }

        @Override // i2.g.c
        public void a() {
            x2.d.g(PhotoLibraryAPI.this.getAction());
        }

        @Override // i2.g.c
        public void b(int i10) {
        }

        @Override // i2.g.c
        public void c(Uri uri, String str) {
            b6.b.b(PhotoLibraryAPI.this.getContext(), uri, str);
            x2.d.o(PhotoLibraryAPI.this.getActivity(), false, PhotoLibraryAPI.this.getAction());
        }
    }

    class d implements f.a {
        d() {
        }

        @Override // n5.f.a
        public void a(boolean z10, File file) {
            if (!z10) {
                x2.d.g(PhotoLibraryAPI.this.getAction());
            } else {
                PhotoLibraryAPI.this.mSelectedMediaUris.add(Uri.fromFile(file));
                x2.d.o(PhotoLibraryAPI.this.getActivity(), false, PhotoLibraryAPI.this.getAction());
            }
        }
    }

    public PhotoLibraryAPI(x2.m mVar) {
        super(mVar);
        a aVar = new a();
        this.mMethodSaveMedia = aVar;
        b bVar = new b();
        this.mMethodChooseMedia = bVar;
        this.mSaveMediaDownloadListener = new c();
        this.mCopyDataToFileListener = new d();
        this.mCopyDataToFileListener2 = new f.a() { // from class: com.genexus.android.core.externalobjects.c4
            @Override // n5.f.a
            public final void a(boolean z10, File file) {
                PhotoLibraryAPI.this.lambda$new$0(z10, file);
            }
        };
        String[] strArr = PERMISSIONS;
        addMethodHandlerRequestingPermissions(METHOD_SAVE_IMAGE, 1, strArr, aVar);
        addMethodHandlerRequestingPermissions(METHOD_SAVE_VIDEO, 1, strArr, aVar);
        addMethodHandler(METHOD_CHOOSE_IMAGE, 0, bVar);
        addMethodHandler(METHOD_CHOOSE_VIDEO, 0, bVar);
        addMethodHandler(METHOD_CHOOSE_IMAGES, 0, bVar);
    }

    private com.genexus.android.core.externalapi.m copyMediaToAppDirectory(Uri uri) {
        if (uri.getScheme() == null) {
            uri = Uri.parse("file://" + uri.toString());
        }
        if (!n5.f.a(uri)) {
            return com.genexus.android.core.externalapi.m.f7138h;
        }
        n5.f.c(getContext(), uri, getContext().getCacheDir(), this.mCopyDataToFileListener);
        return com.genexus.android.core.externalapi.m.f7137g;
    }

    private JSONArray createImagesCollectionSDT(List<Uri> list) {
        JSONArray jSONArray = new JSONArray();
        for (Uri uri : list) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("Image", uri.toString());
            } catch (JSONException unused) {
            }
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.genexus.android.core.externalapi.m handlePickMediaResult(int i10, int i11, Intent intent) {
        if (!b6.b.d(i10)) {
            if (i10 != 20) {
                return com.genexus.android.core.externalapi.m.f7138h;
            }
            List<Uri> list = this.mUrisToCopy;
            if (list == null || list.size() == 0) {
                throw new RuntimeException("Invalid state.");
            }
            if (METHOD_CHOOSE_IMAGE.equals(getAction().O()) || METHOD_CHOOSE_VIDEO.equals(getAction().O())) {
                return com.genexus.android.core.externalapi.m.i(this.mSelectedMediaUris.get(0).toString());
            }
            if (!METHOD_CHOOSE_IMAGES.equals(getAction().O())) {
                return com.genexus.android.core.externalapi.m.f7138h;
            }
            if (this.mUrisToCopy.size() != 1 && this.mSelectedMediaUris.size() < this.mUrisToCopy.size()) {
                return copyMediaToAppDirectory(this.mUrisToCopy.get(this.mSelectedMediaUris.size()));
            }
            return com.genexus.android.core.externalapi.m.i(createImagesCollectionSDT(this.mSelectedMediaUris));
        }
        if (i11 != -1 || intent == null || (intent.getData() == null && intent.getClipData() == null)) {
            return com.genexus.android.core.externalapi.m.f7138h;
        }
        if (intent.getData() != null) {
            ArrayList arrayList = new ArrayList(1);
            this.mUrisToCopy = arrayList;
            arrayList.add(intent.getData());
        } else {
            ClipData clipData = intent.getClipData();
            this.mUrisToCopy = new ArrayList(clipData.getItemCount());
            for (int i12 = 0; i12 < clipData.getItemCount(); i12++) {
                this.mUrisToCopy.add(clipData.getItemAt(i12).getUri());
            }
        }
        ArrayList arrayList2 = new ArrayList(this.mUrisToCopy.size());
        this.mSelectedMediaUris = arrayList2;
        return copyMediaToAppDirectory(this.mUrisToCopy.get(arrayList2.size()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(boolean z10, File file) {
        if (!z10) {
            x2.d.g(getAction());
        } else {
            b6.b.b(getContext(), Uri.fromFile(file), file.getName());
            x2.d.o(getActivity(), false, getAction());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.genexus.android.core.externalapi.m launchMediaPicker(c6.a aVar) {
        Intent a10 = aVar.a();
        if (a10.resolveActivity(getActivity().getPackageManager()) == null) {
            return com.genexus.android.core.externalapi.m.a(f5.f7247a);
        }
        startActivityForResult(a10, aVar.f());
        return com.genexus.android.core.externalapi.m.f7137g;
    }
}
