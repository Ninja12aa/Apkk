package S6;

import E0.x;
import P6.g;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.nio.ByteBuffer;
import u2.i;

/* loaded from: classes.dex */
public final class b extends x {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6293c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(g gVar, int i9) {
        super(gVar, 15);
        this.f6293c = i9;
    }

    @Override // E0.x
    public final Bitmap l(ByteBuffer byteBuffer, d dVar) {
        switch (this.f6293c) {
            case 0:
                Bitmap l = super.l(byteBuffer, dVar);
                if (l != null) {
                    return l;
                }
                int remaining = byteBuffer.remaining();
                byte[] bArr = new byte[remaining];
                byteBuffer.get(bArr);
                byteBuffer.rewind();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, remaining, options);
                if (dVar.f6298d == 0) {
                    return i.d(decodeByteArray, dVar.f6299e);
                }
                Matrix matrix = new Matrix();
                matrix.postRotate(dVar.f6298d);
                Bitmap createBitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, true);
                decodeByteArray.recycle();
                return i.d(createBitmap, dVar.f6299e);
            default:
                return i.d(super.l(byteBuffer, dVar), dVar.f6299e);
        }
    }
}
