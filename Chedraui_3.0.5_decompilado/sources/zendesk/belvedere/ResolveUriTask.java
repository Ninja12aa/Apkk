package zendesk.belvedere;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class ResolveUriTask extends AsyncTask<Uri, Void, List<MediaResult>> {
    private final WeakReference<Callback<List<MediaResult>>> callback;
    private final Context context;
    private final Storage storage;
    private final String subDirectory;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void start(Context context, Storage storage, Callback<List<MediaResult>> callback, List<Uri> list) {
        start(context, storage, callback, list, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void start(Context context, Storage storage, Callback<List<MediaResult>> callback, List<Uri> list, String str) {
        new ResolveUriTask(context, storage, callback, str).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, (Uri[]) list.toArray(new Uri[list.size()]));
    }

    private ResolveUriTask(Context context, Storage storage, Callback<List<MediaResult>> callback, String str) {
        this.context = context;
        this.storage = storage;
        this.subDirectory = str;
        this.callback = new WeakReference<>(callback);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:23:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<MediaResult> doInBackground(Uri... uriArr) {
        Throwable th;
        IOException iOException;
        Uri uri;
        int i;
        ResolveUriTask resolveUriTask = this;
        Uri[] uriArr2 = uriArr;
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[1048576];
        int length = uriArr2.length;
        InputStream inputStream = null;
        FileOutputStream fileOutputStream = null;
        int i2 = 0;
        while (i2 < length) {
            Uri uri2 = uriArr2[i2];
            try {
                try {
                    inputStream = resolveUriTask.context.getContentResolver().openInputStream(uri2);
                    File fileForUri = resolveUriTask.storage.getFileForUri(resolveUriTask.context, uri2, resolveUriTask.subDirectory);
                    if (inputStream == null || fileForUri == null) {
                        uri = uri2;
                        i = 1;
                        try {
                            Locale locale = Locale.US;
                            Object[] objArr = new Object[2];
                            objArr[0] = Boolean.valueOf(inputStream == null);
                            objArr[1] = Boolean.valueOf(fileForUri == null);
                            L.w("Belvedere", String.format(locale, "Unable to resolve uri. InputStream null = %s, File null = %s", objArr));
                        } catch (FileNotFoundException e) {
                            e = e;
                            Locale locale2 = Locale.US;
                            Object[] objArr2 = new Object[i];
                            objArr2[0] = uri;
                            L.e("Belvedere", String.format(locale2, "File not found error copying file, uri: %s", objArr2), e);
                            if (inputStream != null) {
                            }
                            if (fileOutputStream != null) {
                            }
                            i2++;
                            resolveUriTask = this;
                            uriArr2 = uriArr;
                        } catch (IOException e2) {
                            e = e2;
                            Locale locale3 = Locale.US;
                            Object[] objArr3 = new Object[i];
                            objArr3[0] = uri;
                            L.e("Belvedere", String.format(locale3, "IO Error copying file, uri: %s", objArr3), e);
                            if (inputStream != null) {
                            }
                            if (fileOutputStream != null) {
                            }
                            i2++;
                            resolveUriTask = this;
                            uriArr2 = uriArr;
                        }
                    } else {
                        L.d("Belvedere", String.format(Locale.US, "Copying media file into private cache - Uri: %s - Dest: %s", uri2, fileForUri));
                        FileOutputStream fileOutputStream2 = new FileOutputStream(fileForUri);
                        while (true) {
                            try {
                                try {
                                    int read = inputStream.read(bArr);
                                    if (read <= 0) {
                                        break;
                                    }
                                    try {
                                        fileOutputStream2.write(bArr, 0, read);
                                    } catch (FileNotFoundException e3) {
                                        e = e3;
                                        fileOutputStream = fileOutputStream2;
                                        uri = uri2;
                                        i = 1;
                                        Locale locale22 = Locale.US;
                                        Object[] objArr22 = new Object[i];
                                        objArr22[0] = uri;
                                        L.e("Belvedere", String.format(locale22, "File not found error copying file, uri: %s", objArr22), e);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (IOException e4) {
                                                L.e("Belvedere", "Error closing InputStream", e4);
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (IOException e5) {
                                                L.e("Belvedere", "Error closing FileOutputStream", e5);
                                            }
                                        }
                                        i2++;
                                        resolveUriTask = this;
                                        uriArr2 = uriArr;
                                    } catch (IOException e6) {
                                        e = e6;
                                        fileOutputStream = fileOutputStream2;
                                        uri = uri2;
                                        i = 1;
                                        Locale locale32 = Locale.US;
                                        Object[] objArr32 = new Object[i];
                                        objArr32[0] = uri;
                                        L.e("Belvedere", String.format(locale32, "IO Error copying file, uri: %s", objArr32), e);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (IOException e7) {
                                                L.e("Belvedere", "Error closing InputStream", e7);
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (IOException e8) {
                                                iOException = e8;
                                                L.e("Belvedere", "Error closing FileOutputStream", iOException);
                                                i2++;
                                                resolveUriTask = this;
                                                uriArr2 = uriArr;
                                            }
                                        }
                                        i2++;
                                        resolveUriTask = this;
                                        uriArr2 = uriArr;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream = fileOutputStream2;
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (IOException e9) {
                                            L.e("Belvedere", "Error closing InputStream", e9);
                                        }
                                    }
                                    if (fileOutputStream == null) {
                                        throw th;
                                    }
                                    try {
                                        fileOutputStream.close();
                                        throw th;
                                    } catch (IOException e10) {
                                        L.e("Belvedere", "Error closing FileOutputStream", e10);
                                        throw th;
                                    }
                                }
                            } catch (FileNotFoundException e11) {
                                e = e11;
                                uri = uri2;
                                i = 1;
                            } catch (IOException e12) {
                                e = e12;
                                uri = uri2;
                                i = 1;
                            }
                        }
                        MediaResult mediaResultForUri = Storage.getMediaResultForUri(resolveUriTask.context, uri2);
                        Uri fileProviderUri = resolveUriTask.storage.getFileProviderUri(resolveUriTask.context, fileForUri);
                        i = 1;
                        uri = uri2;
                        try {
                            arrayList.add(new MediaResult(fileForUri, fileProviderUri, uri, fileForUri.getName(), mediaResultForUri.getMimeType(), mediaResultForUri.getSize(), mediaResultForUri.getWidth(), mediaResultForUri.getHeight()));
                            fileOutputStream = fileOutputStream2;
                        } catch (FileNotFoundException e13) {
                            e = e13;
                            fileOutputStream = fileOutputStream2;
                            Locale locale222 = Locale.US;
                            Object[] objArr222 = new Object[i];
                            objArr222[0] = uri;
                            L.e("Belvedere", String.format(locale222, "File not found error copying file, uri: %s", objArr222), e);
                            if (inputStream != null) {
                            }
                            if (fileOutputStream != null) {
                            }
                            i2++;
                            resolveUriTask = this;
                            uriArr2 = uriArr;
                        } catch (IOException e14) {
                            e = e14;
                            fileOutputStream = fileOutputStream2;
                            Locale locale322 = Locale.US;
                            Object[] objArr322 = new Object[i];
                            objArr322[0] = uri;
                            L.e("Belvedere", String.format(locale322, "IO Error copying file, uri: %s", objArr322), e);
                            if (inputStream != null) {
                            }
                            if (fileOutputStream != null) {
                            }
                            i2++;
                            resolveUriTask = this;
                            uriArr2 = uriArr;
                        }
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e15) {
                            L.e("Belvedere", "Error closing InputStream", e15);
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e16) {
                            iOException = e16;
                            L.e("Belvedere", "Error closing FileOutputStream", iOException);
                            i2++;
                            resolveUriTask = this;
                            uriArr2 = uriArr;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (FileNotFoundException e17) {
                e = e17;
            } catch (IOException e18) {
                e = e18;
            }
            i2++;
            resolveUriTask = this;
            uriArr2 = uriArr;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(List<MediaResult> list) {
        super.onPostExecute((ResolveUriTask) list);
        Callback<List<MediaResult>> callback = this.callback.get();
        if (callback != null) {
            callback.internalSuccess(list);
        } else {
            L.w("Belvedere", "Callback null");
        }
    }
}
