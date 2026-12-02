package Z4;

import O2.W5;
import W4.k;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.nio.ByteBuffer;
import s2.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends j {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5351c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(k kVar, int i6) {
        super(kVar);
        this.f5351c = i6;
    }

    @Override // s2.j, Z4.a
    public final Bitmap a(ByteBuffer byteBuffer, e eVar) {
        switch (this.f5351c) {
            case 0:
                Bitmap a6 = super.a(byteBuffer, eVar);
                if (a6 == null) {
                    int remaining = byteBuffer.remaining();
                    byte[] bArr = new byte[remaining];
                    byteBuffer.get(bArr);
                    byteBuffer.rewind();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, remaining, options);
                    if (eVar.f5355c != 0) {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(eVar.f5355c);
                        Bitmap createBitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, true);
                        decodeByteArray.recycle();
                        return W5.a(createBitmap, eVar.f5357e);
                    }
                    return W5.a(decodeByteArray, eVar.f5357e);
                }
                return a6;
            default:
                return W5.a(super.a(byteBuffer, eVar), eVar.f5357e);
        }
    }
}
