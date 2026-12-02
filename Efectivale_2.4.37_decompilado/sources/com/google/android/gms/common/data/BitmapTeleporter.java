package com.google.android.gms.common.data;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import t1.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@ShowFirstParty
@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<BitmapTeleporter> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    final int f7327b;

    /* renamed from: e, reason: collision with root package name */
    ParcelFileDescriptor f7328e;

    /* renamed from: f, reason: collision with root package name */
    final int f7329f;

    /* renamed from: g, reason: collision with root package name */
    private Bitmap f7330g = null;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7331h = false;

    /* renamed from: i, reason: collision with root package name */
    private File f7332i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BitmapTeleporter(int i6, ParcelFileDescriptor parcelFileDescriptor, int i7) {
        this.f7327b = i6;
        this.f7328e = parcelFileDescriptor;
        this.f7329f = i7;
    }

    private static final void t0(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e6) {
            Log.w("BitmapTeleporter", "Could not close stream", e6);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        if (this.f7328e == null) {
            Bitmap bitmap = (Bitmap) e.m(this.f7330g);
            ByteBuffer allocate = ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
            bitmap.copyPixelsToBuffer(allocate);
            byte[] array = allocate.array();
            File file = this.f7332i;
            if (file != null) {
                try {
                    File createTempFile = File.createTempFile("teleporter", ".tmp", file);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                        this.f7328e = ParcelFileDescriptor.open(createTempFile, 268435456);
                        createTempFile.delete();
                        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(fileOutputStream));
                        try {
                            try {
                                dataOutputStream.writeInt(array.length);
                                dataOutputStream.writeInt(bitmap.getWidth());
                                dataOutputStream.writeInt(bitmap.getHeight());
                                dataOutputStream.writeUTF(bitmap.getConfig().toString());
                                dataOutputStream.write(array);
                            } catch (IOException e6) {
                                throw new IllegalStateException("Could not write into unlinked file", e6);
                            }
                        } finally {
                            t0(dataOutputStream);
                        }
                    } catch (FileNotFoundException unused) {
                        throw new IllegalStateException("Temporary file is somehow already deleted");
                    }
                } catch (IOException e7) {
                    throw new IllegalStateException("Could not create temporary file", e7);
                }
            } else {
                throw new IllegalStateException("setTempDir() must be called before writing this object to a parcel");
            }
        }
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7327b);
        u1.b.t(parcel, 2, this.f7328e, i6 | 1, false);
        u1.b.m(parcel, 3, this.f7329f);
        u1.b.b(parcel, a7);
        this.f7328e = null;
    }
}
