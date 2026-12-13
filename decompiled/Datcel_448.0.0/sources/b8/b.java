package b8;

import I.RunnableC0054c;
import R2.C;
import V5.c;
import V5.f;
import V5.h;
import V5.i;
import V5.j;
import V5.k;
import V5.l;
import V5.m;
import Z5.d;
import a.AbstractC0345a;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;

/* loaded from: classes.dex */
public abstract class b extends a8.a {

    /* renamed from: I, reason: collision with root package name */
    public static final ArrayList f9473I;

    /* renamed from: F, reason: collision with root package name */
    public h f9474F;

    /* renamed from: G, reason: collision with root package name */
    public List f9475G;

    /* renamed from: H, reason: collision with root package name */
    public a f9476H;

    static {
        ArrayList arrayList = new ArrayList();
        f9473I = arrayList;
        arrayList.add(V5.a.f7043a);
        arrayList.add(V5.a.f7044b);
        arrayList.add(V5.a.f7045c);
        arrayList.add(V5.a.f7046d);
        arrayList.add(V5.a.f7047e);
        arrayList.add(V5.a.f7048f);
        arrayList.add(V5.a.f7049t);
        arrayList.add(V5.a.f7050u);
        arrayList.add(V5.a.f7051v);
        arrayList.add(V5.a.f7052w);
        arrayList.add(V5.a.f7053x);
        arrayList.add(V5.a.f7054y);
        arrayList.add(V5.a.f7055z);
        arrayList.add(V5.a.f7038A);
        arrayList.add(V5.a.f7039B);
        arrayList.add(V5.a.f7040C);
        arrayList.add(V5.a.f7041D);
    }

    public final j b(byte[] bArr, int i9, int i10) {
        Rect rect;
        synchronized (this) {
            try {
                if (this.f8472d == null) {
                    Rect framingRect = this.f8471c.getFramingRect();
                    int width = this.f8471c.getWidth();
                    int height = this.f8471c.getHeight();
                    if (framingRect != null && width != 0 && height != 0) {
                        Rect rect2 = new Rect(framingRect);
                        if (i9 < width) {
                            rect2.left = (rect2.left * i9) / width;
                            rect2.right = (rect2.right * i9) / width;
                        }
                        if (i10 < height) {
                            rect2.top = (rect2.top * i10) / height;
                            rect2.bottom = (rect2.bottom * i10) / height;
                        }
                        this.f8472d = rect2;
                    }
                    rect = null;
                }
                rect = this.f8472d;
            } finally {
            }
        }
        if (rect != null) {
            try {
                return new j(i9, i10, rect.left, rect.top, rect.width(), rect.height(), bArr);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public Collection<V5.a> getFormats() {
        List list = this.f9475G;
        return list == null ? f9473I : list;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0074 A[Catch: RuntimeException -> 0x0068, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0068, blocks: (B:4:0x0008, B:6:0x0020, B:9:0x002c, B:14:0x0046, B:18:0x004f, B:20:0x005e, B:22:0x0061, B:24:0x006d, B:26:0x0074, B:40:0x0097, B:42:0x00b9, B:56:0x00e0, B:63:0x00ed, B:64:0x00f2, B:66:0x00f3, B:74:0x00a4, B:75:0x00a9, B:79:0x00aa, B:77:0x00ac, B:76:0x00b0, B:80:0x00b3, B:82:0x00fb, B:84:0x0110, B:28:0x007e, B:30:0x0084, B:31:0x0087, B:33:0x008b, B:35:0x008f, B:37:0x0091, B:70:0x00a0, B:71:0x00a2, B:44:0x00c8, B:46:0x00ce, B:47:0x00d1, B:49:0x00d5, B:51:0x00d8, B:53:0x00da, B:59:0x00e9, B:60:0x00eb), top: B:3:0x0008, inners: #1, #3, #4, #5, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9 A[Catch: RuntimeException -> 0x0068, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0068, blocks: (B:4:0x0008, B:6:0x0020, B:9:0x002c, B:14:0x0046, B:18:0x004f, B:20:0x005e, B:22:0x0061, B:24:0x006d, B:26:0x0074, B:40:0x0097, B:42:0x00b9, B:56:0x00e0, B:63:0x00ed, B:64:0x00f2, B:66:0x00f3, B:74:0x00a4, B:75:0x00a9, B:79:0x00aa, B:77:0x00ac, B:76:0x00b0, B:80:0x00b3, B:82:0x00fb, B:84:0x0110, B:28:0x007e, B:30:0x0084, B:31:0x0087, B:33:0x008b, B:35:0x008f, B:37:0x0091, B:70:0x00a0, B:71:0x00a2, B:44:0x00c8, B:46:0x00ce, B:47:0x00d1, B:49:0x00d5, B:51:0x00d8, B:53:0x00da, B:59:0x00e9, B:60:0x00eb), top: B:3:0x0008, inners: #1, #3, #4, #5, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fb A[Catch: RuntimeException -> 0x0068, TryCatch #0 {RuntimeException -> 0x0068, blocks: (B:4:0x0008, B:6:0x0020, B:9:0x002c, B:14:0x0046, B:18:0x004f, B:20:0x005e, B:22:0x0061, B:24:0x006d, B:26:0x0074, B:40:0x0097, B:42:0x00b9, B:56:0x00e0, B:63:0x00ed, B:64:0x00f2, B:66:0x00f3, B:74:0x00a4, B:75:0x00a9, B:79:0x00aa, B:77:0x00ac, B:76:0x00b0, B:80:0x00b3, B:82:0x00fb, B:84:0x0110, B:28:0x007e, B:30:0x0084, B:31:0x0087, B:33:0x008b, B:35:0x008f, B:37:0x0091, B:70:0x00a0, B:71:0x00a2, B:44:0x00c8, B:46:0x00ce, B:47:0x00d1, B:49:0x00d5, B:51:0x00d8, B:53:0x00da, B:59:0x00e9, B:60:0x00eb), top: B:3:0x0008, inners: #1, #3, #4, #5, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0110 A[Catch: RuntimeException -> 0x0068, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0068, blocks: (B:4:0x0008, B:6:0x0020, B:9:0x002c, B:14:0x0046, B:18:0x004f, B:20:0x005e, B:22:0x0061, B:24:0x006d, B:26:0x0074, B:40:0x0097, B:42:0x00b9, B:56:0x00e0, B:63:0x00ed, B:64:0x00f2, B:66:0x00f3, B:74:0x00a4, B:75:0x00a9, B:79:0x00aa, B:77:0x00ac, B:76:0x00b0, B:80:0x00b3, B:82:0x00fb, B:84:0x0110, B:28:0x007e, B:30:0x0084, B:31:0x0087, B:33:0x008b, B:35:0x008f, B:37:0x0091, B:70:0x00a0, B:71:0x00a2, B:44:0x00c8, B:46:0x00ce, B:47:0x00d1, B:49:0x00d5, B:51:0x00d8, B:53:0x00da, B:59:0x00e9, B:60:0x00eb), top: B:3:0x0008, inners: #1, #3, #4, #5, #6, #8 }] */
    @Override // android.hardware.Camera.PreviewCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        byte[] bArr2;
        j b9;
        m mVar;
        h hVar;
        m mVar2;
        h hVar2;
        k[] kVarArr;
        if (this.f9476H == null) {
            return;
        }
        try {
            Camera.Size previewSize = camera.getParameters().getPreviewSize();
            int i9 = previewSize.width;
            int i10 = previewSize.height;
            if (AbstractC0345a.l(getContext()) == 1) {
                int rotationCount = getRotationCount();
                if (rotationCount == 1 || rotationCount == 3) {
                    i9 = i10;
                    i10 = i9;
                }
                Camera.Size previewSize2 = camera.getParameters().getPreviewSize();
                int i11 = previewSize2.width;
                int i12 = previewSize2.height;
                int rotationCount2 = getRotationCount();
                if (rotationCount2 == 1 || rotationCount2 == 3) {
                    int i13 = i12;
                    int i14 = 0;
                    bArr2 = bArr;
                    while (i14 < rotationCount2) {
                        byte[] bArr3 = new byte[bArr2.length];
                        for (int i15 = 0; i15 < i13; i15++) {
                            for (int i16 = 0; i16 < i11; i16++) {
                                bArr3[(((i16 * i13) + i13) - i15) - 1] = bArr2[(i15 * i11) + i16];
                            }
                        }
                        i14++;
                        int i17 = i11;
                        i11 = i13;
                        i13 = i17;
                        bArr2 = bArr3;
                    }
                    b9 = b(bArr2, i9, i10);
                    mVar = null;
                    if (b9 != null) {
                        C c3 = new C(new d(b9));
                        try {
                            try {
                                try {
                                    try {
                                        hVar2 = this.f9474F;
                                        if (hVar2.f7079b == null) {
                                            hVar2.c(null);
                                        }
                                        kVarArr = hVar2.f7079b;
                                    } finally {
                                    }
                                } catch (NullPointerException unused) {
                                    hVar = this.f9474F;
                                    hVar.a();
                                    mVar2 = null;
                                    if (mVar2 == null) {
                                    }
                                    mVar = mVar2;
                                    if (mVar != null) {
                                    }
                                }
                            } catch (ArrayIndexOutOfBoundsException unused2) {
                                hVar = this.f9474F;
                                hVar.a();
                                mVar2 = null;
                                if (mVar2 == null) {
                                }
                                mVar = mVar2;
                                if (mVar != null) {
                                }
                            }
                        } catch (l unused3) {
                            hVar = this.f9474F;
                            hVar.a();
                            mVar2 = null;
                            if (mVar2 == null) {
                            }
                            mVar = mVar2;
                            if (mVar != null) {
                            }
                        }
                        if (kVarArr != null) {
                            for (k kVar : kVarArr) {
                                try {
                                    mVar2 = kVar.b(c3, hVar2.f7078a);
                                    if (mVar2 == null) {
                                        C c9 = new C(new d(new f(b9)));
                                        try {
                                            try {
                                                h hVar3 = this.f9474F;
                                                if (hVar3.f7079b == null) {
                                                    hVar3.c(null);
                                                }
                                                k[] kVarArr2 = hVar3.f7079b;
                                                if (kVarArr2 != null) {
                                                    int length = kVarArr2.length;
                                                    for (int i18 = 0; i18 < length; i18++) {
                                                        try {
                                                            mVar = kVarArr2[i18].b(c9, hVar3.f7078a);
                                                        } catch (l unused4) {
                                                        }
                                                    }
                                                }
                                                throw i.f7080c;
                                            } finally {
                                            }
                                        } catch (i unused5) {
                                        }
                                    }
                                    mVar = mVar2;
                                } catch (l unused6) {
                                }
                            }
                        }
                        throw i.f7080c;
                    }
                    if (mVar != null) {
                        new Handler(Looper.getMainLooper()).post(new RunnableC0054c(17, this, mVar, false));
                        return;
                    } else {
                        camera.setOneShotPreviewCallback(this);
                        return;
                    }
                }
            }
            bArr2 = bArr;
            b9 = b(bArr2, i9, i10);
            mVar = null;
            if (b9 != null) {
            }
            if (mVar != null) {
            }
        } catch (RuntimeException e9) {
            Log.e("ZXingScannerView", e9.toString(), e9);
        }
    }

    public void setFormats(List<V5.a> list) {
        this.f9475G = list;
        EnumMap enumMap = new EnumMap(c.class);
        enumMap.put((EnumMap) c.f7058b, (c) getFormats());
        h hVar = new h();
        this.f9474F = hVar;
        hVar.c(enumMap);
    }

    public void setResultHandler(a aVar) {
        this.f9476H = aVar;
    }
}
